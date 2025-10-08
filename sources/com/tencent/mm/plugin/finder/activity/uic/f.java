package com.tencent.mm.plugin.finder.activity.uic;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.sw0;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f96380d;

    public f(o oVar) {
        this.f96380d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String username;
        sw0 sw0Var;
        FinderContact finderContact;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderActivityHeaderInfoUIC$initHeaderView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f96380d;
        Activity context = oVar.getContext();
        vr2 vr2Var = (vr2) this.f96380d.f11289d;
        if (vr2Var == null || (sw0Var = (sw0) vr2Var.getCustom(16)) == null || (finderContact = (FinderContact) sw0Var.getCustom(1)) == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        oVar.M3(context, (128 & 2) != 0 ? null : null, username, (128 & 8) != 0 ? "" : null, (128 & 16) != 0 ? "" : null, (128 & 32) != 0 ? 0 : 0, (128 & 64) != 0 ? 0 : 0, (128 & 128) != 0 ? 59 : 0);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityHeaderInfoUIC$initHeaderView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
