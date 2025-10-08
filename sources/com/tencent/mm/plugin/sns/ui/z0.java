package com.tencent.mm.plugin.sns.ui;

import android.os.StrictMode;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f161763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f161764e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseTimeLineItem.BaseViewHolder f161765f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b1 f161766g;

    public z0(b1 b1Var, SnsInfo snsInfo, View view, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        this.f161766g = b1Var;
        this.f161763d = snsInfo;
        this.f161764e = view;
        this.f161765f = baseViewHolder;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseTimeLineItem.BaseViewHolder baseViewHolder = this.f161765f;
        b1 b1Var = this.f161766g;
        View view = this.f161764e;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1$2");
        try {
            com.tencent.mm.plugin.sns.model.s7 s7Var = b1Var.Y.f159689d;
            SnsInfo snsInfo = this.f161763d;
            if (s7Var != null) {
                com.tencent.mm.plugin.sns.statistics.o oVarA = s7Var.a();
                oVarA.getClass();
                SnsMethodCalculate.markStartTimeMs("onLikeEvent", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                if (snsInfo == null) {
                    SnsMethodCalculate.markEndTimeMs("onLikeEvent", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                } else {
                    oVarA.F0.add(snsInfo.getLocalid());
                    oVarA.A0 = r10.size();
                    oVarA.w(snsInfo);
                    SnsMethodCalculate.markEndTimeMs("onLikeEvent", "com.tencent.mm.plugin.sns.statistics.SnsBrowseInfoHelper");
                }
            }
            TextView textView = (TextView) view.findViewById(R.id.f39608qe);
            WeImageView weImageView = (WeImageView) view.findViewById(R.id.f39606qc);
            int i16 = baseViewHolder.f159368h;
            l1 l1Var = b1Var.Y;
            if (i16 == 0) {
                SnsObject snsObjectE = com.tencent.mm.plugin.sns.model.s5.e(snsInfo);
                tv0.w.d(707);
                pw3.x0.V(snsInfo);
                int i17 = snsInfo.field_type;
                snsInfo.isAd();
                snsInfo.getUxinfo();
                int i18 = snsObjectE.LikeCount;
                StrictMode.allowThreadDiskReads();
                baseViewHolder.f159368h = 1;
                snsInfo.setLikeFlag(1);
                com.tencent.mm.plugin.sns.storage.g1.d(snsInfo.getSnsId(), snsInfo);
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
                boolean z16 = l1Var.f159694i;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
                if (z16 && !snsInfo.isSocialAttitudeAd()) {
                    weImageView.setImageResource(R.raw.icons_filled_like);
                    weImageView.setIconColor(view.getResources().getColor(R.color.f35373ac));
                }
                if (textView != null) {
                    textView.setImportantForAccessibility(2);
                    textView.setText(R.string.jam);
                    textView.announceForAccessibility(view.getResources().getString(R.string.j5n));
                    textView.setImportantForAccessibility(1);
                }
                if (snsInfo.isSocialAttitudeAd() && iv3.f4.e()) {
                    pw3.l0.m0();
                }
                com.tencent.mm.plugin.sns.model.d6.n(snsInfo, snsInfo.isAd() ? 7 : 1, null, 0);
                l1Var.f159696k.x(true, snsInfo.getLocalid());
                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.o(pw3.x0.t0(baseViewHolder.f159362e), true);
                if (!snsInfo.isFireworkCheerAd()) {
                    l1Var.f159696k.e((LinearLayout) view, new y0(this), snsInfo);
                }
                if (snsInfo.isAd()) {
                    nr3.z2.f313937a.e(snsInfo);
                }
                com.tencent.mm.plugin.sns.model.q7.f154857a.b(snsInfo, 1);
            } else {
                baseViewHolder.f159368h = 0;
                snsInfo.setLikeFlag(0);
                com.tencent.mm.plugin.sns.storage.g1.d(snsInfo.getSnsId(), snsInfo);
                if (!snsInfo.isSocialAttitudeAd()) {
                    weImageView.setImageResource(R.raw.icons_outlined_like);
                    weImageView.setIconColor(view.getResources().getColor(R.color.f35393an));
                }
                if (textView != null) {
                    textView.setImportantForAccessibility(2);
                    textView.setText(R.string.jc8);
                    textView.announceForAccessibility(view.getResources().getString(R.string.j5p));
                    textView.setImportantForAccessibility(1);
                }
                if (snsInfo.isSocialAttitudeAd() && iv3.f4.e()) {
                    pw3.l0.m0();
                }
                com.tencent.mm.plugin.sns.model.d6.a(snsInfo.getSnsId());
                l1Var.f159696k.x(false, snsInfo.getLocalid());
                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.o(pw3.x0.t0(baseViewHolder.f159362e), false);
                pp ppVar = l1Var.f159696k;
                LinearLayout linearLayout = (LinearLayout) view;
                ppVar.getClass();
                SnsMethodCalculate.markStartTimeMs("doWhileSendUnLiked", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                ppVar.f160244b.f159704s.b(linearLayout);
                linearLayout.setPressed(false);
                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1$2$2");
                SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
                l1Var.f159691f = false;
                SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1$2$2");
                SnsMethodCalculate.markEndTimeMs("doWhileSendUnLiked", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                if (snsInfo.isAd()) {
                    nr3.z2.f313937a.k(snsInfo);
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "In BaseTimeLine, do onLikeClick and exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1$2");
    }
}
