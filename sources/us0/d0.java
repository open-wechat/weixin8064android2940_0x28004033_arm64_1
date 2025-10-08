package us0;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class d0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f375281d;

    public d0(f0 f0Var) {
        this.f375281d = f0Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        f0 f0Var = this.f375281d;
        f0Var.f375288f = false;
        AppCompatActivity activity = f0Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((k) d05.z.f207384a.a(activity).a(k.class)).E3(false);
        return true;
    }
}
