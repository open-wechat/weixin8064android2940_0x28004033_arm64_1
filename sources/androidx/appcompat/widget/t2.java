package androidx.appcompat.widget;

import android.view.View;

/* loaded from: classes12.dex */
public class t2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Toolbar f5573d;

    public t2(Toolbar toolbar) {
        this.f5573d = toolbar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        u2 u2Var = this.f5573d.R;
        l0.u uVar = u2Var == null ? null : u2Var.f5588e;
        if (uVar != null) {
            uVar.collapseActionView();
        }
    }
}
