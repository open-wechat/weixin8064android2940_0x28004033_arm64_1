package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class mw extends f {

    /* renamed from: h */
    public di5.a f112544h;

    /* renamed from: i */
    public com.tencent.mm.plugin.finder.live.plugin.i f112545i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw(Context context) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.f111735g.c(context.getResources().getDrawable(R.drawable.cof));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View b() {
        WeImageView weImageView = new WeImageView(this.f111732d);
        weImageView.setImageResource(R.raw.icons_filled_close);
        weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_3));
        weImageView.setLayoutParams(new ViewGroup.LayoutParams(is4.a.b(weImageView.getContext(), 24), is4.a.b(weImageView.getContext(), 24)));
        return weImageView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View c() {
        WeImageView weImageView = new WeImageView(this.f111732d);
        weImageView.setImageResource(R.raw.icons_outlined_help);
        weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_3));
        weImageView.setLayoutParams(new ViewGroup.LayoutParams(is4.a.b(weImageView.getContext(), 24), is4.a.b(weImageView.getContext(), 24)));
        return weImageView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dj1;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.nr7);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new lw(this));
        }
        b32.g gVar = b32.h.f11556a;
        zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        b32.s1 s1VarB = gVar.b(v0Var != null ? v0Var.f444185n : null);
        TextView textView = (TextView) rootView.findViewById(R.id.kou);
        if (textView == null) {
            return;
        }
        Object[] objArr = new Object[1];
        objArr[0] = s1VarB != null ? s1VarB.G0() : "";
        textView.setText(this.f111732d.getString(R.string.lv_, objArr));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void t() {
        di5.a aVar = this.f112544h;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
