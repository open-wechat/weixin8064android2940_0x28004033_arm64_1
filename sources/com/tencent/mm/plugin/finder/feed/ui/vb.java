package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes7.dex */
public final class vb extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePostSelectContactUI f104818d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb(FinderLivePostSelectContactUI finderLivePostSelectContactUI) {
        super(1);
        this.f104818d = finderLivePostSelectContactUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(this.f104818d.H.contains(it));
    }
}
