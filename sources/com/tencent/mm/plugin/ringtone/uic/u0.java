package com.tencent.mm.plugin.ringtone.uic;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.t4;

/* loaded from: classes9.dex */
public final class u0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f149160d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f149161e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vl3.a f149162f;

    public u0(String str, v0 v0Var, vl3.a aVar) {
        this.f149160d = str;
        this.f149161e = v0Var;
        this.f149162f = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        jm3.f[] fVarArr = jm3.f.f281271d;
        v0 v0Var = this.f149161e;
        if (itemId == 0) {
            String str = this.f149160d;
            cm3.i iVarA = xl3.b.a(this.f149162f.getItemId());
            boolean z16 = (iVarA == null || iVarA.f25293r == null || iVarA.i().f298767b == null || !ua4.c.b(iVarA.i())) ? false : true;
            AppCompatActivity activity = v0Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((c3) d05.z.f207384a.a(activity).a(c3.class)).E3(iVarA, str, z16);
            AppCompatActivity activity2 = v0Var.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            tl3.s.a(tl3.u.f365573f, v0Var.getActivity(), 2, str, ((v) d05.z.f207384a.a(activity2).a(v.class)).f149166e, false, null, 48, null);
            return;
        }
        jm3.f[] fVarArr2 = jm3.f.f281271d;
        if (itemId == 1) {
            String str2 = this.f149160d;
            if (str2 == null) {
                v0Var.getClass();
                return;
            }
            AppCompatActivity activity3 = v0Var.getActivity();
            kotlin.jvm.internal.o.g(activity3, "activity");
            b0 b0Var = (b0) d05.z.f207384a.a(activity3).a(b0.class);
            b0Var.getClass();
            r3 r3VarG = r3.g(b0Var.getContext(), b0Var.getContext().getResources().getString(R.string.bon), false, 3, null);
            r3VarG.show();
            kotlinx.coroutines.l.d(b0Var.getLifecycleScope(), null, null, new z(str2, b0Var, r3VarG, null), 3, null);
        }
    }
}
