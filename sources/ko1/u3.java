package ko1;

import java.util.List;

/* loaded from: classes10.dex */
public final class u3 implements e75.a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f292482a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d4 f292483b;

    public u3(d4 d4Var) {
        this.f292483b = d4Var;
    }

    @Override // e75.a
    public void a(int i16, boolean z16) {
        boolean z17 = z16 ^ this.f292482a;
        d4 d4Var = this.f292483b;
        List list = d4Var.f291933f;
        int iE = ph5.c0.e(list, 0, list.size(), new t3(Integer.valueOf(i16)));
        if (iE >= 0) {
            return;
        }
        int i17 = i16 + iE + 1;
        if (d4Var.f291935h.get(i17) == z17) {
            return;
        }
        int i18 = (-iE) - 2;
        jo1.l lVar = (jo1.l) d4Var.f291932e.get(i17);
        if (z17) {
            d4Var.f291936i += lVar.f281570a;
            d4Var.f291937m++;
        } else {
            d4Var.f291936i -= lVar.f281570a;
            d4Var.f291937m--;
        }
        d4Var.f291931d.X6(d4Var.f291936i, d4Var.f291932e.size(), d4Var.f291937m);
        d4Var.f291935h.set(i17, z17);
        d4Var.notifyItemChanged(i16, "");
        if (i18 >= 0) {
            d4Var.notifyItemChanged(((Number) ((oh5.l) d4Var.f291933f.get(i18)).f319907d).intValue(), "");
        }
    }

    @Override // e75.a
    public boolean b(int i16) {
        return this.f292483b.getItemViewType(i16) == 0;
    }

    @Override // e75.a
    public boolean c(int i16) {
        d4 d4Var = this.f292483b;
        List list = d4Var.f291933f;
        int iE = ph5.c0.e(list, 0, list.size(), new s3(Integer.valueOf(i16)));
        if (iE >= 0) {
            return false;
        }
        return d4Var.f291935h.get((i16 + iE) + 1) ^ this.f292482a;
    }
}
