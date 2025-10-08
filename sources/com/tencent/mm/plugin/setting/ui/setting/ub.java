package com.tencent.mm.plugin.setting.ui.setting;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class ub implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wb f152064d;

    public ub(wb wbVar) {
        this.f152064d = wbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsEmailEditUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wb wbVar = this.f152064d;
        if (com.tencent.mm.sdk.platformtools.x8.Y0(wbVar.I3().a().getText().toString())) {
            Activity context = wbVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(rb.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((rb) c1VarA).L3(wk5.n0.q0(wbVar.I3().a().getText().toString()).toString(), true);
        } else {
            wbVar.J3(wbVar.getString(R.string.o73));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsEmailEditUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
