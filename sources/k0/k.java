package k0;

import android.view.View;
import g4.e2;
import g4.f2;

/* loaded from: classes12.dex */
public class k extends f2 {

    /* renamed from: a */
    public boolean f285314a = false;

    /* renamed from: b */
    public int f285315b = 0;

    /* renamed from: c */
    public final /* synthetic */ l f285316c;

    public k(l lVar) {
        this.f285316c = lVar;
    }

    @Override // g4.e2
    public void b(View view) {
        int i16 = this.f285315b + 1;
        this.f285315b = i16;
        l lVar = this.f285316c;
        if (i16 == lVar.f285317a.size()) {
            e2 e2Var = lVar.f285320d;
            if (e2Var != null) {
                e2Var.b(null);
            }
            this.f285315b = 0;
            this.f285314a = false;
            lVar.f285321e = false;
        }
    }

    @Override // g4.f2, g4.e2
    public void c(View view) {
        if (this.f285314a) {
            return;
        }
        this.f285314a = true;
        e2 e2Var = this.f285316c.f285320d;
        if (e2Var != null) {
            e2Var.c(null);
        }
    }
}
