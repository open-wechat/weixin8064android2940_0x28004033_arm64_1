package ud2;

import android.graphics.Color;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class e1 {

    /* renamed from: a, reason: collision with root package name */
    public final h1 f372224a = new h1(null, null, 0, 0, false, 0, 0, false, 0, 0, 0, 0, 0, 0, 0.0f, null, null, 131071, null);

    public final i1 a() {
        h1 h1Var = this.f372224a;
        float f16 = h1Var.f372248j;
        c1 c1Var = c1.f372194a;
        StringBuilder sb6 = new StringBuilder();
        sb6.append((Object) h1Var.f372239a);
        sb6.append((Object) h1Var.f372240b);
        h1Var.f372256r = (int) (f16 + c1Var.o(sb6.toString(), h1Var.f372242d) + h1Var.f372250l + h1Var.f372249k);
        h1Var.f372257s = h1Var.f372244f + h1Var.f372256r + h1Var.f372247i;
        i1 i1Var = new i1(c1.b(c1Var, h1Var.f372257s, 0, 2, null));
        kotlin.jvm.internal.o.g(h1Var, "<set-?>");
        i1Var.f372281e = h1Var;
        return i1Var;
    }

    public final e1 b(int i16, d2 config) {
        kotlin.jvm.internal.o.g(config, "config");
        int iC = config.c(Integer.valueOf(i16));
        h1 h1Var = this.f372224a;
        h1Var.f372251m = iC;
        h1Var.f372252n = c1.f372194a.f();
        h1Var.f372241c = config.a(Integer.valueOf(i16));
        h1Var.f372243e = config.b(Integer.valueOf(i16)) == 1;
        return this;
    }

    public final e1 c(int i16) {
        h1 h1Var = this.f372224a;
        h1Var.f372249k = i16;
        h1Var.f372248j = i16;
        return this;
    }

    public final e1 d(String str, boolean z16) {
        boolean z17 = str == null || str.length() == 0;
        h1 h1Var = this.f372224a;
        if (!z17) {
            try {
                h1Var.f372251m = Color.parseColor(str);
            } catch (Exception e16) {
                m2.e("FinderLiveLevelImageSpan", e16 + ",serverColor:" + str, null);
            }
        } else if (z16) {
            h1Var.f372251m = 0;
        }
        return this;
    }

    public final e1 e(int i16) {
        this.f372224a.f372241c = i16;
        return this;
    }

    public final e1 f(CharSequence content) {
        kotlin.jvm.internal.o.g(content, "content");
        h1 h1Var = this.f372224a;
        h1Var.getClass();
        h1Var.f372239a = content;
        return this;
    }

    public final e1 g(int i16) {
        this.f372224a.f372242d = c1.f372194a.d();
        return this;
    }
}
