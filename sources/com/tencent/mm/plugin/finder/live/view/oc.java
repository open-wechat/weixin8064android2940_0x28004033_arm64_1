package com.tencent.mm.plugin.finder.live.view;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.ko1;
import wq4.so1;
import wq4.ww1;
import y62.to;

/* loaded from: classes3.dex */
public final class oc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yc f110197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ko1 f110198e;

    public oc(yc ycVar, ko1 ko1Var) {
        this.f110197d = ycVar;
        this.f110198e = ko1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        ww1 ww1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/LiveProductGiftCardWidget$bindAttendButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yc ycVar = this.f110197d;
        ycVar.f110426b.W3(4);
        ycVar.b("attendClick");
        if (!((zd2.v0) ycVar.f110426b.business(zd2.v0.class)).f444232v || !((zd2.v0) ycVar.f110426b.business(zd2.v0.class)).f444226u) {
            tw4.u7.m(ycVar.f110428d.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d_h));
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/LiveProductGiftCardWidget$bindAttendButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        so1 so1Var = (so1) this.f110198e.getCustom(1);
        if (so1Var == null || (ww1Var = (ww1) so1Var.getCustom(10)) == null || (string = ww1Var.getString(1)) == null) {
            string = "";
        }
        if (string.length() > 0) {
            to toVar = ycVar.f110426b;
            aj0.b bVar = aj0.b.P2;
            Bundle bundle = new Bundle();
            bundle.putString("PARAM_FINDER_LIVE_AUTO_INPUT_MSG", string);
            toVar.L3(bVar, bundle);
            com.tencent.mm.sdk.platformtools.m2.j(ycVar.f110427c, "[input-auto-wording]  text = ".concat(string), null);
        } else {
            d72.b.M3(ycVar.f110426b, aj0.b.P2, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/LiveProductGiftCardWidget$bindAttendButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
