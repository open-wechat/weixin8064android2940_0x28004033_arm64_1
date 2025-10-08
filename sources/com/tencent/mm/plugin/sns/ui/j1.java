package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import wq4.mv5;

/* loaded from: classes4.dex */
public class j1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final BaseTimeLineItem.BaseViewHolder f159552d;

    /* renamed from: e, reason: collision with root package name */
    public final String f159553e;

    /* renamed from: f, reason: collision with root package name */
    public final CharSequence f159554f;

    /* renamed from: g, reason: collision with root package name */
    public final mv5 f159555g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l1 f159556h;

    public j1(l1 l1Var, mv5 mv5Var, String str, CharSequence charSequence, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        this.f159556h = l1Var;
        this.f159554f = "";
        this.f159553e = str;
        this.f159555g = mv5Var;
        this.f159552d = baseViewHolder;
        this.f159554f = charSequence;
    }

    public static /* synthetic */ mv5 a(j1 j1Var) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener");
        mv5 mv5Var = j1Var.f159555g;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener");
        return mv5Var;
    }

    public static /* synthetic */ BaseTimeLineItem.BaseViewHolder b(j1 j1Var) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener");
        BaseTimeLineItem.BaseViewHolder baseViewHolder = j1Var.f159552d;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener");
        return baseViewHolder;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/BaseTimeLine$CommentClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseTimeLineItem.BaseViewHolder baseViewHolder = this.f159552d;
        if (!com.tencent.mm.plugin.sns.storage.r2.h(baseViewHolder.f159360d)) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/BaseTimeLine$CommentClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener");
            return;
        }
        baseViewHolder.M = view;
        mv5 mv5Var = this.f159555g;
        l1 l1Var = this.f159556h;
        if (mv5Var != null && l1Var.f159696k.i(baseViewHolder.f159358c) != null) {
            com.tencent.mm.plugin.sns.ui.widget.e3.f161263a.c(pw3.x0.t0(l1Var.f159696k.i(baseViewHolder.f159358c).field_snsId), mv5Var);
        }
        if (mv5Var != null && (str2 = mv5Var.f405204d) != null && str2.equals(l1Var.f159703r)) {
            hy hyVar = l1Var.f159699n;
            if (hyVar != null && hyVar.f158732g) {
                l1Var.g();
                l1Var.f159699n.f158732g = false;
            }
            o55.r rVar = new o55.r(l1.a(l1Var));
            g1 g1Var = new g1(this);
            i1 i1Var = new i1(this);
            int[] iArr = new int[2];
            if (view.getTag(R.id.ohu) instanceof int[]) {
                iArr = (int[]) view.getTag(R.id.ohu);
            }
            rVar.h(view, g1Var, i1Var, iArr[0], iArr[1]);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/BaseTimeLine$CommentClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener");
            return;
        }
        new SnsInfo();
        SnsInfo snsInfoI = l1Var.f159696k.i(baseViewHolder.f159358c);
        if (snsInfoI.isInValid()) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/BaseTimeLine$CommentClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener");
            return;
        }
        if (!uw3.k.a(snsInfoI)) {
            ww3.d.a(baseViewHolder.T.getContext(), baseViewHolder.T.g(0));
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/BaseTimeLine$CommentClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener");
            return;
        }
        tv0.w.d(742);
        com.tencent.mm.plugin.sns.model.s5.e(snsInfoI);
        pw3.x0.V(snsInfoI);
        snsInfoI.isAd();
        snsInfoI.getUxinfo();
        if (mv5Var.f405210m == 0) {
            long j16 = mv5Var.f405215r;
        }
        String str3 = mv5Var.f405204d;
        String str4 = l1.a(l1Var).getString(R.string.f48997je0) + this.f159553e;
        l1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("performCommentClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        String str5 = baseViewHolder.f159360d + str4;
        l1Var.f159702q = str5;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseTimeLine", "[performCommentClick] onCommentClick:  commentkey " + l1Var.f159702q + " " + baseViewHolder.f159360d + " position:" + baseViewHolder.f159358c, null);
        l1Var.f159697l.setTag(snsInfoI);
        l1Var.e();
        l1Var.f159697l.setVisibility(0);
        l1Var.f159697l.D(l1Var.d(str5, 0));
        l1Var.f159697l.setCommentHint(str4 + l1Var.f159686a.getString(R.string.j8z));
        l1Var.f159697l.setSnsInfo(snsInfoI);
        if (snsInfoI.isAd() && mv5Var != null && (str = mv5Var.f405204d) != null && str.equals(snsInfoI.getUserName())) {
            l1Var.f159697l.D(l1Var.d(str5, 1));
        }
        l1Var.b(snsInfoI);
        l1Var.f159697l.setCommentInfo(mv5Var);
        l1Var.f159697l.J(l1.B, str5);
        l1Var.f159697l.post(new a1(l1Var));
        l1Var.f159697l.K(false);
        l1Var.k(baseViewHolder);
        SnsMethodCalculate.markEndTimeMs("performCommentClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/BaseTimeLine$CommentClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener");
    }
}
