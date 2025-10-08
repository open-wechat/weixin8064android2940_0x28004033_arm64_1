package com.tencent.mm.plugin.finder.live.widget;

import android.widget.CompoundButton;

/* loaded from: classes3.dex */
public final class xi implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ yi f113634a;

    public xi(yi yiVar) {
        this.f113634a = yiVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        yi yiVar = this.f113634a;
        yiVar.f113701d = yiVar.b().isChecked() ? 1 : 0;
        yiVar.f113700c.onChange();
    }
}
