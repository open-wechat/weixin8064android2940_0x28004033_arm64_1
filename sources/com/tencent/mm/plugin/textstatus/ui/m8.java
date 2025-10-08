package com.tencent.mm.plugin.textstatus.ui;

import java.security.NoSuchAlgorithmException;

/* loaded from: classes7.dex */
public final class m8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164176d;

    public m8(TextStatusEditActivity textStatusEditActivity) {
        this.f164176d = textStatusEditActivity;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        TextStatusEditActivity textStatusEditActivity = this.f164176d;
        textStatusEditActivity.k7(textStatusEditActivity.U6().f164108b, textStatusEditActivity.U6().f164110d);
    }
}
