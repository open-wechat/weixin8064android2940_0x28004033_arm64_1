package com.tencent.mm.plugin.finder.feed.ui;

import android.text.Editable;
import android.widget.ImageView;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes6.dex */
public final class a9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCreateVisitorModeUI f103928d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI) {
        super(0);
        this.f103928d = finderLiveCreateVisitorModeUI;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        Editable text;
        FinderLiveCreateVisitorModeUI finderLiveCreateVisitorModeUI = this.f103928d;
        MMEditText mMEditText = finderLiveCreateVisitorModeUI.f103563x;
        if (mMEditText == null || (text = mMEditText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        String strB = j42.k.b(string);
        finderLiveCreateVisitorModeUI.I = strB;
        boolean z16 = !(strB.length() == 0);
        finderLiveCreateVisitorModeUI.V6(z16);
        if (z16) {
            ImageView imageView = finderLiveCreateVisitorModeUI.f103564y;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        } else {
            ImageView imageView2 = finderLiveCreateVisitorModeUI.f103564y;
            if (imageView2 != null) {
                imageView2.setVisibility(4);
            }
        }
        return oh5.f0.f319900a;
    }
}
