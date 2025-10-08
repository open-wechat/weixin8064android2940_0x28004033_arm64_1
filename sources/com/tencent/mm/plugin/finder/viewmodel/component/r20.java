package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.yw3;

/* loaded from: classes.dex */
public final class r20 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f127600d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f127601e;

    public r20(FinderJumpInfo finderJumpInfo, t40 t40Var) {
        this.f127601e = finderJumpInfo;
        this.f127600d = t40Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initPosterEntrance$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo finderJumpInfo = this.f127601e;
        yw3 lite_app_info = finderJumpInfo.getLite_app_info();
        String string = lite_app_info != null ? lite_app_info.getString(3) : null;
        boolean z16 = string == null || string.length() == 0;
        t40 t40Var = this.f127600d;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.SelfUIC", "initPosterEntrance creatorCenterJumpInfo.lite_app_info?.default_url is null or empty", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "initPosterEntrance default_url:" + string, null);
            yw3 lite_app_info2 = finderJumpInfo.getLite_app_info();
            if (lite_app_info2 != null) {
                lite_app_info2.set(3, t40Var.a(string));
            }
        }
        t40Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "openLiteAppCreatorCenter", null);
        t40Var.D3();
        y42.t2.g(y42.t2.f429717a, t40Var.getContext(), new y42.l0(finderJumpInfo), 0, null, 12, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initPosterEntrance$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
