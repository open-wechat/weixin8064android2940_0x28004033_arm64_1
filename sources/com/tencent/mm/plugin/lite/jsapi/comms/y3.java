package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.DialogInterface;
import nt0.w6;
import nt0.x7;
import nt0.z7;
import org.json.JSONException;

/* loaded from: classes.dex */
public class y3 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a4 f135216d;

    public y3(a4 a4Var) {
        this.f135216d = a4Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) throws JSONException {
        z7 z7VarA = x7.a();
        a4 a4Var = this.f135216d;
        ((w6) z7VarA).e(a4Var.f134999e);
        a4Var.f135002h.f134947f.a("cancel");
    }
}
