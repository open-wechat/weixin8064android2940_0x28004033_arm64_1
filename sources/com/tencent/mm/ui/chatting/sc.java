package com.tencent.mm.ui.chatting;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class sc implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190153d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f190154e;

    public sc(TextPreviewUI textPreviewUI, com.tencent.mm.storage.i8 i8Var) {
        this.f190154e = textPreviewUI;
        this.f190153d = i8Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = TextPreviewUI.f186689J;
        this.f190154e.R6(this.f190153d);
    }
}
