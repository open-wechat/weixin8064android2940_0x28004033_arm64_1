package com.tencent.mm.plugin.finder.feed.model;

import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class s5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPoiFeedLoader f102460d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(FinderPoiFeedLoader finderPoiFeedLoader) {
        super(0);
        this.f102460d = finderPoiFeedLoader;
    }

    @Override // di5.a
    public Object invoke() {
        ga gaVar = new ga();
        gaVar.f102036e = new WeakReference(this.f102460d);
        return gaVar;
    }
}
