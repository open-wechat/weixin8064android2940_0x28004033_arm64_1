package com.tencent.mm.plugin.finder.convert;

import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class oa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f98474d;

    public oa(ViewGroup viewGroup) {
        this.f98474d = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f98474d.setVisibility(8);
    }
}
