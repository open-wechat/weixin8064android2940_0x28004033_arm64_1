package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes.dex */
public final class t5 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f97075a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f97076b;

    public t5(di5.a aVar, Context context) {
        this.f97075a = aVar;
        this.f97076b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        di5.a aVar = this.f97075a;
        if (aVar != null) {
            aVar.invoke();
        }
        Intent intent = new Intent();
        Context context = this.f97076b;
        intent.setClassName(context, "com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI");
        MMWizardActivity.O6(context, intent);
    }
}
