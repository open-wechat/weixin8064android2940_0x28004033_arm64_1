package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class ic implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98004e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f98005f;

    public ic(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, View view) {
        this.f98003d = s0Var;
        this.f98004e = baseFinderFeed;
        this.f98005f = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshRealNameRecommendLayout$2$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fk2.p5 p5Var = fk2.p5.f230556a;
        c75.s0 s0Var = this.f98003d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        p5Var.c(jzVar != null ? jzVar.J3() : null, "follow_like", false, this.f98004e.getItemId(), (48 & 16) != 0 ? null : null, (48 & 32) != 0 ? "" : null);
        s0Var.n(R.id.a_x).callOnClick();
        View view2 = this.f98005f;
        view2.animate().alpha(0.0f).setDuration(200L).setListener(new hc(view2)).start();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshRealNameRecommendLayout$2$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
