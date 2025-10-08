package com.tencent.mm.ui.chatting.gallery;

import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class pa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f189254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f189255e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f189256f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f189257g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.o f189258h;

    public pa(kotlin.jvm.internal.h0 h0Var, int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        this.f189254d = h0Var;
        this.f189255e = i16;
        this.f189256f = i17;
        this.f189257g = str;
        this.f189258h = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.ipcinvoker.wx_extension.v vVar = (com.tencent.mm.ipcinvoker.wx_extension.v) ((WeakReference) this.f189254d.f292782d).get();
        if (vVar != null) {
            vVar.a(this.f189255e, this.f189256f, this.f189257g, this.f189258h);
        }
    }
}
