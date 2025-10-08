package com.tencent.mm.plugin.multitalk.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;

/* loaded from: classes3.dex */
public class q implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTalkMainUI f141485d;

    public q(MultiTalkMainUI multiTalkMainUI) {
        this.f141485d = multiTalkMainUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        AppCompatActivity context = this.f141485d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
