package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import kotlin.coroutines.Continuation;
import wq4.ms0;
import wq4.s62;

/* loaded from: classes.dex */
public final class g50 extends d0 {
    public final LiveRoomControllerStore H;
    public final String I;

    /* renamed from: J, reason: collision with root package name */
    public final int f111878J;
    public final int K;
    public View L;
    public TextView M;
    public View N;
    public TextView P;
    public View Q;
    public TextView R;
    public TextView S;
    public TextView T;
    public TextView U;
    public View V;
    public View W;
    public TextView X;
    public View Y;
    public s62 Z;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f111879p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g50(Context context, LiveRoomControllerStore store) {
        super(context, false, null, -1.0f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(store, "store");
        this.H = store;
        this.I = "FinderLivingWhiteListPanel";
        this.f111878J = 1;
        this.K = 2;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        M(this.f111497e.getDrawable(R.drawable.clh));
        P();
        this.L = rootView.findViewById(R.id.tbv);
        this.M = (TextView) rootView.findViewById(R.id.f40762st0);
        this.N = rootView.findViewById(R.id.tbt);
        this.P = (TextView) rootView.findViewById(R.id.ssq);
        this.Q = rootView.findViewById(R.id.tbs);
        this.R = (TextView) rootView.findViewById(R.id.ssl);
        this.S = (TextView) rootView.findViewById(R.id.ssr);
        this.T = (TextView) rootView.findViewById(R.id.ssm);
        this.U = (TextView) rootView.findViewById(R.id.f40764st2);
        this.V = rootView.findViewById(R.id.f41934tc1);
        this.W = rootView.findViewById(R.id.ssz);
        this.Y = rootView.findViewById(R.id.ssk);
        TextView textView = (TextView) rootView.findViewById(R.id.kpi);
        this.X = textView;
        if (textView != null) {
            l62.c.f296145a.c(textView);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() {
        super.F();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void I(d0 d0Var, boolean z16, int i16) throws Resources.NotFoundException {
        super.I(d0Var, z16, i16);
        boolean z17 = false;
        if (R().f() && !R().d()) {
            if (!(R().f444033f == 1)) {
                z17 = true;
            }
        }
        this.f111879p0 = z17;
        S();
        this.Z = null;
        S();
    }

    public final Object Q(ms0 ms0Var, Continuation continuation) {
        LiveRoomControllerStore liveRoomControllerStore = this.H;
        rb2.f1 f1Var = new rb2.f1(((zd2.x0) liveRoomControllerStore.business(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) liveRoomControllerStore.business(zd2.x0.class)).f444313m, 23, ms0Var);
        qp2.j.r(f1Var, this.f111497e, null, 0L, 6, null);
        return ch0.h.b(f1Var, continuation);
    }

    public final zd2.q6 R() {
        return (zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) this.H.business(zd2.z0.class)).f444372s).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S() {
        /*
            Method dump skipped, instructions count: 1531
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.g50.S():void");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.f44928ed4;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public String y() {
        boolean zD = R().d();
        Context context = this.f111497e;
        if (zD) {
            String string = context.getString(R.string.nhj);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        String string2 = context.getString(R.string.nhl);
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }
}
