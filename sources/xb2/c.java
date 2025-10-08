package xb2;

import android.view.View;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.qa;
import f12.a1;
import java.util.ArrayList;
import y62.kt;
import zd2.v0;

/* loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f422174d;

    public c(d dVar) {
        this.f422174d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/model/guide/panel/LiveNoticeGuidePanel$openPanel$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("LiveNoticeGuidePanel", "onclick: reserve and leave", null);
        d dVar = this.f422174d;
        String str = ((v0) ((kt) dVar.f422175h).b().a(v0.class)).f444185n;
        qa qaVar = (qa) n0.c(qa.class);
        String string = dVar.f422176i.getString(4);
        if (string == null) {
            string = "";
        }
        ma5.g gVarJ = ((a1) qaVar).sa(str, string, 1, null, 103).j();
        Object objB3 = ((kt) dVar.f422175h).f431135a.B3();
        c65.b bVar = objB3 instanceof c65.b ? (c65.b) objB3 : null;
        if (bVar != null) {
            gVarJ.m(bVar);
        }
        gVarJ.s(new b(dVar, str));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/model/guide/panel/LiveNoticeGuidePanel$openPanel$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
