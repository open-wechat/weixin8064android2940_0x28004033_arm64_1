package com.tencent.mm.ui;

/* loaded from: classes7.dex */
public class j9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k9 f195830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f195831e;

    public j9(k9 k9Var, String str) {
        this.f195830d = k9Var;
        this.f195831e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f195830d.n(this.f195831e);
    }
}
