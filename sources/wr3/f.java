package wr3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.j1;
import com.tencent.mm.plugin.sns.ui.l1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import di5.r;
import oh5.f0;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class f extends kotlin.jvm.internal.q implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f416801d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pp f416802e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, pp ppVar) {
        super(4);
        this.f416801d = iVar;
        this.f416802e = ppVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        l1 l1Var;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement$addCommentClickListener$1");
        View view = (View) obj;
        mv5 snsCommentInfo = (mv5) obj2;
        String s16 = (String) obj3;
        CharSequence charSequence = (CharSequence) obj4;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement$addCommentClickListener$1");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(snsCommentInfo, "snsCommentInfo");
        kotlin.jvm.internal.o.g(s16, "s");
        kotlin.jvm.internal.o.g(charSequence, "charSequence");
        i iVar = this.f416801d;
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getMDataProvider", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement");
        SnsMethodCalculate.markEndTimeMs("getMDataProvider", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement");
        SnsMethodCalculate.markStartTimeMs("getMViewHolder", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement");
        SnsMethodCalculate.markEndTimeMs("getMViewHolder", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement");
        SnsMethodCalculate.markStartTimeMs("access$buildHolder", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement");
        BaseTimeLineItem.BaseViewHolder baseViewHolderF = iVar.f(iVar.f416806d, iVar.f416805c);
        SnsMethodCalculate.markEndTimeMs("access$buildHolder", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement");
        pp ppVar = this.f416802e;
        if (ppVar != null && (l1Var = ppVar.f160244b) != null) {
            SnsMethodCalculate.markStartTimeMs("createCommentClickListener", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            j1 j1Var = new j1(l1Var, snsCommentInfo, s16, charSequence, baseViewHolderF);
            SnsMethodCalculate.markEndTimeMs("createCommentClickListener", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            j1Var.onClick(view);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement$addCommentClickListener$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement$addCommentClickListener$1");
        return f0Var;
    }
}
