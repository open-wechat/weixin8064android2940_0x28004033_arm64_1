package androidx.recyclerview.widget;

import android.view.View;

/* loaded from: classes14.dex */
public class x3 {

    /* renamed from: a, reason: collision with root package name */
    public final w3 f7973a;

    /* renamed from: b, reason: collision with root package name */
    public final v3 f7974b = new v3();

    public x3(w3 w3Var) {
        this.f7973a = w3Var;
    }

    public View a(int i16, int i17, int i18, int i19) {
        w3 w3Var = this.f7973a;
        int iA = w3Var.a();
        int iB = w3Var.b();
        int i26 = i17 > i16 ? 1 : -1;
        View view = null;
        while (i16 != i17) {
            View childAt = w3Var.getChildAt(i16);
            int iC = w3Var.c(childAt);
            int iD = w3Var.d(childAt);
            v3 v3Var = this.f7974b;
            v3Var.f7942b = iA;
            v3Var.f7943c = iB;
            v3Var.f7944d = iC;
            v3Var.f7945e = iD;
            if (i18 != 0) {
                v3Var.f7941a = i18 | 0;
                if (v3Var.a()) {
                    return childAt;
                }
            }
            if (i19 != 0) {
                v3Var.f7941a = i19 | 0;
                if (v3Var.a()) {
                    view = childAt;
                }
            }
            i16 += i26;
        }
        return view;
    }

    public boolean b(View view, int i16) {
        w3 w3Var = this.f7973a;
        int iA = w3Var.a();
        int iB = w3Var.b();
        int iC = w3Var.c(view);
        int iD = w3Var.d(view);
        v3 v3Var = this.f7974b;
        v3Var.f7942b = iA;
        v3Var.f7943c = iB;
        v3Var.f7944d = iC;
        v3Var.f7945e = iD;
        if (i16 == 0) {
            return false;
        }
        v3Var.f7941a = 0 | i16;
        return v3Var.a();
    }
}
