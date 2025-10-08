package eo2;

import android.content.Context;
import com.tencent.mm.plugin.finder.assist.j8;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import o32.g;
import oh5.n;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a */
    public static final a f222480a = new a();

    /* renamed from: b */
    public static float f222481b;

    public final float a(Context context) {
        if (context == null) {
            context = a3.f181960a;
        }
        int iC = nk.c(context);
        j8 j8Var = j8.f96799a;
        int iC2 = j8Var.c();
        int iA = j8Var.a() - iC;
        float f16 = iC2 * 0.5625f;
        float f17 = iA;
        float f18 = f17 - f16;
        float f19 = f222481b;
        if (!(f19 == 0.0f) && f18 < f19) {
            f16 = f17 - f19;
            m2.s("FinderHalfScreenConstants", "getHalfScreenRatio: too large, height=" + iA + ", halfScreenAreaHeight=" + f18 + ", minHalfCommentHeight=" + f222481b + ", topAreaHeight=" + f16, null);
        }
        float f26 = f16 / f17;
        a20 a20Var = a20.f118939a;
        if (!(((Number) ((g) ((n) a20.Z7).getValue()).p()).intValue() == 1) || f26 <= 0.0f || f26 >= 1.0f) {
            return 0.75f;
        }
        return 1 - f26;
    }
}
