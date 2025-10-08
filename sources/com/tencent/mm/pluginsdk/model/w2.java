package com.tencent.mm.pluginsdk.model;

/* loaded from: classes6.dex */
public class w2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object[] f179173d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x2 f179174e;

    public w2(x2 x2Var, Object[] objArr) {
        this.f179174e = x2Var;
        this.f179173d = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f179174e.e(this.f179173d);
    }
}
