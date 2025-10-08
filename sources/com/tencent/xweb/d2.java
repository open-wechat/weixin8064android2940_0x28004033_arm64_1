package com.tencent.xweb;

import gg5.w3;
import java.io.File;

/* loaded from: classes6.dex */
public class d2 extends gg5.v0 {

    /* renamed from: f, reason: collision with root package name */
    public final c2 f204230f;

    /* renamed from: g, reason: collision with root package name */
    public final b2 f204231g;

    /* renamed from: h, reason: collision with root package name */
    public final File f204232h;

    /* renamed from: i, reason: collision with root package name */
    public long f204233i;

    public d2(boolean z16, b2 b2Var, String str, String str2) {
        this.f204231g = b2Var;
        c2 c2Var = new c2();
        this.f204230f = c2Var;
        c2Var.f204211a = 0;
        c2Var.f204212b = 0;
        c2Var.f204213c = 1;
        c2Var.f204214d = str;
        c2Var.f204215e = str2;
        c2Var.f204220j = z16;
        this.f204232h = new File(c2Var.f204215e);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[DONT_GENERATE, FINALLY_INSNS, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b7 A[Catch: IOException -> 0x01ba, TRY_LEAVE, TryCatch #2 {IOException -> 0x01ba, blocks: (B:70:0x01b2, B:72:0x01b7), top: B:92:0x01b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01cd A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // gg5.v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(java.lang.Object[] r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.d2.d(java.lang.Object[]):java.lang.Object");
    }

    @Override // gg5.v0
    public void f(Object obj) {
        if (this.f204230f.f204220j) {
            f2.f204268a = null;
            w3.f("HttpDownloadTask", "runtime onCancelled");
        } else {
            w3.f("HttpDownloadTask", "plugin onCancelled");
        }
        b2 b2Var = this.f204231g;
        if (b2Var != null) {
            b2Var.e();
        }
    }

    @Override // gg5.v0
    public void g(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        c2 c2Var = this.f204230f;
        if (iIntValue == 0) {
            c2Var.f204212b = 0;
        } else {
            c2Var.f204212b = -1;
        }
        f2.c(c2Var, this.f204231g, "HttpDownloadTask", num);
    }

    @Override // gg5.v0
    public void h() {
        f2.a("HttpDownloadTask", this.f204230f, this);
    }

    @Override // gg5.v0
    public void i(Object[] objArr) {
        f2.b(this.f204231g, (Integer[]) objArr);
    }
}
