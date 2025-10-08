package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.api.LuckyMoneyNewYearStateInfo;
import com.tencent.mm.view.MMPAGView;
import kotlin.Metadata;

@tw4.a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearStateReceiveUI;", "Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBaseUI;", "<init>", "()V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class LuckyMoneyNewYearStateReceiveUI extends LuckyMoneyBaseUI {
    public static final /* synthetic */ int E = 0;
    public LuckyMoneyNewYearStateInfo A;
    public boolean B;
    public s65.v1 C;
    public s65.v1 D;

    /* renamed from: h, reason: collision with root package name */
    public View f137786h;

    /* renamed from: i, reason: collision with root package name */
    public RelativeLayout f137787i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f137788m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f137789n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f137790o;

    /* renamed from: p, reason: collision with root package name */
    public LuckyMoneyAutoScrollView f137791p;

    /* renamed from: q, reason: collision with root package name */
    public LinearLayout f137792q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f137793r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f137794s;

    /* renamed from: t, reason: collision with root package name */
    public RelativeLayout f137795t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f137796u;

    /* renamed from: v, reason: collision with root package name */
    public ImageView f137797v;

    /* renamed from: w, reason: collision with root package name */
    public MMPAGView f137798w;

    /* renamed from: x, reason: collision with root package name */
    public ImageView f137799x;

    /* renamed from: y, reason: collision with root package name */
    public ImageView f137800y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f137801z;

    public final void M6(String str) {
        LuckyMoneyNewYearStateInfo luckyMoneyNewYearStateInfo = this.A;
        if (luckyMoneyNewYearStateInfo == null) {
            kotlin.jvm.internal.o.o("info");
            throw null;
        }
        String strD = com.tencent.mm.plugin.luckymoney.model.r4.d(luckyMoneyNewYearStateInfo.f167536m, str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
            ImageView imageView = this.f137788m;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("newYearGoodImg");
                throw null;
            }
            imageView.setVisibility(0);
            MMPAGView mMPAGView = this.f137798w;
            if (mMPAGView != null) {
                mMPAGView.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("pagVideoView");
                throw null;
            }
        }
        ImageView imageView2 = this.f137788m;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("newYearGoodImg");
            throw null;
        }
        imageView2.setVisibility(8);
        MMPAGView mMPAGView2 = this.f137798w;
        if (mMPAGView2 == null) {
            kotlin.jvm.internal.o.o("pagVideoView");
            throw null;
        }
        mMPAGView2.setVisibility(0);
        MMPAGView mMPAGView3 = this.f137798w;
        if (mMPAGView3 != null) {
            mMPAGView3.post(new ei(str, strD, this));
        } else {
            kotlin.jvm.internal.o.o("pagVideoView");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dn_;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03c5  */
    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 1181
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewYearStateReceiveUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        MMPAGView mMPAGView = this.f137798w;
        if (mMPAGView == null) {
            kotlin.jvm.internal.o.o("pagVideoView");
            throw null;
        }
        if (mMPAGView.getVisibility() == 0) {
            MMPAGView mMPAGView2 = this.f137798w;
            if (mMPAGView2 == null) {
                kotlin.jvm.internal.o.o("pagVideoView");
                throw null;
            }
            mMPAGView2.setVisibility(8);
            MMPAGView mMPAGView3 = this.f137798w;
            if (mMPAGView3 != null) {
                com.tencent.mm.plugin.luckymoney.model.r4.o(mMPAGView3, this.C, this.D);
            } else {
                kotlin.jvm.internal.o.o("pagVideoView");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }
}
