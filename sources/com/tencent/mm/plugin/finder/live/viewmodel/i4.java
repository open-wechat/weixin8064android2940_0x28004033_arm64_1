package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class i4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w4 f110693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f110694e;

    public i4(w4 w4Var, int i16) {
        this.f110693d = w4Var;
        this.f110694e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        di5.l lVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w4 w4Var = this.f110693d;
        e6 e6Var = (e6) ph5.n0.Y(w4Var.f111017o, this.f110694e);
        if (e6Var != null && (lVar = w4Var.f111018p) != null) {
            ((o4) lVar).invoke(e6Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostCameraOptPanelUIC$BeforeOptAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
