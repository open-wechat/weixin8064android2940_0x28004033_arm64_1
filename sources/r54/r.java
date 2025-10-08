package r54;

import android.view.View;
import p64.x1;

/* loaded from: classes10.dex */
public final class r implements p64.g1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f342581a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f342582b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x1 f342583c;

    public r(a0 a0Var, View view, x1 x1Var) {
        this.f342581a = a0Var;
        this.f342582b = view;
        this.f342583c = x1Var;
    }

    @Override // p64.g1
    public void onChange(int i16) {
        a0 a0Var = this.f342581a;
        String str = a0Var.f342459v1;
        x1 x1Var = this.f342583c;
        if (x1Var != null) {
            x1Var.f325490k = null;
        }
        a0Var.P(i16);
    }
}
