package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class l6 implements a12.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FavTagEditUI f95568a;

    public l6(FavTagEditUI favTagEditUI) {
        this.f95568a = favTagEditUI;
    }

    @Override // a12.y
    public void a(String str, String str2) {
        FavTagEditUI favTagEditUI = this.f95568a;
        if (favTagEditUI.f94871h.getTagList().contains(str2)) {
            favTagEditUI.f94871h.p(str);
            return;
        }
        for (int i16 = 0; i16 < favTagEditUI.f94871h.getChildCount(); i16++) {
            View childAt = favTagEditUI.f94871h.getChildAt(i16);
            if (childAt.getClass() == TextView.class) {
                TextView textView = (TextView) childAt;
                if (textView.getText().toString().equals(str)) {
                    textView.setText(str2);
                    childAt.invalidate();
                }
            }
        }
        favTagEditUI.f94871h.v(str, str2);
    }

    @Override // a12.y
    public void b(String str) {
        this.f95568a.f94871h.p(str);
    }
}
