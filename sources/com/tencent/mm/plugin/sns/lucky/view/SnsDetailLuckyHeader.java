package com.tencent.mm.plugin.sns.lucky.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowManager;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.TouchImageView;
import com.tencent.mm.plugin.sns.ui.listener.i;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.x0;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.sdk.platformtools.x8;
import fz3.d;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import je0.c;
import rt.z;
import uw3.k;
import wq4.hw5;
import wq4.hx5;

/* loaded from: classes4.dex */
public class SnsDetailLuckyHeader extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f154217d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f154218e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f154219f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f154220g;

    public SnsDetailLuckyHeader(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f154217d = null;
        a();
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader");
        View viewInflate = View.inflate(getContext(), R.layout.bvc, this);
        this.f154217d = viewInflate.findViewById(R.id.f39613qi);
        this.f154218e = (TextView) viewInflate.findViewById(R.id.f39592pw);
        this.f154219f = (LinearLayout) viewInflate.findViewById(R.id.f39593px);
        this.f154220g = getLinearSeparator();
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader");
    }

    public void b(SnsInfo snsInfo, i iVar) {
        SnsMethodCalculate.markStartTimeMs("setContent", "com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader");
        SnsObject snsObjectE = s5.e(snsInfo);
        hx5 hx5Var = snsObjectE.SnsRedEnvelops;
        if (hx5Var != null) {
            LinkedList linkedList = hx5Var.f401133e;
            if (linkedList.size() != 0) {
                setVisibility(0);
                this.f154218e.setText(getContext().getString(R.string.jcn, Integer.valueOf(snsObjectE.SnsRedEnvelops.f401132d), x8.t((k.e(snsInfo, snsObjectE) * 1.0d) / 100.0d)));
                this.f154217d.setTag(snsInfo);
                this.f154217d.setOnClickListener(iVar.f159815w);
                boolean zIsEmpty = linkedList.isEmpty();
                SnsMethodCalculate.markStartTimeMs("setRewardList", "com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader");
                int iD = j.d(getContext(), 32.0f);
                int iD2 = j.d(getContext(), 6.0f);
                int iD3 = j.d(getContext(), 10.0f);
                int iD4 = j.d(getContext(), 17.0f);
                if (this.f154219f == null) {
                    SnsMethodCalculate.markEndTimeMs("setRewardList", "com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader");
                } else {
                    SnsMethodCalculate.markStartTimeMs("guessWidth", "com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader");
                    float width = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getWidth() - (getResources().getDimension(R.dimen.i_) * 2.0f);
                    SnsMethodCalculate.markEndTimeMs("guessWidth", "com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader");
                    if (linkedList.size() <= 0) {
                        if (this.f154219f.getParent() != null) {
                            this.f154219f.setVisibility(8);
                        }
                        this.f154219f.removeAllViews();
                        this.f154219f.setVisibility(8);
                        this.f154219f.setVisibility(8);
                        SnsMethodCalculate.markEndTimeMs("setRewardList", "com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader");
                    } else {
                        this.f154219f.getParent();
                        this.f154219f.removeAllViews();
                        this.f154219f.setVisibility(0);
                        this.f154219f.setPadding(0, iD2, 0, iD2);
                        ImageView imageView = new ImageView(getContext());
                        imageView.setImageResource(R.raw.friendactivity_luckymoney_icon);
                        imageView.setPadding(iD3, iD4, iD3, 0);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 49;
                        imageView.setLayoutParams(layoutParams);
                        imageView.setClickable(false);
                        imageView.setFocusable(false);
                        this.f154219f.addView(imageView);
                        Context context = getContext();
                        int i16 = SnsCommentDetailUI.C2;
                        int iB = (int) (width - a.b(context, 34));
                        int i17 = iD2 + iD;
                        int i18 = iB / i17;
                        if (iB % i17 > iD) {
                            i18++;
                        }
                        x0 x0Var = new x0(getContext());
                        x0Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                        x0Var.setLineMaxCounte(i18);
                        for (int i19 = 0; i19 < linkedList.size(); i19++) {
                            hw5 hw5Var = (hw5) linkedList.get(i19);
                            ImageView touchImageView = new TouchImageView(getContext());
                            touchImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                            touchImageView.setImageResource(R.drawable.ady);
                            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iD, iD);
                            layoutParams2.setMargins(0, iD2, iD2, 0);
                            touchImageView.setLayoutParams(layoutParams2);
                            touchImageView.setTag(hw5Var.f401112d);
                            ((w) ((z) n0.c(z.class))).da(touchImageView, hw5Var.f401112d, d.f234378a.i());
                            touchImageView.setOnClickListener(iVar.f159804l);
                            x0Var.addView(touchImageView);
                        }
                        this.f154219f.addView(x0Var);
                        this.f154220g.setVisibility(zIsEmpty ? 8 : 0);
                        SnsMethodCalculate.markEndTimeMs("setRewardList", "com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("setContent", "com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader");
                return;
            }
        }
        setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("setContent", "com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader");
    }

    public LinearLayout getLinearSeparator() {
        SnsMethodCalculate.markStartTimeMs("getLinearSeparator", "com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader");
        j.d(getContext(), 2.0f);
        AbsListView.LayoutParams layoutParams = new AbsListView.LayoutParams(-1, 1);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setBackgroundResource(R.drawable.b1u);
        linearLayout.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("getLinearSeparator", "com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader");
        return linearLayout;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        SnsMethodCalculate.markStartTimeMs("setVisibility", "com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader");
        super.setVisibility(i16);
        View view = this.f154217d;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/lucky/view/SnsDetailLuckyHeader", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/lucky/view/SnsDetailLuckyHeader", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.lucky.view.SnsDetailLuckyHeader");
    }

    public SnsDetailLuckyHeader(Context context) {
        super(context);
        this.f154217d = null;
        a();
    }

    public SnsDetailLuckyHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f154217d = null;
        a();
    }
}
