package o30;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.i8;
import ct4.z;
import java.lang.ref.WeakReference;
import java.util.List;
import nt0.oa;
import p53.t0;
import ph5.c0;
import qr.y0;
import wk5.i0;

@cv4.b
/* loaded from: classes7.dex */
public final class w extends ug0.o implements y0 {

    /* renamed from: m, reason: collision with root package name */
    public static final v f316269m = new v(null);

    /* renamed from: n, reason: collision with root package name */
    public static final oh5.g f316270n = oh5.h.a(u.f316268d);

    public static oh5.l Fa(w wVar, g73.e eVar, boolean z16, int i16, Object obj) {
        boolean z17 = (i16 & 2) != 0 ? false : z16;
        wVar.getClass();
        String strM = eVar.m();
        if (!i0.x(strM, "/", false, 2, null)) {
            bv4.m mVarC = n0.c(t0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            strM = t0.f7((t0) mVarC, eVar, eVar.m(), false, z17, 4, null);
        }
        return new oh5.l(strM, strM.concat("hd"));
    }

    public final String Ca(g73.e eVar) {
        String string;
        if (eVar.getLong(eVar.f236587d + 0) == 0) {
            string = "thumb_" + z2.a(eVar.m()) + '_' + eVar.p() + '_' + eVar.o();
        } else {
            StringBuilder sb6 = new StringBuilder("msginfo_thumb_");
            int i16 = eVar.f236587d;
            sb6.append(eVar.getLong(i16 + 0));
            sb6.append('_');
            sb6.append(eVar.getString(i16 + 3));
            sb6.append('_');
            sb6.append(eVar.p());
            sb6.append('_');
            sb6.append(eVar.o());
            string = sb6.toString();
        }
        m2.j("MicroMsg.ImgDownload.MsgImgLoaderFeatureService", "[genImageKey]:[path:" + eVar.m() + "][key:" + string + ']', null);
        return string;
    }

    public h30.f Ia(int i16, int i17) {
        int i18;
        float f16;
        float fG = is4.a.g(a3.f181960a);
        if (i16 >= 160 || i17 >= 160) {
            float f17 = 160.0f / (i17 > i16 ? i17 : i16);
            i18 = (int) ((((int) (i16 * f17)) > 0 ? r6 : 120) * fG);
            f16 = (((int) (i17 * f17)) > 0 ? r7 : 75) * fG;
        } else {
            if (i16 <= 0) {
                i16 = 120;
            }
            i18 = (int) (i16 * fG * 1.25f);
            if (i17 <= 0) {
                i17 = 75;
            }
            f16 = i17 * fG * 1.25f;
        }
        int i19 = (int) f16;
        float f18 = 60 * fG;
        if (i18 < f18) {
            i18 = (int) f18;
        }
        if (i19 < f18) {
            i19 = (int) f18;
        }
        return new h30.f(i18, i19);
    }

    public void Ka(i8 msgInfo, String source) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        kotlin.jvm.internal.o.g(source, "source");
        g73.e eVar = new g73.e();
        oa.a(eVar, msgInfo);
        String strCa = Ca(eVar);
        m2.j("MicroMsg.ImgDownload.MsgImgLoaderFeatureService", "onMsgImgHdThumbGenerated imageKey:" + strCa + " source:" + source, null);
        List listK = c0.k(r30.a.class, r30.c.class, r30.g.class, r30.h.class, r30.k.class);
        oh5.l lVarFa = Fa(this, eVar, false, 2, null);
        String str = (String) lVarFa.f319907d;
        String str2 = (String) lVarFa.f319908e;
        bv4.m mVarC = n0.c(t0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        String strF7 = t0.f7((t0) mVarC, eVar, eVar.m(), false, true, 4, null);
        String strConcat = strF7.concat("hd");
        z zVar = new z();
        zVar.l("Common_ImageKey", strCa);
        zVar.l("Common_StartTimestamp", Long.valueOf(SystemClock.elapsedRealtime()));
        zVar.l("Common_ForceRefresh", Boolean.TRUE);
        zVar.l("Common_ImageViewRefMap", f316269m.a());
        zVar.l("key_thumb_path", str);
        zVar.l("key_hd_thumb_path", str2);
        zVar.l("key_write_thumb_path", strF7);
        zVar.l("key_write_hd_thumb_path", strConcat);
        zVar.l("key_msg_info", eVar);
        ((w) n0.c(w.class)).getClass();
        String bizName = "MsgImgLoader@" + (System.currentTimeMillis() % 4);
        kotlin.jvm.internal.o.g(bizName, "bizName");
        ct4.r rVar = new ct4.r(ph5.n0.V0(listK), zVar, bizName, null, true, 8, null);
        rVar.d();
        new WeakReference(rVar);
    }
}
