package do0;

import android.media.AudioTrack;
import com.tencent.maas.base.MJID;
import com.tencent.maas.material.MJMaterialInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.CaptionItem;
import com.tencent.maas.moviecomposing.segments.NarrationSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.modelvoice.MediaRecorder;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.b0;
import ph5.c0;
import ph5.d0;
import ph5.n0;
import ph5.p0;
import ph5.z;
import wk5.i0;
import wq4.m34;

/* loaded from: classes6.dex */
public abstract class a {
    public static final List a(JSONObject jSONObject, boolean z16) {
        JSONArray jSONArrayOptJSONArray;
        long j16;
        long j17;
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        String strOptString = jSONObject.optString(MimeTypes.BASE_TYPE_TEXT);
        int i16 = 0;
        boolean z17 = strOptString == null || strOptString.length() == 0;
        p0 p0Var = p0.f327427d;
        if (z17 || (jSONArrayOptJSONArray = jSONObject.optJSONArray("words_info")) == null) {
            return p0Var;
        }
        List listA = t.a(jSONArrayOptJSONArray, "word", "begin_time", "end_time", z16);
        if (((ArrayList) listA).isEmpty()) {
            return p0Var;
        }
        String strOptString2 = jSONObject.optString("lang");
        kotlin.jvm.internal.o.d(strOptString);
        String strE = t.e(strOptString, "");
        kotlin.jvm.internal.o.d(strOptString2);
        if (strE.length() <= t.c(strOptString2)) {
            m34 m34Var = new m34();
            m34Var.f404633f = strE;
            m34Var.f404634g = strOptString2;
            m34Var.f404631d = ((n) n0.V(listA)).f215151b;
            m34Var.f404632e = ((n) n0.g0(listA)).f215152c - ((n) n0.V(listA)).f215151b;
            return b0.c(m34Var);
        }
        String strOptString3 = jSONObject.optString("lang");
        kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
        List listB = t.b(listA, strOptString3, strE.length());
        ArrayList arrayList = new ArrayList(d0.q(listB, 10));
        for (Object obj : listB) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            f fVar = (f) obj;
            f fVar2 = (f) n0.Y(listB, i17);
            f fVar3 = (f) n0.Y(listB, i16 - 1);
            if (fVar2 == null) {
                j16 = fVar.f215129c;
            } else {
                long j18 = fVar.f215129c;
                long j19 = (fVar2.f215128b - j18) / 2;
                if (j19 > 100) {
                    j19 = 100;
                }
                j16 = j18 + j19;
            }
            if (fVar3 == null) {
                j17 = fVar.f215128b - 100;
                if (j17 < 0) {
                    j17 = 0;
                }
            } else {
                long j26 = fVar.f215128b;
                long j27 = (fVar3.f215129c - j26) / 2;
                j17 = j26 - (j27 <= 100 ? j27 : 100L);
            }
            m34 m34Var2 = new m34();
            m34Var2.f404633f = fVar.f215127a;
            m34Var2.f404631d = j17;
            m34Var2.f404632e = j16 - j17;
            arrayList.add(m34Var2);
            i16 = i17;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String b(Segment segment) {
        NarrationSegment narrationSegment;
        Timeline timelineD;
        kotlin.jvm.internal.o.g(segment, "<this>");
        if (segment instanceof bg.n) {
            return ((bg.n) segment).c();
        }
        if (!(segment instanceof NarrationSegment) || (timelineD = (narrationSegment = (NarrationSegment) segment).D()) == null) {
            return null;
        }
        return NarrationSegment.N1(narrationSegment, timelineD);
    }

    public static ByteBuffer c(byte[] bArr, Integer num, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            num = null;
        }
        kotlin.jvm.internal.o.g(bArr, "<this>");
        int iIntValue = num != null ? num.intValue() : MediaRecorder.SilkGetEncSampleRate(new byte[]{bArr[0]}, 0L);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                long jSilkDecInit = MediaRecorder.SilkDecInit(iIntValue, bArr, bArr.length, 0L);
                byte[] bArr2 = new byte[AudioTrack.getMinBufferSize(iIntValue, 4, 2) * 2];
                short s16 = (short) ((iIntValue * 20) / 1000);
                int iSilkDoDec = 1;
                while (iSilkDoDec > 0) {
                    iSilkDoDec = MediaRecorder.SilkDoDec(bArr2, s16, jSilkDecInit);
                    if (iSilkDoDec == 0 || iSilkDoDec == 1) {
                        byteArrayOutputStream.write(bArr2, 0, s16 * 2);
                    }
                }
                m2.j("Audio_Ext", "silk2pcmBuffer res " + MediaRecorder.SilkDecUnInit(jSilkDecInit), null);
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
                ai5.b.a(byteArrayOutputStream, null);
                return byteBufferWrap;
            } finally {
            }
        } catch (Exception e16) {
            m2.e("Audio_Ext", "silk2wavFile", e16);
            return null;
        }
    }

    public static final ByteBuffer d(r6 r6Var) {
        kotlin.jvm.internal.o.g(r6Var, "<this>");
        InputStream inputStreamD = w6.D(r6Var);
        kotlin.jvm.internal.o.f(inputStreamD, "openRead(...)");
        byte[] bArrC = ai5.a.c(inputStreamD instanceof BufferedInputStream ? (BufferedInputStream) inputStreamD : new BufferedInputStream(inputStreamD, 8192));
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArrC.length);
        byteBufferAllocateDirect.put(bArrC);
        return byteBufferAllocateDirect;
    }

    public static final void e(ByteBuffer byteBuffer, String filePath) throws IOException {
        kotlin.jvm.internal.o.g(byteBuffer, "<this>");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        r6 r6Var = new r6(z7.a(filePath));
        if (r6Var.m()) {
            r6Var.l();
        }
        r6Var.k();
        int iCapacity = byteBuffer.capacity();
        byte[] bArr = new byte[iCapacity];
        byteBuffer.rewind();
        byteBuffer.get(bArr);
        w6.T(filePath, bArr, 0, iCapacity);
    }

    public static final ko0.t f(Segment segment, MJMaterialInfo info) {
        op0.a aVar;
        kotlin.jvm.internal.o.g(segment, "<this>");
        kotlin.jvm.internal.o.g(info, "info");
        String strA = op0.f.a(info);
        String str = info.f29676d;
        kotlin.jvm.internal.o.f(str, "getMaterialName(...)");
        if (op0.f.b(info)) {
            aVar = op0.a.f321268f;
        } else {
            String str2 = info.f29674b;
            kotlin.jvm.internal.o.f(str2, "getMaterialID(...)");
            op0.a aVar2 = op0.a.f321267e;
            aVar = i0.w(str2, "publisher_speech_enhance_", false) ? op0.a.f321269g : op0.a.f321267e;
        }
        return g(segment, strA, str, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ko0.t g(Segment segment, String assignRoleID, String assignRoleName, op0.a materialPrefix) {
        kotlin.jvm.internal.o.g(segment, "<this>");
        kotlin.jvm.internal.o.g(assignRoleID, "assignRoleID");
        kotlin.jvm.internal.o.g(assignRoleName, "assignRoleName");
        kotlin.jvm.internal.o.g(materialPrefix, "materialPrefix");
        if (segment instanceof bg.n) {
            MJID mjid = segment.f29972a;
            kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
            bg.n nVar = (bg.n) segment;
            String strE = nVar.e();
            kotlin.jvm.internal.o.f(strE, "getAudioFilePath(...)");
            ArrayList arrayListD = c0.d(new CaptionItem(nVar.b(), new MJTimeRange(MJTime.ZeroTime, segment.z())));
            MJTime mJTimeZ = segment.z();
            kotlin.jvm.internal.o.f(mJTimeZ, "getPresentationDuration(...)");
            return new ko0.t(mjid, assignRoleID, assignRoleName, strE, arrayListD, mJTimeZ, materialPrefix);
        }
        if (!(segment instanceof NarrationSegment)) {
            return null;
        }
        NarrationSegment narrationSegment = (NarrationSegment) segment;
        MJID mjid2 = narrationSegment.f29972a;
        kotlin.jvm.internal.o.f(mjid2, "getSegmentID(...)");
        String strQ1 = narrationSegment.Q1();
        kotlin.jvm.internal.o.f(strQ1, "getOriginNarrationFilePath(...)");
        CaptionItem[] captionItemArrP1 = narrationSegment.P1();
        kotlin.jvm.internal.o.f(captionItemArrP1, "getCaptionItems(...)");
        List listU0 = z.u0(captionItemArrP1);
        MJTime mJTimeP0 = narrationSegment.p0();
        kotlin.jvm.internal.o.f(mJTimeP0, "getTotalDurationIncludingExpandable(...)");
        return new ko0.t(mjid2, assignRoleID, assignRoleName, strQ1, listU0, mJTimeP0, materialPrefix);
    }
}
