package com.tencent.mm.plugin.finder.feed;

import android.widget.TextView;

/* loaded from: classes9.dex */
public final class vh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f105038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wh f105039e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f105040f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f105041g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh(String str, wh whVar, boolean z16, int i16) {
        super(0);
        this.f105038d = str;
        this.f105039e = whVar;
        this.f105040f = z16;
        this.f105041g = i16;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f105038d;
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        wh whVar = this.f105039e;
        if (zK0) {
            TextView textView = whVar.f105131p;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            TextView textView2 = whVar.f105131p;
            if (textView2 != null) {
                textView2.setVisibility(0);
                textView2.setText(str);
                textView2.setClickable(this.f105040f);
                textView2.setTextColor(this.f105041g);
            }
        }
        return oh5.f0.f319900a;
    }
}
