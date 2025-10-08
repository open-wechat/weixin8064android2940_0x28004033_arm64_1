package com.tencent.mm.plugin.finder.member.preview;

import android.widget.TextView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class c implements com.google.android.material.appbar.g {

    /* renamed from: a */
    public final /* synthetic */ int f114279a;

    /* renamed from: b */
    public final /* synthetic */ j f114280b;

    /* renamed from: c */
    public final /* synthetic */ TextView f114281c;

    public c(int i16, j jVar, TextView textView) {
        this.f114279a = i16;
        this.f114280b = jVar;
        this.f114281c = textView;
    }

    @Override // com.google.android.material.appbar.e
    public final void a(AppBarLayout appBarLayout, int i16) {
        float fAbs = Math.abs(i16) / (this.f114279a + this.f114280b.getContext().getResources().getDimension(R.dimen.df));
        TextView textView = this.f114281c;
        if (fAbs > 1.0f) {
            textView.setAlpha(1.0f);
        } else {
            textView.setAlpha(fAbs);
        }
    }
}
