package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes7.dex */
public class h1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f194831d;

    public h1(PBool pBool) {
        this.f194831d = pBool;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f194831d.value = true;
    }
}
