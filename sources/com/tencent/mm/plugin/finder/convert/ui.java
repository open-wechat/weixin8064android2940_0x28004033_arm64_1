package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderHotSearchUI;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class ui implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f99015d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99016e;

    public ui(RecyclerView recyclerView, c75.s0 s0Var) {
        this.f99015d = recyclerView;
        this.f99016e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedSearchConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        fz fzVar = jz.f126821y1;
        RecyclerView recyclerView = this.f99015d;
        Context context = recyclerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        fz.e(fzVar, context, intent, 0L, null, 0, 0, false, 0, 252, null);
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119227t3).getValue()).p()).intValue() == 1) {
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Context context2 = recyclerView.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            j0Var.getClass();
            xp2.d dVar = xp2.d.f425846a;
            if (dVar.b(oa.a.SEARCH) != 0) {
                tw4.e1.x(context2, dVar.c(oa.a.SEARCH), "", context2.getString(R.string.l_e), null);
            } else {
                ql3.f.INSTANCE.idkeyStat(1265L, 0L, 1L, false);
                intent.setClass(context2, FinderHotSearchUI.class);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderHotSearchUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context2, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderHotSearchUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        } else {
            Context context3 = this.f99016e.f20431e;
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            boolean z16 = np2.c.e(context3).length() > 0;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[3];
            objArr[0] = 2;
            objArr[1] = Integer.valueOf(z16 ? 1 : 2);
            objArr[2] = 2;
            g0Var.c(20971, objArr);
            com.tencent.mm.plugin.finder.assist.j0 j0Var2 = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Context context4 = recyclerView.getContext();
            kotlin.jvm.internal.o.f(context4, "getContext(...)");
            j0Var2.Ed(context4, intent);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedSearchConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
