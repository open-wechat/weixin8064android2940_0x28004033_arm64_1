package com.tencent.mm.plugin.finder.view;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes2.dex */
public final class gd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMediaLayout f124246d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(FinderMediaLayout finderMediaLayout) {
        super(0);
        this.f124246d = finderMediaLayout;
    }

    @Override // di5.a
    public Object invoke() {
        FinderMediaLayout finderMediaLayout = this.f124246d;
        return new r0(finderMediaLayout.getContext(), finderMediaLayout, new Handler(Looper.getMainLooper()), "Finder.MediaLayout#touchDetector");
    }
}
