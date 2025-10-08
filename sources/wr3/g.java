package wr3;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import o55.r;
import oh5.f0;

/* loaded from: classes4.dex */
public final class g extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp f416803d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(pp ppVar) {
        super(3);
        this.f416803d = ppVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement$addCommentClickListener$2");
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement$addCommentClickListener$2");
        kotlin.jvm.internal.o.g(view, "view");
        pp ppVar = this.f416803d;
        if (ppVar != null) {
            r rVarK = ppVar.k();
            com.tencent.mm.plugin.sns.ui.listener.i iVar = ppVar.f160248f;
            rVarK.h(view, iVar.f159816x, iVar.f159803k, iIntValue, iIntValue2);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement$addCommentClickListener$2");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement$addCommentClickListener$2");
        return f0Var;
    }
}
