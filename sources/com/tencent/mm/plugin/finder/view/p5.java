package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import kotlin.Result;

/* loaded from: classes2.dex */
public final class p5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f124784d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f124785e;

    public p5(kotlinx.coroutines.q qVar, TextView textView) {
        this.f124784d = qVar;
        this.f124785e = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Result.Companion companion = Result.INSTANCE;
        this.f124784d.resumeWith(Result.m311constructorimpl(this.f124785e));
    }
}
