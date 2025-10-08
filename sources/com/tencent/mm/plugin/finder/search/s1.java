package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedSearchUI f118403d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(FinderFeedSearchUI finderFeedSearchUI) {
        super(1);
        this.f118403d = finderFeedSearchUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue >= 0) {
            FinderFeedSearchUI finderFeedSearchUI = this.f118403d;
            if (iIntValue < finderFeedSearchUI.f118119z.size()) {
                sf2.j5 j5Var = (sf2.j5) finderFeedSearchUI.f118119z.get(iIntValue);
                if (j5Var instanceof BaseFinderFeed) {
                    return (BaseFinderFeed) j5Var;
                }
            }
        }
        return null;
    }
}
