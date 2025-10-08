package xh3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.recordvideo.background.VideoMixer$MixConfig;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.vfs.w6;
import d80.r2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import om0.c1;
import om0.d1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.fd;
import wq4.i34;
import wq4.lj0;
import wq4.ne0;
import wq4.s16;
import wq4.te0;
import yy0.j1;

/* loaded from: classes13.dex */
public final class n {

    /* renamed from: a */
    public static final n f423880a = new n();

    /* renamed from: b */
    public static final h f423881b = ((r2) n0.c(r2.class)).da();

    /* renamed from: c */
    public static final Rect f423882c = new Rect(0, 0, nk.b(a3.f181960a).x, nk.b(a3.f181960a).y);

    /* renamed from: d */
    public static final Rect f423883d = new Rect(0, 0, nk.b(a3.f181960a).x, nk.b(a3.f181960a).y);

    /* renamed from: e */
    public static final Rect f423884e = new Rect(0, 0, nk.b(a3.f181960a).x, nk.b(a3.f181960a).y);

    /* renamed from: f */
    public static final int f423885f = 54;

    public final String a(Bundle bundle) throws JSONException {
        Set<String> setKeySet;
        if (bundle == null || (setKeySet = bundle.keySet()) == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : setKeySet) {
            Object obj = bundle.get(str);
            if (obj instanceof List) {
                jSONObject.put(str, new JSONArray((Collection) obj));
            } else {
                jSONObject.put(str, bundle.get(str));
            }
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final g b(String taskId) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        return f423881b.x0(taskId);
    }

    public final ArrayList c(LinkedList baseItemData, Context context) {
        kotlin.jvm.internal.o.g(baseItemData, "baseItemData");
        kotlin.jvm.internal.o.g(context, "context");
        ArrayList arrayList = new ArrayList();
        m2.j("MicroMsg.mix_background.VideoEditStorageUtil", "get the editor data which is waiting for run mixing", null);
        Iterator it = baseItemData.iterator();
        while (it.hasNext()) {
            fd fdVar = (fd) it.next();
            int i16 = fdVar.f398978d;
            kj3.e eVar = kj3.e.f290623e;
            if (i16 == 1) {
                arrayList.add(new kj3.b0(context).d(new kj3.a0(fdVar)));
            } else if (i16 == 2) {
                kj3.j jVar = new kj3.j(fdVar);
                IEmojiInfo iEmojiInfo = jVar.f290637g;
                kotlin.jvm.internal.o.d(iEmojiInfo);
                lj3.e eVar2 = new lj3.e(iEmojiInfo, jVar.f290590f);
                ne0 ne0Var = new ne0();
                mj3.d dVar = jVar.f290587c;
                ne0Var.f405607d = dVar.c();
                ne0Var.f405608e = dVar.b();
                eVar2.f298359c = ne0Var;
                arrayList.add(eVar2);
            } else if (i16 == 3) {
                kj3.z zVar = new kj3.z(context);
                kj3.s sVar = new kj3.s(fdVar);
                arrayList.add(new lj3.c(zVar.c(sVar), sVar.f290590f));
            } else if (i16 == 4) {
                kj3.c0 c0Var = new kj3.c0(context);
                kj3.a0 a0Var = new kj3.a0(fdVar);
                arrayList.add(new lj3.c(c0Var.c(a0Var), a0Var.f290590f));
            } else if (i16 == 5) {
                kj3.v vVar = new kj3.v(context);
                kj3.t tVar = new kj3.t(fdVar);
                vVar.p(tVar.f290657g);
                ArrayList arrayList2 = new ArrayList();
                Iterator it5 = vVar.f290661d.iterator();
                int i17 = 0;
                while (it5.hasNext()) {
                    Object next = it5.next();
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    Object obj = vVar.f290660J.get(i17);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    arrayList2.add(new lj3.g((i34) next, (Bitmap) obj));
                    i17 = i18;
                }
                arrayList.add(new lj3.h(arrayList2, tVar.f290590f));
            } else {
                kj3.e eVar3 = kj3.e.f290628m;
                if (i16 == 6) {
                    byte[] bArr = fdVar.f398979e.f405660f.f181696a;
                    kotlin.jvm.internal.o.f(bArr, "getBytes(...)");
                    arrayList.add(new lj3.d(new kj3.d(eVar3, bArr)));
                } else {
                    kj3.e eVar4 = kj3.e.f290629n;
                    if (i16 == 7) {
                        byte[] bArr2 = fdVar.f398979e.f405660f.f181696a;
                        kotlin.jvm.internal.o.f(bArr2, "getBytes(...)");
                        arrayList.add(new lj3.d(new kj3.d(eVar4, bArr2)));
                    }
                }
            }
        }
        return arrayList;
    }

    public final s16 d(te0 storyEditorProtoData) {
        kotlin.jvm.internal.o.g(storyEditorProtoData, "storyEditorProtoData");
        s16 s16Var = new s16();
        s16Var.f409515f = w6.q(storyEditorProtoData.f410701g);
        s16Var.f409514e = w6.q(storyEditorProtoData.f410704m);
        LinkedList linkedList = storyEditorProtoData.D;
        if (x8.L0(linkedList)) {
            s16Var.f409513d = w6.q(storyEditorProtoData.f410698d);
            s16Var.f409517h = "";
        } else {
            s16Var.f409513d = "";
            s16Var.f409517h = "";
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                s16Var.f409517h += w6.q((String) it.next());
            }
        }
        if (si.f.f(s16Var.f409513d)) {
            s16Var.f409513d = "";
        }
        s16Var.f409516g = w6.q(storyEditorProtoData.f410703i);
        return s16Var;
    }

