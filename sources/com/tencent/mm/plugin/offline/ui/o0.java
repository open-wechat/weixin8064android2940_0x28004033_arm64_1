package com.tencent.mm.plugin.offline.ui;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class o0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f143887d;

    public o0(a1 a1Var) {
        this.f143887d = a1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        pd3.l.a();
        a1 a1Var = this.f143887d;
        Activity activity = a1Var.f143781a;
        tw4.e1.S(activity, activity.getResources().getString(R.string.l1k));
        a1.a(a1Var);
    }
}
