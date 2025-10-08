package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class we extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f128185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ze f128186e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f128187f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f128188g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we(View view, ze zeVar, TextView textView, FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(1);
        this.f128185d = view;
        this.f128186e = zeVar;
        this.f128187f = textView;
        this.f128188g = finderFullSeekBarLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, Resources.NotFoundException {
        if (((Boolean) obj).booleanValue()) {
            ze zeVar = this.f128186e;
            this.f128185d.setBackgroundColor(zeVar.getContext().getResources().getColor(R.color.a9e));
            String string = zeVar.getContext().getResources().getString(R.string.f2c);
            TextView textView = this.f128187f;
            textView.setText(string);
            textView.setTextColor(zeVar.getContext().getResources().getColor(R.color.BW_100_Alpha_0_3));
        }
        this.f128188g.v("");
        return oh5.f0.f319900a;
    }
}