    public final String e(f0 videoMixer, List editorData, lj0 extraConfig, long j16, String str, int i16) {
        kotlin.jvm.internal.o.g(videoMixer, "videoMixer");
        kotlin.jvm.internal.o.g(editorData, "editorData");
        kotlin.jvm.internal.o.g(extraConfig, "extraConfig");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            g gVar = new g();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(gVar.hashCode() & Integer.MAX_VALUE);
            sb6.append('#');
            sb6.append(jCurrentTimeMillis);
            gVar.field_taskId = z2.a(sb6.toString());
            gVar.field_timeStamp = jCurrentTimeMillis;
            gVar.field_mixRetryTime = 0;
            gVar.field_baseItemData = h(videoMixer, jCurrentTimeMillis, editorData);
            gVar.field_status = 1;
            long j17 = 2592000000L;
            if (j16 <= 2592000000L) {
                j17 = j16;
            }
            gVar.field_expiredTime = j17;
            VideoMixer$MixConfig videoMixer$MixConfigH = videoMixer.h();
            gVar.field_targetWidth = videoMixer$MixConfigH.f146427d;
            gVar.field_targetHeight = videoMixer$MixConfigH.f146428e;
            gVar.field_videoBitrate = videoMixer$MixConfigH.f146429f;
            gVar.field_audioBitrate = videoMixer$MixConfigH.f146430g;
            gVar.field_audioSampleRate = videoMixer$MixConfigH.f146431h;
            gVar.field_audioChannelCount = videoMixer$MixConfigH.f146432i;
            gVar.field_frameRate = videoMixer$MixConfigH.f146433m;
            gVar.field_videoRotate = videoMixer$MixConfigH.f146434n;
            gVar.field_extraConfig = extraConfig.toByteArray();
            RecordMediaReportInfo recordMediaReportInfoL = yi3.h.f437076a.l();
            recordMediaReportInfoL.getClass();
            gVar.field_reportInfo = new JSONObject(recordMediaReportInfoL.f146475d).toString();
            gVar.field_userData = a(gi3.e.f247261c.f247263b);
            gVar.field_blurBgPath = str == null ? "" : str;
            gVar.field_fromScene = i16;
            m2.j("MicroMsg.mix_background.VideoEditStorageUtil", "insertRemuxTask:" + videoMixer$MixConfigH + ", ret:" + f423881b.insert(gVar), null);
            e eVar = e.f423829a;
            String field_taskId = gVar.field_taskId;
            kotlin.jvm.internal.o.f(field_taskId, "field_taskId");
            eVar.b(i16, field_taskId);
            return gVar.field_taskId;
        } catch (Exception e16) {
            m2.n("MicroMsg.mix_background.VideoEditStorageUtil", e16, "", new Object[0]);
            return null;
        }
    }

    public final float[] f(te0 storyEditorProtoData) {
        kotlin.jvm.internal.o.g(storyEditorProtoData, "storyEditorProtoData");
        return new float[]{storyEditorProtoData.f410709r, storyEditorProtoData.f410711t, storyEditorProtoData.f410710s, storyEditorProtoData.f410712u};
    }

    public final float[] g(te0 storyEditorProtoData) {
        kotlin.jvm.internal.o.g(storyEditorProtoData, "storyEditorProtoData");
        return new float[]{storyEditorProtoData.F, storyEditorProtoData.H, storyEditorProtoData.G, storyEditorProtoData.I};
    }

    public final byte[] h(f0 f0Var, long j16, List list) {
        m2.j("MicroMsg.mix_background.VideoEditStorageUtil", "is running serialize the videoEditorInfo to bytearray", null);
        te0 te0Var = new te0();
        yh3.a aVar = f0Var.f423832a;
        ei3.f fVar = aVar.f436946a;
        float[] fArr = aVar.f436948c;
        float[] fArr2 = aVar.f436949d;
        m2.j("MicroMsg.mix_background.VideoEditStorageUtil", "input the timeStamp is " + j16, null);
        if (fVar.f221629i == 3) {
            c1 c1Var = d1.f320695a;
            if (w6.k(c1Var.a(fVar.f221624d))) {
                te0Var.f410701g = c1Var.a(fVar.f221624d);
            }
        }
        te0Var.f410714w = j16;
        long j17 = fVar.f221626f;
        if (j17 == -1) {
            j17 = 0;
        }
        te0Var.f410699e = j17;
        te0Var.f410700f = fVar.f221627g;
        te0Var.f410703i = fVar.f221625e;
        String str = fVar.f221624d;
        te0Var.f410698d = str;
        te0Var.f410716y = fVar.f221628h;
        if (com.tencent.mm.plugin.sight.base.e.c(str, true) != null) {
            long j18 = fVar.f221627g;
            if (j18 == -1 || j18 == 0) {
                te0Var.f410700f = r0.f152630a;
            }
        }
        if (!x8.L0(fVar.f221632o)) {
            te0Var.f410700f = 15000;
        }
        long j19 = te0Var.f410700f;
        te0Var.f410700f = j19 > 0 ? j19 : 0L;
        te0Var.D.addAll(fVar.f221632o);
        te0Var.f410702h = fVar.f221629i;
        te0Var.f410709r = (int) fArr[0];
        te0Var.f410711t = (int) fArr[1];
        te0Var.f410710s = (int) fArr[2];
        te0Var.f410712u = (int) fArr[3];
        te0Var.f410713v = new LinkedList();
        if (fArr2 != null) {
            te0Var.F = (int) fArr2[0];
            te0Var.H = (int) fArr2[1];
            te0Var.G = (int) fArr2[2];
            te0Var.I = (int) fArr2[3];
        }
        AudioCacheInfo audioCacheInfo = fVar.f221630m;
        if (audioCacheInfo != null) {
            te0Var.f410704m = audioCacheInfo.f146500i;
            te0Var.f410705n = audioCacheInfo.f146496e;
            te0Var.f410706o = audioCacheInfo.f146497f;
            te0Var.f410707p = audioCacheInfo.f146501m;
            te0Var.f410708q = audioCacheInfo.f146502n;
            te0Var.B = audioCacheInfo.f146511w;
            te0Var.C = audioCacheInfo.f146512x;
        }
        te0Var.A = f423880a.d(te0Var);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kj3.a aVar2 = (kj3.a) it.next();
            fd fdVar = new fd();
            fdVar.f398978d = aVar2.f290585a.f290632d;
            fdVar.f398979e = j1.a(aVar2.toProtoBuf().toByteArray());
            te0Var.f410713v.add(fdVar);
        }
        byte[] byteArray = te0Var.toByteArray();
        m2.j("MicroMsg.mix_background.VideoEditStorageUtil", "storyEditorItem " + te0Var.f410698d + " thumb " + te0Var.f410703i + " and result " + w6.k(te0Var.f410703i) + " music " + te0Var.f410704m + " ret " + x8.e0(byteArray.length * 1) + '}', null);
        return byteArray;
    }
}
