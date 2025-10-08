package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes7.dex */
public class sk implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f188093d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f188094e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ mk f188095f;

    public sk(mk mkVar, Intent intent, String str) {
        this.f188095f = mkVar;
        this.f188093d = intent;
        this.f188094e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f188095f.k0(this.f188093d, this.f188094e);
    }
}
