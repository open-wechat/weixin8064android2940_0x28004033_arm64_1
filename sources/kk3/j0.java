package kk3;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.fts.BuiltinTokenizer;

/* loaded from: classes4.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final j0 f290940a = new j0();

    public final String a() {
        String strOptString;
        String str = "";
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_second_cut_simple_style_wording, "", true);
        m2.j("MicroMsg.SecondCutConfig", "SecondCutSimpleStyleLeftWording: " + strFa, null);
        if (!TextUtils.isEmpty(strFa)) {
            kotlin.jvm.internal.o.d(strFa);
            try {
                lf0.g gVar = new lf0.g(strFa);
                if (k2.l()) {
                    strOptString = gVar.optString(BuiltinTokenizer.Simple);
                    kotlin.jvm.internal.o.d(strOptString);
                } else if (k2.m()) {
                    strOptString = gVar.optString("tradition");
                    kotlin.jvm.internal.o.d(strOptString);
                } else {
                    strOptString = gVar.optString("english");
                    kotlin.jvm.internal.o.d(strOptString);
                }
                str = strOptString;
            } catch (lf0.f unused) {
                m2.e("MicroMsg.SecondCutConfig", "parse wording JSON error", null);
            }
            m2.j("MicroMsg.SecondCutConfig", "PopupSecondCutSimpleStyleLeftWording: ".concat(str), null);
            strFa = str;
        }
        kotlin.jvm.internal.o.d(strFa);
        return strFa;
    }

    public final int b() {
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        iw1.c0 c0Var = iw1.c0.clicfg_phoneix_sns_video_duration;
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_phoneix_video_duration, 30);
        m2.j("MicroMsg.SecondCutConfig", "ShareVideoDuration: " + iSa, null);
        int iSa2 = ((oy1.e) e0Var).sa(c0Var, iSa);
        m2.j("MicroMsg.SecondCutConfig", "SnsVideoDuration: " + iSa2, null);
        return iSa2;
    }
}
