package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.i47;

/* loaded from: classes.dex */
public final class yk extends d0 {
    public final String H;
    public TextView I;

    /* renamed from: J */
    public ImageView f113708J;
    public TextView K;
    public TextView L;
    public TextView M;
    public i47 N;
    public boolean P;
    public Integer Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk(Context context) {
        super(context, false, null, -1.0f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.H = "FinderLiveLikeRecommendGuidePanel";
        this.N = i47.MMFinderLiveLikeSource_RealnameLikeBubble;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.I = (TextView) rootView.findViewById(R.id.kb_);
        this.f113708J = (ImageView) rootView.findViewById(R.id.a9m);
        this.K = (TextView) rootView.findViewById(R.id.khs);
        this.L = (TextView) rootView.findViewById(R.id.obc);
        this.M = (TextView) rootView.findViewById(R.id.b5d);
        TextView textView = this.K;
        if (textView != null) {
            com.tencent.mm.ui.sj.a(textView);
        }
        TextView textView2 = this.L;
        if (textView2 != null) {
            com.tencent.mm.ui.sj.a(textView2);
        }
        TextView textView3 = this.M;
        if (textView3 != null) {
            com.tencent.mm.ui.sj.a(textView3);
        }
        TextView textView4 = this.I;
        if (textView4 != null) {
            com.tencent.mm.ui.sj.a(textView4);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() {
        y62.nk nkVar;
        LiveMutableData liveMutableData;
        super.F();
        qb2.nc ncVar = qb2.nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = qb2.nc.F;
        if (liveRoomControllerStore == null || (nkVar = (y62.nk) liveRoomControllerStore.controller(y62.nk.class)) == null || (liveMutableData = nkVar.f431348v) == null) {
            return;
        }
        liveMutableData.postValue(new oh5.l(Boolean.valueOf(!this.P), this.N));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void I(d0 d0Var, boolean z16, int i16) throws JSONException, Resources.NotFoundException {
        y62.nk nkVar;
        super.I(d0Var, z16, i16);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_SHOW_LIKE_RECOMMEND_ROLE_BOOLEAN_SYNC, Boolean.TRUE);
        TextView textView = this.K;
        if (textView != null) {
            textView.setOnClickListener(new wk(this));
        }
        TextView textView2 = this.M;
        if (textView2 != null) {
            textView2.setOnClickListener(new xk(this));
        }
        TextView textView3 = this.I;
        if (textView3 != null) {
            String strM = nt0.w1.m();
            if (!(!(strM.length() == 0))) {
                strM = null;
            }
            if (strM == null) {
                strM = nt0.w1.s();
            }
            textView3.setText(strM);
        }
        x05.a.a(this.f113708J, nt0.w1.s());
        Q(3);
        qb2.nc ncVar = qb2.nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = qb2.nc.F;
        if (liveRoomControllerStore == null || (nkVar = (y62.nk) liveRoomControllerStore.controller(y62.nk.class)) == null) {
            return;
        }
        nkVar.g4(120, 40, null);
    }

    public final void Q(int i16) throws JSONException {
        y62.nk nkVar;
        y62.nk nkVar2;
        i47 i47Var = this.N;
        if (i47Var == i47.MMFinderLiveLikeSource_RealnameLikeBubble) {
            qb2.nc ncVar = qb2.nc.f334681a;
            LiveRoomControllerStore liveRoomControllerStore = qb2.nc.F;
            if (liveRoomControllerStore == null || (nkVar2 = (y62.nk) liveRoomControllerStore.controller(y62.nk.class)) == null) {
                return;
            }
            nkVar2.f4(i16, this.Q);
            return;
        }
        if (i47Var == i47.MMFinderLiveLikeSource_ForwardRealnameLikeButton) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 7);
            jSONObject.put("type", i16);
            qb2.nc ncVar2 = qb2.nc.f334681a;
            LiveRoomControllerStore liveRoomControllerStore2 = qb2.nc.F;
            jSONObject.put("friend_wx_username", (liveRoomControllerStore2 == null || (nkVar = (y62.nk) liveRoomControllerStore2.controller(y62.nk.class)) == null) ? null : nkVar.b4());
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.J1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.do0;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int w() {
        return 0;
    }
}
