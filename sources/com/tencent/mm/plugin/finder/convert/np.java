package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class np implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98425d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f98426e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pp f98427f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f98428g;

    public np(c75.s0 s0Var, sf2.r1 r1Var, pp ppVar, int i16) {
        this.f98425d = s0Var;
        this.f98426e = r1Var;
        this.f98427f = ppVar;
        this.f98428g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intent intent;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderNewStyle2BigCardConvert$setSeeLaterLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f98425d.f20431e;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            sf2.r1 r1Var = this.f98426e;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            boolean z16 = false;
            if (activity != null && (intent = activity.getIntent()) != null && intent.getIntExtra("key_comment_scene", 0) == 285) {
                z16 = true;
            }
            if (we2.u0.f391426a.a("FinderNewStyle2BigCardConvert", "click", mMActivity, r1Var, false, !z16, 0.0f)) {
                this.f98427f.f98582g.g().f100718k.onItemRangeChanged(this.f98428g, 1);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderNewStyle2BigCardConvert$setSeeLaterLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
