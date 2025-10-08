package com.tencent.mm.plugin.finder.convert;

import android.widget.TextView;

/* loaded from: classes2.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f98794d;

    public s(TextView textView) {
        this.f98794d = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f98794d.setVisibility(8);
    }
}
