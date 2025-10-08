package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class ue implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99008d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.f1 f99009e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xe f99010f;

    public ue(c75.s0 s0Var, sf2.f1 f1Var, xe xeVar) {
        this.f99008d = s0Var;
        this.f99009e = f1Var;
        this.f99010f = xeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert$refreshRealNameRecommendLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f99008d;
        Context context = s0Var.f20431e;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        FinderLikeDrawer finderLikeDrawer = activity != null ? (FinderLikeDrawer) activity.findViewById(R.id.szv) : null;
        if (finderLikeDrawer != null) {
            c75.s0 s0Var2 = this.f99008d;
            sf2.f1 f1Var = this.f99009e;
            FinderItem feedObject = f1Var.getFeedObject();
            xe xeVar = this.f99010f;
            xeVar.getClass();
            FinderLikeDrawer.w(finderLikeDrawer, s0Var2, feedObject, f1Var.getLikeBuffer(), xeVar.L(s0Var), null, null, 48, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert$refreshRealNameRecommendLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
