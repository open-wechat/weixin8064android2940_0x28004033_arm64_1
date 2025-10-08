package ew0;

import android.media.AudioTrack;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.modelvoice.MediaRecorder;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import dw0.v;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import ph5.n0;

/* loaded from: classes13.dex */
public final class i implements d {

    /* renamed from: a, reason: collision with root package name */
    public final List f224323a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public h f224324b;

    /* renamed from: c, reason: collision with root package name */
    public g f224325c;

    @Override // ew0.d
    public m a() {
        m mVar;
        Object objM311constructorimpl;
        m mVar2;
        do {
            g gVar = this.f224325c;
            mVar = null;
            if (gVar == null || gVar.f224316e || gVar.f224317f || !gVar.f224318g) {
                m2.j("MicroMsg.MSP.MultiFileSilkDecoder", "createDecoderContext", null);
                h hVar = this.f224324b;
                List list = this.f224323a;
                h hVar2 = hVar == null ? (h) n0.X(list) : (h) n0.Y(list, n0.a0(list, hVar) + 1);
                if (hVar2 == null) {
                    m2.s("MicroMsg.MSP.MultiFileSilkDecoder", "get file null", null);
                    gVar = null;
                } else {
                    this.f224324b = hVar2;
                    g gVar2 = new g(hVar2);
                    h hVar3 = gVar2.f224312a;
                    String str = gVar2.f224313b;
                    m2.j(str, APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        InputStream inputStreamF = w6.F(hVar3.f224320a);
                        try {
                            byte[] bArr = new byte[inputStreamF.available()];
                            inputStreamF.read(bArr);
                            ai5.b.a(inputStreamF, null);
                            objM311constructorimpl = Result.m311constructorimpl(bArr);
                        } finally {
                        }
                    } catch (Throwable th6) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                    }
                    Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
                    if (thM314exceptionOrNullimpl != null) {
                        m2.e(str, "open file error", thM314exceptionOrNullimpl);
                    }
                    if (Result.m317isFailureimpl(objM311constructorimpl)) {
                        objM311constructorimpl = null;
                    }
                    byte[] bArr2 = (byte[]) objM311constructorimpl;
                    if (bArr2 != null) {
                        if (bArr2.length == 0) {
                            m2.e(str, "dataBuffer is empty, no data to decode", null);
                            gVar2.f224317f = true;
                        } else {
                            gVar2.f224315d = MediaRecorder.SilkGetEncSampleRate(new byte[]{bArr2[0]}, 0L);
                            if (hVar3.f224322c == 0) {
                                hVar3.f224322c = (((bArr2.length * 2) * 1000) / 23900) * 8;
                                m2.j(str, "init duration, " + hVar3.f224322c, null);
                            }
                            gVar2.f224314c = new v(gVar2.f224315d, bArr2, bArr2.length);
                            gVar2.f224318g = true;
                            gVar2.f224317f = false;
                        }
                    }
                    gVar = gVar2;
                }
                g gVar3 = this.f224325c;
                if (gVar3 != null) {
                    m2.j(gVar3.f224313b, "decoder uninit", null);
                    gVar3.f224318g = false;
                    v vVar = gVar3.f224314c;
                    if (vVar != null) {
                        MediaRecorder.SilkDecUnInit(vVar.f216731a);
                    }
                }
            }
            this.f224325c = gVar;
            if (gVar == null) {
                return null;
            }
            boolean z16 = gVar.f224318g;
            String str2 = gVar.f224313b;
            if (z16) {
                v vVar2 = gVar.f224314c;
                if (vVar2 == null) {
                    m2.s(str2, "silk decoder init error", null);
                } else {
                    int i16 = gVar.f224315d;
                    int i17 = (i16 * 20) / 1000;
                    byte[] bArr3 = new byte[AudioTrack.getMinBufferSize(i16, 4, 2) * 2];
                    int iSilkDoDec = MediaRecorder.SilkDoDec(bArr3, (short) i17, vVar2.f216731a);
                    h hVar4 = gVar.f224312a;
                    if (iSilkDoDec > 0) {
                        String str3 = hVar4.f224320a;
                        int i18 = hVar4.f224321b;
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr3);
                        byteBufferWrap.limit(i17 * 2);
                        int i19 = gVar.f224315d;
                        long j16 = gVar.f224319h;
                        long j17 = 20 + j16;
                        gVar.f224319h = j17;
                        long j18 = hVar4.f224322c;
                        mVar2 = new m(str3, i18, byteBufferWrap, i19, j16, j18 == 0 ? 0.0f : Math.min(1.0f, j17 / j18), false);
                    } else if (iSilkDoDec == 0) {
                        gVar.f224317f = true;
                        gVar.f224318g = false;
                        hVar4.f224322c = gVar.f224319h;
                        m2.j(str2, "decode done, duration: " + gVar.f224319h, null);
                        String str4 = hVar4.f224320a;
                        int i26 = hVar4.f224321b;
                        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr3);
                        byteBufferWrap2.limit(i17 * 2);
                        int i27 = gVar.f224315d;
                        long j19 = gVar.f224319h;
                        long j26 = 20 + j19;
                        gVar.f224319h = j26;
                        long j27 = hVar4.f224322c;
                        mVar2 = new m(str4, i26, byteBufferWrap2, i27, j19, j27 == 0 ? 0.0f : Math.min(1.0f, j26 / j27), true);
                    } else {
                        m2.e(str2, "decode error code " + iSilkDoDec, null);
                        gVar.f224316e = true;
                    }
                    mVar = mVar2;
                }
            } else {
                m2.s(str2, "decoder is not working", null);
            }
        } while (mVar == null);
        return mVar;
    }
}
