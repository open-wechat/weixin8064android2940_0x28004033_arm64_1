package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes.dex */
public final class u5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f97100d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f97101e;

    public u5(di5.a aVar, Context context) {
        this.f97100d = aVar;
        this.f97101e = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        di5.a aVar = this.f97100d;
        if (aVar != null) {
            aVar.invoke();
        }
        Intent intent = new Intent();
        Context context = this.f97101e;
        intent.setClassName(context, "com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI");
        MMWizardActivity.O6(context, intent);
    }
}
