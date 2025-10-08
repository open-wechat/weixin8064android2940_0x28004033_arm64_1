package com.tencent.mm.app.plugin;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.u7;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f51046d;

    public a(e eVar) {
        this.f51046d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.AddContact", "check short link timeout", null);
        e eVar = this.f51046d;
        eVar.f51058o.set(true);
        r3 r3Var = eVar.f51052f;
        if (r3Var != null) {
            r3Var.dismiss();
            eVar.f51052f = null;
        }
        Context context = eVar.f51051e;
        u7.makeText(context, context.getString(R.string.f46533yj), 1).show();
        eVar.a(false, null);
    }
}
