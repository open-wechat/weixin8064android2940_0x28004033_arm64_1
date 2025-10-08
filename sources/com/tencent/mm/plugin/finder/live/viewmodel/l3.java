package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.sj;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.nc;
import wq4.jo1;

/* loaded from: classes.dex */
public final class l3 extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h */
    public final jo1 f110760h;

    /* renamed from: i */
    public final String f110761i;

    /* renamed from: m */
    public View f110762m;

    /* renamed from: n */
    public View f110763n;

    /* renamed from: o */
    public ImageView f110764o;

    /* renamed from: p */
    public ImageView f110765p;

    /* renamed from: q */
    public TextView f110766q;

    /* renamed from: r */
    public TextView f110767r;

    /* JADX WARN: Illegal instructions before constructor call */
    public l3(Context context, jo1 jo1Var, md2.n4 n4Var, int i16, kotlin.jvm.internal.i iVar) {
        md2.n4 uiMode = (i16 & 4) != 0 ? md2.n4.f304134d : n4Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        super(context, false, uiMode, false, 8, null);
        this.f110760h = jo1Var;
        this.f110761i = "FinderLiveGiftWallTopFirstDialog";
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.ast;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.b5i);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f110762m = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.khs);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f110763n = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.gs3);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f110764o = (ImageView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.hlh);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f110765p = (ImageView) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R.id.cu2);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f110766q = (TextView) viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f110767r = (TextView) viewFindViewById6;
        View view = this.f110762m;
        if (view == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        view.setOnClickListener(new i3(this));
        View view2 = this.f110763n;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("confirmBtn");
            throw null;
        }
        view2.setOnClickListener(new j3(this));
        TextView textView = this.f110767r;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleView");
            throw null;
        }
        sj.a(textView);
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.b0m);
        kotlin.jvm.internal.o.d(viewGroup);
        w(viewGroup, (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.cz));
        ViewGroup viewGroup2 = (ViewGroup) rootView.findViewById(R.id.cgi);
        kotlin.jvm.internal.o.d(viewGroup2);
        w(viewGroup2, (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.bu));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public boolean p() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() throws JSONException {
        oh5.f0 f0Var;
        String string;
        ImageView imageView = this.f110765p;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("avatarImgView");
            throw null;
        }
        x05.a.a(imageView, nt0.w1.s());
        Context context = this.f111732d;
        jo1 jo1Var = this.f110760h;
        String str = "";
        if (jo1Var != null) {
            oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
            String string2 = jo1Var.getString(2);
            if (string2 == null) {
                string2 = "";
            }
            gj0.c cVarA = m1Var.a(new oe2.z3(string2, f40.f119622f));
            ImageView imageView2 = this.f110764o;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("giftImgView");
                throw null;
            }
            ((gj0.b) cVarA).c(imageView2);
            TextView textView = this.f110766q;
            if (textView == null) {
                kotlin.jvm.internal.o.o("descView");
                throw null;
            }
            Object[] objArr = new Object[1];
            String string3 = jo1Var.getString(8);
            if (string3 == null) {
                string3 = "";
            }
            objArr[0] = string3;
            textView.setText(context.getString(R.string.djx, objArr));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ImageView imageView3 = this.f110764o;
            if (imageView3 == null) {
                kotlin.jvm.internal.o.o("giftImgView");
                throw null;
            }
            imageView3.setImageResource(R.drawable.c4i);
            TextView textView2 = this.f110766q;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("descView");
                throw null;
            }
            textView2.setText(context.getString(R.string.djx, ""));
        }
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.T1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 6);
        if (jo1Var != null && (string = jo1Var.getString(0)) != null) {
            str = string;
        }
        jSONObject.put("gift_id", str);
        yc2.p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        super.u();
    }

    public final void w(ViewGroup viewGroup, int i16) {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), i16 + (k0Var != null ? k0Var.isLandscape() : false ? 0 : nk.c(com.tencent.mm.sdk.platformtools.a3.f181960a)));
    }
}
