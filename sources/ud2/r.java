package ud2;

import android.graphics.Color;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import md2.j4;
import md2.k4;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final o f372344a = new o(0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, 0, false, null, 0, 0, 0, false, false, 524287, null);

    /* renamed from: b, reason: collision with root package name */
    public y1 f372345b;

    /* renamed from: c, reason: collision with root package name */
    public z1 f372346c;

    public final q a(View view) {
        o oVar = this.f372344a;
        float f16 = oVar.f372315a + oVar.f372317c + oVar.f372329o + oVar.f372319e;
        c1 c1Var = c1.f372194a;
        oVar.f372334t = (int) (f16 + c1Var.o(oVar.f372324j.toString(), oVar.f372326l) + oVar.f372318d + oVar.f372316b);
        y1 y1Var = this.f372345b;
        z1 z1Var = this.f372346c;
        if (y1Var == null || z1Var == null) {
            q qVar = new q(c1.b(c1Var, oVar.f372334t, 0, 2, null));
            qVar.f372341d = oVar;
            return qVar;
        }
        b2 b2Var = new b2(c1.b(c1Var, oVar.f372334t, 0, 2, null));
        b2Var.f372188o = view;
        b2Var.f372341d = oVar;
        b2Var.f372183g = y1Var;
        b2Var.f372184h = z1Var;
        return b2Var;
    }

    public final r b(int i16) {
        this.f372344a.f372319e = i16;
        return this;
    }

    public final r c(int i16) {
        this.f372344a.f372315a = i16;
        return this;
    }

    public final r d(int i16) {
        this.f372344a.f372317c = i16;
        return this;
    }

    public final r e(int i16, String textContent, d2 config) {
        kotlin.jvm.internal.o.g(textContent, "textContent");
        kotlin.jvm.internal.o.g(config, "config");
        int iB = j4.f304079a.B(i16);
        int iF = config.f(Integer.valueOf(iB));
        o oVar = this.f372344a;
        oVar.f372321g = iF;
        c1 c1Var = c1.f372194a;
        oVar.f372322h = c1Var.f();
        oVar.f372325k = config.a(Integer.valueOf(iB));
        oVar.f372326l = c1Var.d();
        oVar.f372327m = config.b(Integer.valueOf(iB)) == 1;
        oVar.f372333s = iB < 80;
        this.f372345b = config.g(iB);
        this.f372346c = config.h(iB);
        oVar.f372323i = oVar.f372322h / 2;
        y1 y1Var = this.f372345b;
        if (y1Var != null) {
            y1Var.f372396a = r0 / 2;
        }
        int[] iArrE = config.e(Integer.valueOf(iB));
        if (iArrE.length == 2) {
            oVar.f372329o = iArrE[0];
            oVar.f372330p = iArrE[1];
            k4.f304092a.M2("FinderLiveLevelImageSpan", "setLevel iconSize:" + iArrE[0] + '-' + iArrE[1]);
        }
        oVar.f372328n = q.f372339e.b(config.d(Integer.valueOf(iB)), (oVar.f372330p * 2.0f) / 30);
        oVar.getClass();
        oVar.f372324j = textContent;
        return this;
    }

    public final r f(int i16) {
        this.f372344a.f372316b = i16;
        return this;
    }

    public final r g(int i16) {
        this.f372344a.f372318d = i16;
        return this;
    }

    public final r h(String str) {
        o oVar = this.f372344a;
        if (!(str == null || str.length() == 0)) {
            try {
                oVar.f372320f = Color.parseColor(str);
            } catch (Exception e16) {
                oVar.f372320f = 0;
                m2.e("FinderLiveLevelImageSpan", e16 + ",serverColor:" + str, null);
            }
        }
        return this;
    }
}
