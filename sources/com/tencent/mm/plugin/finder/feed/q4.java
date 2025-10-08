package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class q4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tn2.n f102939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b7 f102940e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderItem f102941f;

    public q4(tn2.n nVar, b7 b7Var, FinderItem finderItem) {
        this.f102939d = nVar;
        this.f102940e = b7Var;
        this.f102941f = finderItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g42.d dVarR;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$onAttach$replayListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tn2.n nVar = this.f102939d;
        int commentTextLimit = (nVar.n().getCommentTextLimit() / 2) - com.tencent.mm.ui.tools.q3.g(nVar.n().getEditText().getText().toString());
        b7 b7Var = this.f102940e;
        if (commentTextLimit < 0) {
            Context context = b7Var.f100473d;
            tw4.u7.makeText(context, context.getResources().getString(R.string.kby, Integer.valueOf(nVar.n().getCommentTextLimit() / 2)), 0).show();
            ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$onAttach$replayListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        b7Var.r0(nVar.n().getScene(), nVar.n().getMentionListWhenReply(), null);
        io2.d dVar = nVar.n().f123180w1;
        dVar.f271713b.clear();
        dVar.f271712a.clear();
        Context context2 = b7Var.f100473d;
        kotlin.jvm.internal.o.g(context2, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context2 instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context2).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
        if (jzVar != null && (dVarR = pp2.k9.R(jzVar, 0, 1, null)) != null) {
            dVarR.a(new g42.a(24, this.f102941f.getId()));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$onAttach$replayListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
