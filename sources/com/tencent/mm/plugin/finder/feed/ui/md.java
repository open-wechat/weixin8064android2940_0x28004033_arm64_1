package com.tencent.mm.plugin.finder.feed.ui;

import java.util.LinkedList;

/* loaded from: classes.dex */
public final class md extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveWhiteListUI f104536d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md(FinderLiveWhiteListUI finderLiveWhiteListUI) {
        super(0);
        this.f104536d = finderLiveWhiteListUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = FinderLiveWhiteListUI.B;
        StringBuilder sb6 = new StringBuilder("before updateChooseList size:");
        FinderLiveWhiteListUI finderLiveWhiteListUI = this.f104536d;
        LinkedList linkedList = finderLiveWhiteListUI.f103667y;
        sb6.append(linkedList.size());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveWhiteListUI", sb6.toString(), null);
        linkedList.clear();
        for (od2.a9 a9Var : finderLiveWhiteListUI.A) {
            if (a9Var.f317990a) {
                linkedList.add(a9Var.f317991b);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveWhiteListUI", "after updateChooseList size:" + linkedList.size(), null);
        return oh5.f0.f319900a;
    }
}
