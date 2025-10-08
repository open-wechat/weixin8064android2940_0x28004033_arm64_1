package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderPostTextModifyView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import wq4.k04;

/* loaded from: classes2.dex */
public final class sv extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Context f98860d;

    /* renamed from: e */
    public final /* synthetic */ sf2.n6 f98861e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv(Context context, sf2.n6 n6Var) {
        super(1);
        this.f98860d = context;
        this.f98861e = n6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Context context = this.f98860d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        vi2.u0 u0Var = (vi2.u0) zVar.a((AppCompatActivity) context).a(vi2.u0.class);
        u0Var.getClass();
        sf2.n6 modModel = this.f98861e;
        kotlin.jvm.internal.o.g(modModel, "modModel");
        k04 k04Var = modModel.f355495i;
        String string = k04Var != null ? k04Var.getString(2) : null;
        String string2 = k04Var != null ? k04Var.getString(0) : null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PostEditUIC", "[openProfileUI] nickName:" + string + " userName:" + string2, null);
        if (string2 == null || string2.length() == 0) {
            String string3 = u0Var.getContext().getResources().getString(R.string.nti);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            Activity context2 = u0Var.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context2);
            b4Var.f198353c = string3;
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
        } else {
            Activity context3 = u0Var.getContext();
            MMActivity mMActivity = context3 instanceof MMActivity ? (MMActivity) context3 : null;
            if (mMActivity != null) {
                Intent intent = new Intent();
                intent.putExtra("finder_username", string2);
                FinderPostTextModifyView finderPostTextModifyView = u0Var.G;
                if (finderPostTextModifyView != null) {
                    finderPostTextModifyView.setVisibility(8);
                }
                vi2.o0 o0Var = new vi2.o0(u0Var);
                FrameLayout frameLayout = new FrameLayout(mMActivity);
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setId(R.id.g3v);
                frameLayout.setBackgroundColor(mMActivity.getResources().getColor(R.color.a9e));
                VASCommonFragment vASCommonFragmentB = j45.o0.b("com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI", intent, false, 4, null);
                float fK = (is4.a.k(mMActivity) + com.tencent.mm.ui.oj.p(mMActivity)) * eo2.a.f222480a.a(mMActivity);
                bo2.a aVar = new bo2.a();
                aVar.f17177d = fK;
                aVar.f17178e = new co2.g(mMActivity, 0, 0, 0, false, false, 62, null);
                aVar.f17179f = new co2.c(frameLayout);
                aVar.f17180g = new co2.b(mMActivity, false);
                bo2.q qVarC = aVar.c(j45.t.a(mMActivity));
                qVarC.setOnDrawerWillClose(new com.tencent.mm.plugin.finder.assist.i3(vASCommonFragmentB, mMActivity, qVarC));
                intent.putExtra("key_is_auto_report", false);
                androidx.fragment.app.i2 i2VarBeginTransaction = mMActivity.getSupportFragmentManager().beginTransaction();
                kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
                frameLayout.removeAllViews();
                vASCommonFragmentB.setMenuVisibility(false);
                vASCommonFragmentB.V(new com.tencent.mm.plugin.finder.assist.k3(qVarC, o0Var));
                qVarC.setContentReachTop(new com.tencent.mm.plugin.finder.assist.l3(vASCommonFragmentB));
                i2VarBeginTransaction.k(R.id.g3v, vASCommonFragmentB, null);
                i2VarBeginTransaction.f();
            }
        }
        return oh5.f0.f319900a;
    }
}
