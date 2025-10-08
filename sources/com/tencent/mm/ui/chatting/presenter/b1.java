package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.storage.i8;

/* loaded from: classes3.dex */
public class b1 implements b25.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i8 f189866a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u1 f189867b;

    public b1(u1 u1Var, i8 i8Var) {
        this.f189867b = u1Var;
        this.f189866a = i8Var;
    }

    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[downloadBeforeExport onFailed] MsgId:%s", Long.valueOf(this.f189866a.getMsgId()));
        r0.f190024p--;
        this.f189867b.f190026r = true;
    }
}
