package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderTimelineLbsUI;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class qj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f127516d;

    public qj(fl flVar) {
        this.f127516d = flVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fk2.p1.f230543a.d();
        Intent intent = new Intent();
        fz fzVar = jz.f126821y1;
        fl flVar = this.f127516d;
        fz.e(fzVar, flVar.getActivity(), intent, 0L, null, 0, 0, true, 0, 188, null);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        AppCompatActivity activity = flVar.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        j0Var.getClass();
        intent.setClass(mMActivity, FinderTimelineLbsUI.class);
        mMActivity.startActivityForResult(intent, 19999);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
