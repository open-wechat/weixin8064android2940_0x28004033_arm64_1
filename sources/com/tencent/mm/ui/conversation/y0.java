package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes7.dex */
public class y0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f195308d;

    public y0(PBool pBool) {
        this.f195308d = pBool;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f195308d.value = true;
    }
}
