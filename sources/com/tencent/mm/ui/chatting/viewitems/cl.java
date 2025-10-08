package com.tencent.mm.ui.chatting.viewitems;

import android.text.TextUtils;

/* loaded from: classes7.dex */
public class cl implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f190730d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f190731e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dl f190732f;

    public cl(dl dlVar, String str, String str2) {
        this.f190732f = dlVar;
        this.f190730d = str;
        this.f190731e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        vu0.a aVarB = vu0.a.b();
        dl dlVar = this.f190732f;
        aVarB.h(this.f190730d, dlVar.f190826a.M, dlVar.f190828c.F);
        String str = this.f190731e;
        if (TextUtils.isEmpty(str)) {
            str = dlVar.f190827b;
        }
        dlVar.f190826a.N.setText(str);
    }
}
