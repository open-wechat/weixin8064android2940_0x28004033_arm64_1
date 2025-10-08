package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ga f189347e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f189348f;

    public t0(n0 n0Var, com.tencent.mm.storage.i8 i8Var, ga gaVar, String str) {
        this.f189346d = i8Var;
        this.f189347e = gaVar;
        this.f189348f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.pluginsdk.model.app.t0.d(this.f189346d, new s0(this));
    }
}
