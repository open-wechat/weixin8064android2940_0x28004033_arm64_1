package com.tencent.mm.plugin.finder.search;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class m2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f118338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderContact f118339e;

    public m2(p2 p2Var, FinderContact finderContact) {
        this.f118338d = p2Var;
        this.f118339e = finderContact;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/FinderHotSearchInfoDialog$initDialog$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String username = this.f118339e.getUsername();
        if (username == null) {
            username = "";
        }
        p2 p2Var = this.f118338d;
        p2Var.getClass();
        Intent intent = new Intent();
        intent.putExtra("finder_username", username);
        intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
        fz.e(jz.f126821y1, p2Var.f118370a, intent, 0L, null, 0, 1, false, 0, 192, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(p2Var.f118370a, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/FinderHotSearchInfoDialog$initDialog$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
