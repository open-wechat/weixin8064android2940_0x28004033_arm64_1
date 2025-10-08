package com.tencent.mm.feature.emoji;

import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public final class x2 implements yp.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r3 f62711a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f62712b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f62713c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f62714d;

    public x2(r3 r3Var, kotlin.jvm.internal.h0 h0Var, boolean z16, di5.l lVar) {
        this.f62711a = r3Var;
        this.f62712b = h0Var;
        this.f62713c = z16;
        this.f62714d = lVar;
    }

    @Override // yp.p
    public void a(boolean z16) {
        r3 r3Var = this.f62711a;
        String str = r3Var.f62610d;
        StringBuilder sb6 = new StringBuilder("download emoji image for single emoticon path: ");
        kotlin.jvm.internal.h0 h0Var = this.f62712b;
        sb6.append(((EmojiInfo) h0Var.f292782d).getMd5());
        sb6.append(", isSuccess: ");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        di5.l lVar = this.f62714d;
        String strB0 = "";
        if (z16) {
            if (this.f62713c) {
                strB0 = ((EmojiInfo) h0Var.f292782d).b0();
                kotlin.jvm.internal.o.f(strB0, "getDecryptPath(...)");
            } else {
                String strFa = r3Var.fa((EmojiInfo) h0Var.f292782d);
                if (strFa.length() == 0) {
                    lVar.invoke("");
                    return;
                }
                strB0 = strFa;
            }
        }
        lVar.invoke(strB0);
    }
}
