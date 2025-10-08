package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import nt0.w6;
import nt0.x7;
import nt0.z7;

/* loaded from: classes.dex */
public class a4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f134998d;

    /* renamed from: e */
    public final /* synthetic */ String f134999e;

    /* renamed from: f */
    public final /* synthetic */ Intent f135000f;

    /* renamed from: g */
    public final /* synthetic */ boolean f135001g;

    /* renamed from: h */
    public final /* synthetic */ b4 f135002h;

    public a4(b4 b4Var, Context context, String str, Intent intent, boolean z16) {
        this.f135002h = b4Var;
        this.f134998d = context;
        this.f134999e = str;
        this.f135000f = intent;
        this.f135001g = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f134998d;
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, context.getString(R.string.yv), this.f134998d.getString(R.string.zq), true, true, new y3(this));
        z7 z7VarA = x7.a();
        ((w6) z7VarA).a(this.f134999e, "", new z3(this, r3VarP));
    }
}
