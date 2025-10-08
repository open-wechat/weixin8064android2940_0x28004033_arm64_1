package com.tencent.mm.ui.chatting.gallery;

import java.util.HashSet;

/* loaded from: classes3.dex */
public class ha implements d30.a0 {

    /* renamed from: f, reason: collision with root package name */
    public static ha f189008f;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f189009d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public d30.a0 f189010e;

    public static ha a() {
        if (f189008f == null) {
            f189008f = new ha();
        }
        return f189008f;
    }

    @Override // d30.a0
    public void f(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, String str2, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        String str3;
        d30.a0 a0Var = this.f189010e;
        if (a0Var != null) {
            str3 = str;
            a0Var.f(j16, j17, str, i16, i17, obj, i18, i19, str2, n1Var);
        } else {
            str3 = str;
            com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(str3, j17);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageHDDownloadAndSaveMgr", "[oreh download_and_save] hdImg end at background, msgLocalId:%d", Long.valueOf(i8VarCh.getMsgId()));
            n0.j(com.tencent.mm.sdk.platformtools.a3.f181960a, i8VarCh, false);
        }
        this.f189009d.remove(new g73.a(j17, str3));
    }

    @Override // d30.a0
    public void p(long j16, long j17, String str, int i16, int i17, Object obj) {
        d30.a0 a0Var = this.f189010e;
        if (a0Var != null) {
            a0Var.p(j16, j17, str, i16, i17, obj);
        }
        this.f189009d.remove(new g73.a(j17, str));
    }

    @Override // d30.a0
    public void q(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, com.tencent.mm.modelbase.n1 n1Var) {
        d30.a0 a0Var = this.f189010e;
        if (a0Var != null) {
            a0Var.q(j16, j17, str, i16, i17, obj, i18, i19, n1Var);
        }
    }
}
