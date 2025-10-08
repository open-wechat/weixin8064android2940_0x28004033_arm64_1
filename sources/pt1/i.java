package pt1;

import android.text.TextUtils;
import com.tencent.mm.storage.j4;
import gf5.f7;
import ru1.j;
import wq4.gg0;
import wq4.rf0;
import wq4.xf0;

/* loaded from: classes10.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final h f330602a;

    /* renamed from: b, reason: collision with root package name */
    public gg0 f330603b;

    /* renamed from: c, reason: collision with root package name */
    public final f7 f330604c;

    /* renamed from: d, reason: collision with root package name */
    public final rf0 f330605d;

    /* renamed from: e, reason: collision with root package name */
    public int f330606e;

    /* renamed from: f, reason: collision with root package name */
    public int f330607f;

    /* renamed from: g, reason: collision with root package name */
    public int f330608g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f330609h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f330610i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f330611j;

    /* renamed from: k, reason: collision with root package name */
    public String f330612k;

    public i(gg0 gg0Var) {
        this.f330610i = true;
        this.f330611j = false;
        this.f330603b = gg0Var;
        this.f330602a = h.summary;
    }

    public xf0 a(boolean z16) {
        if (!z16) {
            return null;
        }
        xf0 xf0Var = new xf0();
        if (this.f330603b == null) {
            this.f330603b = j.a(this.f330604c);
        }
        gg0 gg0Var = this.f330603b;
        xf0Var.f414252d = gg0Var.f399871d;
        xf0Var.f414253e = gg0Var.f399872e;
        xf0Var.f414254f = gg0Var.f399873f;
        xf0Var.f414255g = gg0Var.f399874g;
        xf0Var.f414256h = gg0Var.f399875h;
        xf0Var.f414257i = gg0Var.f399876i;
        xf0Var.f414258m = gg0Var.f399877m;
        xf0Var.f414259n = gg0Var.f399878n;
        xf0Var.f414262q = gg0Var.f399879o;
        xf0Var.f414264s = gg0Var.f399881q;
        xf0Var.A = gg0Var.f399887w;
        xf0Var.H = gg0Var.A;
        xf0Var.I = gg0Var.B;
        return xf0Var;
    }

    public void b(boolean z16, j4 j4Var, boolean z17) {
        f7 f7Var;
        gg0 gg0VarA = this.f330603b;
        if (gg0VarA == null && (f7Var = this.f330604c) != null) {
            gg0VarA = j.a(f7Var);
        }
        if (gg0VarA == null) {
            return;
        }
        if (z17) {
            c(7);
            return;
        }
        boolean zA = g.a(gg0VarA);
        boolean zC = g.c(gg0VarA);
        boolean zB = g.b(gg0VarA.f399878n, 8);
        boolean zIsEmpty = TextUtils.isEmpty(gg0VarA.f399876i);
        int i16 = gg0VarA.f399880p;
        boolean z18 = i16 > 0 && ((long) i16) < System.currentTimeMillis();
        if (zB && zC) {
            c(8);
            return;
        }
        if (z18) {
            c(-2);
            return;
        }
        if (zA) {
            c(3);
            if (zC || zIsEmpty) {
                this.f330608g = 0;
                return;
            } else {
                this.f330608g = 1;
                return;
            }
        }
        if (zC || zIsEmpty) {
            c(3);
            this.f330608g = 0;
        } else {
            this.f330608g = 1;
            c(4);
        }
    }

    public void c(int i16) {
        if (i16 == 7 && this.f330607f == 6 && this.f330610i) {
            this.f330609h = true;
        }
        this.f330607f = i16;
    }

    public i(f7 f7Var) {
        this.f330610i = true;
        this.f330611j = false;
        this.f330604c = f7Var;
        this.f330602a = h.item;
    }

    public i(rf0 rf0Var) {
        this.f330610i = true;
        this.f330611j = false;
        this.f330605d = rf0Var;
        this.f330602a = h.cellset;
    }
}
