package com.tencent.mm.plugin.textstatus.ui;

import java.security.NoSuchAlgorithmException;

/* loaded from: classes7.dex */
public final class d8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f163878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f163879e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i7 f163880f;

    public d8(TextStatusEditActivity textStatusEditActivity, String str, i7 i7Var) {
        this.f163878d = textStatusEditActivity;
        this.f163879e = str;
        this.f163880f = i7Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        h7 h7Var = TextStatusEditActivity.f163629p2;
        TextStatusEditActivity textStatusEditActivity = this.f163878d;
        String path = this.f163879e;
        textStatusEditActivity.k7(path, 1);
        textStatusEditActivity.H7();
        i7 i7Var = this.f163880f;
        if (i7Var != null) {
            kotlin.jvm.internal.o.f(path, "$path");
            ((l8) i7Var).a(path);
        }
    }
}
