package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes7.dex */
public class g1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f194801d;

    public g1(PBool pBool) {
        this.f194801d = pBool;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f194801d.value = true;
    }
}
