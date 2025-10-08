package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class b7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderBulletUIC f125822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f125823e;

    public b7(FinderBulletUIC finderBulletUIC, c75.s0 s0Var) {
        this.f125822d = finderBulletUIC;
        this.f125823e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC$refreshBulletLayout$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderBulletUIC finderBulletUIC = this.f125822d;
        boolean z16 = finderBulletUIC.f125463f != 2;
        com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "onSmileyBtnClick: feedId=" + ah0.v.t(finderBulletUIC.f125474t) + "}, isShowSmiley=" + z16, null);
        WeImageView weImageView = (WeImageView) finderBulletUIC.I3().findViewById(R.id.g4v);
        int i16 = R.raw.icons_outlined_keyboard;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "onShowSmileyPanel: feedId=" + ah0.v.t(finderBulletUIC.f125474t) + '}', null);
            finderBulletUIC.K3().setVisibility(0);
            WeImageView weImageView2 = (WeImageView) finderBulletUIC.I3().findViewById(R.id.g4v);
            if (weImageView2 != null) {
                weImageView2.setImageResource(finderBulletUIC.f125476v ? R.raw.icons_outlined_keyboard : R.raw.icons_filled_keyboard);
                weImageView2.setIconColor(finderBulletUIC.getContext().getResources().getColor(finderBulletUIC.f125476v ? R.color.f35552f5 : R.color.f35393an));
            }
            finderBulletUIC.W3(2);
            if (finderBulletUIC.K3().getLayoutParams().height == 0) {
                int iC = com.tencent.mm.ui.nk.c(finderBulletUIC.getActivity());
                boolean z17 = finderBulletUIC.getActivity().getResources().getConfiguration().orientation == 1;
                int i17 = z17 ? finderBulletUIC.getActivity().getResources().getDisplayMetrics().heightPixels / 3 : finderBulletUIC.getActivity().getResources().getDisplayMetrics().heightPixels / 2;
                ChatFooterPanel chatFooterPanelK3 = finderBulletUIC.K3();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, i17);
                if (z17) {
                    layoutParams.bottomMargin = iC;
                } else {
                    layoutParams.setMarginEnd(iC);
                }
                chatFooterPanelK3.setLayoutParams(layoutParams);
            }
            finderBulletUIC.K3().setAlpha(0.0f);
            finderBulletUIC.K3().animate().alpha(1.0f).setDuration(220L).setListener(null).start();
            Context context = this.f125823e.f20431e;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context).hideVKB();
        } else {
            finderBulletUIC.Q3(false);
            finderBulletUIC.Y3();
        }
        if (weImageView != null) {
            weImageView.setTag(Boolean.valueOf(z16));
            if (z16) {
                if (!finderBulletUIC.f125476v) {
                    i16 = R.raw.icons_filled_keyboard;
                }
                weImageView.setImageResource(i16);
            } else {
                weImageView.setImageResource(finderBulletUIC.f125476v ? R.raw.icons_outlined_sticker : R.raw.icons_filled_sticker);
            }
            weImageView.setIconColor(finderBulletUIC.getContext().getResources().getColor(finderBulletUIC.f125476v ? R.color.f35552f5 : R.color.f35393an));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC$refreshBulletLayout$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
