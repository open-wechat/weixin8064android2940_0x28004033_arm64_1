package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class v8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n8 f188240d;

    public v8(n8 n8Var) {
        this.f188240d = n8Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Activity activityG = this.f188240d.f186947d.g();
        ((g70.f) jVar).getClass();
        pp4.u.g(activityG);
    }
}
