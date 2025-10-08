package com.tencent.mm.plugin.textstatus.ui;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public final class e8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f163957d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f163958e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f163959f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i7 f163960g;

    public e8(Bitmap bitmap, String str, TextStatusEditActivity textStatusEditActivity, i7 i7Var) {
        this.f163957d = bitmap;
        this.f163958e = str;
        this.f163959f = textStatusEditActivity;
        this.f163960g = i7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String path = this.f163958e;
        kotlin.jvm.internal.o.f(path, "$path");
        s54.w.c(this.f163957d, path);
        h7 h7Var = TextStatusEditActivity.f163629p2;
        TextStatusEditActivity textStatusEditActivity = this.f163959f;
        textStatusEditActivity.h7().post(new d8(textStatusEditActivity, path, this.f163960g));
    }
}
