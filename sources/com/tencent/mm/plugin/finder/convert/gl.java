package com.tencent.mm.plugin.finder.convert;

import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class gl implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ TextView f97883d;

    /* renamed from: e */
    public final /* synthetic */ hl f97884e;

    /* renamed from: f */
    public final /* synthetic */ TextView f97885f;

    public gl(TextView textView, hl hlVar, TextView textView2) {
        this.f97883d = textView;
        this.f97884e = hlVar;
        this.f97885f = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        TextView textView = this.f97883d;
        textView.getViewTreeObserver().removeOnPreDrawListener(this);
        int[] iArr = new int[2];
        textView.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        this.f97885f.getLocationInWindow(iArr2);
        textView.setMaxWidth(iArr2[0] - iArr[0]);
        this.f97884e.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePurchaseListConvert", "adjustNickNameWidth maxWidth:" + textView.getMaxWidth() + ",nicknamePos:" + iArr[0] + '-' + iArr[1] + ", tipsPos:" + iArr2[0] + '-' + iArr2[1], null);
        if (textView.getMaxWidth() <= 0) {
            textView.setMaxWidth(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.db));
        }
        return true;
    }
}
