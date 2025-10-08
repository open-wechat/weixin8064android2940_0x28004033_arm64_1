package com.tencent.mm.plugin.luckymoney.model;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class g3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h3 f136671d;

    public g3(h3 h3Var) {
        this.f136671d = h3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Context context = this.f136671d.f136682b;
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }
}
