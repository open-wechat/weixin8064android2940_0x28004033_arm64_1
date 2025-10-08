package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.nt0;

/* loaded from: classes.dex */
public final class w4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w5 f99143d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99144e;

    public w4(w5 w5Var, c75.s0 s0Var) {
        this.f99143d = w5Var;
        this.f99144e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FinderJumpInfo finderJumpInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshCloseCommentTips$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nt0 nt0Var = this.f99143d.f99161e.f100496v;
        if (nt0Var != null && (finderJumpInfo = (FinderJumpInfo) nt0Var.getCustom(3)) != null) {
            y42.t2 t2Var = y42.t2.f429717a;
            Context context = this.f99144e.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            y42.t2.g(t2Var, context, new y42.l0(finderJumpInfo), 0, null, 12, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshCloseCommentTips$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
