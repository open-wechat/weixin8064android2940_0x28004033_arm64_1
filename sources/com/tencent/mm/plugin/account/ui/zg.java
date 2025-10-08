package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class zg implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f70001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f70002e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f70003f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SetPwdUI f70004g;

    public zg(SetPwdUI setPwdUI, int i16, int i17, String str) {
        this.f70004g = setPwdUI;
        this.f70001d = i16;
        this.f70002e = i17;
        this.f70003f = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SetPwdUI setPwdUI = this.f70004g;
        setPwdUI.setResult(-1);
        setPwdUI.W6(this.f70001d, this.f70002e, this.f70003f);
    }
}
