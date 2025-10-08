package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class na extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f112599d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f112600e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f112601f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na(TextView textView, View view, int i16) {
        super(1);
        this.f112599d = textView;
        this.f112600e = view;
        this.f112601f = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        int iIntValue = ((Number) obj).intValue();
        View view = this.f112600e;
        int color = view.getContext().getResources().getColor(R.color.BW_0_Alpha_0_9);
        TextView textView = this.f112599d;
        textView.setTextColor(color);
        if (this.f112601f == 2) {
            l62.c cVar = l62.c.f296145a;
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            textView.setText(cVar.a(context, iIntValue, 2));
        } else {
            l62.c cVar2 = l62.c.f296145a;
            Context context2 = view.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            textView.setText(cVar2.a(context2, iIntValue, 1));
        }
        return oh5.f0.f319900a;
    }
}
