package com.tencent.mm.plugin.luckymoney.ui;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class ll extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f138540d = ba5.c.a(4);

    /* renamed from: e, reason: collision with root package name */
    public final int f138541e = ba5.c.a(8);

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138542f;

    public ll(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI) {
        this.f138542f = luckyMoneyPickEnvelopeUI;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        int iCeil = (int) Math.ceil(((ArrayList) this.f138542f.f137874u).size() / 3.0f);
        int iT0 = recyclerView.t0(view);
        int iCeil2 = (int) Math.ceil((iT0 + 1) / 3.0f);
        int i16 = this.f138540d;
        if (iCeil2 == 0) {
            rect.top = i16 * 2;
            rect.bottom = i16 * 2;
        } else if (iCeil2 == iCeil) {
            rect.top = i16;
            rect.bottom = i16 * 2;
        } else {
            rect.top = i16;
            rect.bottom = i16;
        }
        int i17 = iT0 % 3;
        int i18 = this.f138541e;
        if (i17 == 0) {
            rect.left = i18;
            rect.right = i18 / 3;
        } else if (i17 == 1) {
            rect.left = (i18 * 2) / 3;
            rect.right = (i18 * 2) / 3;
        } else {
            rect.left = i18 / 3;
            rect.right = i18;
        }
    }
}
