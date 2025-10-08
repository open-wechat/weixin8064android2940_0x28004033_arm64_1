package com.tencent.mm.ui.chatting.component;

import android.view.View;

/* loaded from: classes7.dex */
public final class hk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kk f187516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fa4.b f187517e;

    public hk(kk kkVar, fa4.b bVar) {
        this.f187516d = kkVar;
        this.f187517e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f187517e.f227643b;
        kk kkVar = this.f187516d;
        nj njVar = kkVar.f187684r;
        nj njVar2 = nj.f187856d;
        if (njVar == njVar2) {
            return;
        }
        LoadableTextView loadableTextView = kkVar.f187679m;
        if (loadableTextView == null) {
            kotlin.jvm.internal.o.o("resultTv");
            throw null;
        }
        loadableTextView.setLoading(false);
        LoadableTextView loadableTextView2 = kkVar.f187679m;
        if (loadableTextView2 == null) {
            kotlin.jvm.internal.o.o("resultTv");
            throw null;
        }
        loadableTextView2.expectWidth = ((View) ((oh5.n) kkVar.C).getValue()).getWidth();
        loadableTextView2.requestLayout();
        if (!kotlin.jvm.internal.o.b(str, kkVar.f187687u)) {
            if (!(str.length() == 0)) {
                LoadableTextView loadableTextView3 = kkVar.f187679m;
                if (loadableTextView3 == null) {
                    kotlin.jvm.internal.o.o("resultTv");
                    throw null;
                }
                loadableTextView3.setOriginText(str);
                kkVar.q0(nj.f187858f);
                return;
            }
        }
        LoadableTextView loadableTextView4 = kkVar.f187679m;
        if (loadableTextView4 == null) {
            kotlin.jvm.internal.o.o("resultTv");
            throw null;
        }
        loadableTextView4.setText("");
        kkVar.q0(njVar2);
    }
}
