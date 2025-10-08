package com.tencent.mm.wallet_core;

import android.view.View;

/* loaded from: classes12.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f200437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f200438e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f200439f;

    public c(e eVar, View view, int i16) {
        this.f200439f = eVar;
        this.f200437d = view;
        this.f200438e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f200439f.a(this.f200437d, this.f200438e);
    }
}
