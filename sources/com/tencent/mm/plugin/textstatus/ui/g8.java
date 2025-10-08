package com.tencent.mm.plugin.textstatus.ui;

import android.graphics.Bitmap;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes7.dex */
public final class g8 implements d30.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f163996a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f163997b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i7 f163998c;

    public g8(String str, TextStatusEditActivity textStatusEditActivity, i7 i7Var) {
        this.f163996a = str;
        this.f163997b = textStatusEditActivity;
        this.f163998c = i7Var;
    }

    @Override // d30.l0
    public final void a(String str, Bitmap bitmap, String str2) throws NoSuchAlgorithmException {
        boolean zK = com.tencent.mm.vfs.w6.k(str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "trydownload imgback end:" + this.f163996a + " path:" + str2 + " bitmap:" + bitmap + " exist:" + zK + " len:" + com.tencent.mm.vfs.w6.l(str2), null);
        if (bitmap == null) {
            s65.a1.f(new c8(this.f163997b));
            return;
        }
        if (zK) {
            TextStatusEditActivity textStatusEditActivity = this.f163997b;
            h7 h7Var = TextStatusEditActivity.f163629p2;
            textStatusEditActivity.k7(str2, 1);
            this.f163997b.H7();
            i7 i7Var = this.f163998c;
            if (i7Var != null) {
                kotlin.jvm.internal.o.d(str2);
                ((l8) i7Var).a(str2);
            }
        } else {
            ((rd5.t0) rd5.t0.f344539d).g(new e8(bitmap, str2, this.f163997b, this.f163998c));
        }
        s65.a1.f(new f8(this.f163997b));
    }
}
