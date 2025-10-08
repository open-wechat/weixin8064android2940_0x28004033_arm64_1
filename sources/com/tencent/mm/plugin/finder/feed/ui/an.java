package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class an implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ OccupyFinderUI34 f103947d;

    public an(OccupyFinderUI34 occupyFinderUI34) {
        this.f103947d = occupyFinderUI34;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI34$refreshInfoLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = OccupyFinderUI34.f103881q;
        OccupyFinderUI34 occupyFinderUI34 = this.f103947d;
        String stringExtra = occupyFinderUI34.getIntent().getStringExtra("KEY_FINDER_AUTHOR_BIND_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(stringExtra);
        if (mVarG == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderGameBind", "no appinfo appid: ".concat(stringExtra), null);
        }
        String str = mVarG.field_openId;
        qp2.c cVar = qp2.f.f338740d;
        AppCompatActivity context = occupyFinderUI34.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        qp2.f fVarA = qp2.c.a(cVar, context, null, 0L, null, 14, null);
        fVarA.a();
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ah0.v.S(new zo.r(str, 1, 1, new xm(fVarA)).j(), new ap.e0(new vm(stringExtra, str, fVarA, occupyFinderUI34), new wm(stringExtra, str, fVarA, occupyFinderUI34)));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI34$refreshInfoLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
