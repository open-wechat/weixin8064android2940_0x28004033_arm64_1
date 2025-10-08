package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import wq4.hl4;
import wq4.rv1;

/* loaded from: classes.dex */
public final class o50 extends d0 {
    public WxRecyclerView H;
    public final oh5.g I;

    /* renamed from: J, reason: collision with root package name */
    public hl4 f112685J;
    public rv1 K;
    public int L;
    public di5.l M;
    public final oh5.g N;
    public boolean P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o50(Context context) {
        super(context, false, null, 0.4f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.I = oh5.h.a(new j50(context));
        this.f112685J = hl4.Auto;
        this.L = 1;
        this.N = oh5.h.a(new n50(context, this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) rootView.findViewById(R.id.r6q);
        this.H = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter((m50) ((oh5.n) this.N).getValue());
        }
        WxRecyclerView wxRecyclerView2 = this.H;
        Context context = this.f111497e;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setLayoutManager(new LinearLayoutManager(context));
        }
        M(context.getDrawable(R.drawable.clh));
        P();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() {
        super.F();
        rv1 rv1Var = this.K;
        if (rv1Var != null) {
            if (this.L == 2 || this.P) {
                int integer = rv1Var.getInteger(18);
                int i16 = this.f112685J.f400889d;
                if (integer != i16) {
                    rv1Var.set(18, Integer.valueOf(i16));
                }
            }
            di5.l lVar = this.M;
            if (lVar != null) {
                lVar.invoke(rv1Var);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void H() {
        this.P = true;
        super.H();
    }

    public final void Q(rv1 noticeInfo, int i16, di5.l onChooseTypeListener) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(noticeInfo, "noticeInfo");
        kotlin.jvm.internal.o.g(onChooseTypeListener, "onChooseTypeListener");
        this.P = false;
        this.K = noticeInfo;
        hl4 hl4VarA = hl4.a(noticeInfo.getInteger(18));
        if (hl4VarA == null) {
            hl4VarA = hl4.Auto;
        }
        this.f112685J = hl4VarA;
        this.M = onChooseTypeListener;
        this.L = i16;
        ((m50) ((oh5.n) this.N).getValue()).notifyDataSetChanged();
        d0.J(this, null, false, 0, 7, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View i() {
        int i16 = this.L;
        Context context = this.f111497e;
        if (i16 == 1) {
            TextView textView = new TextView(context);
            textView.setText(textView.getContext().getString(R.string.f47612m93));
            textView.setTextSize(15.0f);
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_9));
            return textView;
        }
        WeImageView weImageView = new WeImageView(context);
        weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_9));
        weImageView.setLayoutParams(new ViewGroup.LayoutParams(is4.a.b(weImageView.getContext(), 24), is4.a.b(weImageView.getContext(), 24)));
        weImageView.setImageResource(R.raw.icons_outlined_close);
        return weImageView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View j() {
        if (this.L != 1) {
            return null;
        }
        TextView textView = new TextView(this.f111497e);
        textView.setText(textView.getContext().getString(R.string.f47613m94));
        textView.setTextSize(15.0f);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35393an));
        textView.setBackgroundDrawable(textView.getContext().getDrawable(R.drawable.f37863jo));
        textView.setMinWidth((int) textView.getContext().getResources().getDimension(R.dimen.f36535df));
        textView.setMinHeight((int) textView.getContext().getResources().getDimension(R.dimen.f36526d7));
        textView.setGravity(17);
        return textView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.do6;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public String y() {
        String string = this.f111497e.getString(R.string.f47601mm3);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
