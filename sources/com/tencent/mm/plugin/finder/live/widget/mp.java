package com.tencent.mm.plugin.finder.live.widget;

import android.widget.CheckBox;
import android.widget.CompoundButton;

/* loaded from: classes3.dex */
public final class mp implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rp f112528a;

    public mp(rp rpVar) {
        this.f112528a = rpVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        rp rpVar = this.f112528a;
        CheckBox checkBox = rpVar.f113072p;
        int i16 = 0;
        if (checkBox != null && checkBox.isChecked()) {
            i16 = 1;
        }
        rpVar.Q3(i16);
        com.tencent.mm.plugin.finder.live.viewmodel.f6 f6Var = rpVar.f113074r;
        if (f6Var != null) {
            f6Var.onChange();
        }
        rp.N3(rpVar);
    }
}
