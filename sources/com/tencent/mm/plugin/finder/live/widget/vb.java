package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class vb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wb f113410d;

    public vb(wb wbVar) {
        this.f113410d = wbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget$initView$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wb wbVar = this.f113410d;
        if (wb.b(wbVar)) {
            kotlinx.coroutines.flow.h2 h2Var = ((zd2.b2) wbVar.getBuContext().a(zd2.b2.class)).f443602x;
            zd2.v1 v1Var = zd2.v1.f444265e;
            ((kotlinx.coroutines.flow.p2) h2Var).e(v1Var);
            wbVar.f(true, v1Var);
            wb.f113515p.c(5, 1, 2);
        } else {
            wb.f113515p.c(5, 0, 2);
            com.tencent.mm.sdk.platformtools.m2.j(wbVar.getTAG(), "trans_stand click,but switch off!", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget$initView$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
