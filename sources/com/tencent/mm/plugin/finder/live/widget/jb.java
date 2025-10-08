package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.LinkedList;
import wq4.jt1;
import wq4.z61;

/* loaded from: classes.dex */
public final class jb extends d0 {
    public final tb2.e H;
    public final z61 I;

    /* renamed from: J, reason: collision with root package name */
    public final jt1 f112179J;
    public final String K;
    public LinkedList L;
    public final int M;
    public int N;
    public WxRecyclerView P;
    public FrameLayout Q;
    public int R;
    public di5.a S;
    public oh5.l T;
    public final oh5.g U;
    public kotlinx.coroutines.q2 V;
    public final oh5.g W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb(Context context, tb2.e eVar, z61 z61Var, jt1 modInfo) {
        super(context, false, null, -1.0f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(modInfo, "modInfo");
        this.H = eVar;
        this.I = z61Var;
        this.f112179J = modInfo;
        this.K = "FinderLiveChooseRolePanel";
        this.L = new LinkedList();
        this.M = -1;
        int integer = k12.b.f285577e.u1().getInteger(4);
        this.N = integer;
        this.R = integer;
        this.U = oh5.h.a(new ib(context, this));
        this.W = oh5.h.a(new wa(context, this));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object R(com.tencent.mm.plugin.finder.live.widget.jb r18, int r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.jb.R(com.tencent.mm.plugin.finder.live.widget.jb, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.Q = (FrameLayout) rootView.findViewById(R.id.f41156sz1);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) rootView.findViewById(R.id.rls);
        this.P = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter((va) ((oh5.n) this.W).getValue());
        }
        WxRecyclerView wxRecyclerView2 = this.P;
        Context context = this.f111497e;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setLayoutManager(new LinearLayoutManager(context));
        }
        M(context.getDrawable(R.drawable.clh));
        P();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void H() {
        kotlinx.coroutines.q2 q2Var = this.V;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.x0 x0Var = this.E;
        this.V = x0Var != null ? kotlinx.coroutines.l.d(x0Var, null, null, new ab(this, null), 3, null) : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I(com.tencent.mm.plugin.finder.live.widget.d0 r8, boolean r9, int r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.jb.I(com.tencent.mm.plugin.finder.live.widget.d0, boolean, int):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View i() {
        TextView textView = new TextView(this.f111497e);
        textView.setText(textView.getContext().getString(R.string.f47612m93));
        textView.setTextSize(15.0f);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_9));
        return textView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View j() {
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
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.f44962dr0;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public oh5.l o() {
        Context context = this.f111497e;
        String string = context.getString(R.string.mie);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = context.getString(R.string.mic);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return new oh5.l(string, string2);
    }
}
