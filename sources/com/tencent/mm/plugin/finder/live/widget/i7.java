package com.tencent.mm.plugin.finder.live.widget;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class i7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p7 f112062d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerView f112063e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(p7 p7Var, WxRecyclerView wxRecyclerView) {
        super(1);
        this.f112062d = p7Var;
        this.f112063e = wxRecyclerView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        WxRecyclerView wxRecyclerView = this.f112063e;
        p7 p7Var = this.f112062d;
        if (iIntValue <= 0) {
            TextView textView = p7Var.M;
            if (textView != null) {
                textView.setText(wxRecyclerView.getResources().getString(R.string.d5i));
            }
        } else {
            TextView textView2 = p7Var.M;
            if (textView2 != null) {
                textView2.setText(wxRecyclerView.getResources().getString(R.string.d5h, Integer.valueOf(iIntValue)));
            }
        }
        return oh5.f0.f319900a;
    }
}
