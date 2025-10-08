package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class tb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wb f113202d;

    public tb(wb wbVar) {
        this.f113202d = wbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget$initView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wb wbVar = this.f113202d;
        if (wb.b(wbVar)) {
            kotlinx.coroutines.flow.h2 h2Var = ((zd2.b2) wbVar.getBuContext().a(zd2.b2.class)).f443603y;
            zd2.t1 t1Var = zd2.t1.f444082f;
            ((kotlinx.coroutines.flow.p2) h2Var).e(t1Var);
            wbVar.e(true, t1Var);
            wb.f113515p.b(4, 1, 3);
        } else {
            wb.f113515p.b(4, 0, 3);
            com.tencent.mm.sdk.platformtools.m2.j(wbVar.getTAG(), "range_fullscreen click,but switch off!", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget$initView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
