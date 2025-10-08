package com.tencent.mm.plugin.finder.feed.ui;

import android.widget.TextView;

/* loaded from: classes3.dex */
public final class p9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveDelManagerUI f104623d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9(FinderLiveDelManagerUI finderLiveDelManagerUI) {
        super(1);
        this.f104623d = finderLiveDelManagerUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FinderLiveDelManagerUI finderLiveDelManagerUI = this.f104623d;
        if (zBooleanValue) {
            TextView textView = finderLiveDelManagerUI.f103569g;
            if (textView != null) {
                textView.setVisibility(0);
            }
        } else {
            TextView textView2 = finderLiveDelManagerUI.f103569g;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
