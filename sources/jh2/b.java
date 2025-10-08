package jh2;

import android.view.View;
import com.tencent.mm.ui.widget.MMProcessBar;
import hh2.z;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import tg2.h;
import wq4.i52;

/* loaded from: classes9.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f280035d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f280036e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i52 f280037f;

    public b(c cVar, int i16, i52 i52Var) {
        this.f280035d = cVar;
        this.f280036e = i16;
        this.f280037f = i52Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/vertical/subtab/SubTabAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c cVar = this.f280035d;
        cVar.f280038d.k();
        int i16 = cVar.f280039e;
        cVar.f280039e = this.f280036e;
        cVar.notifyItemChanged(i16);
        cVar.notifyItemChanged(cVar.f280039e);
        z zVar = cVar.f280038d;
        zVar.getClass();
        i52 data = this.f280037f;
        o.g(data, "data");
        zVar.j("fetchSubTabFeeds", true);
        zVar.f261706p.clear();
        h hVar = zVar.f261707q;
        if (hVar != null) {
            hVar.notifyDataSetChanged();
        }
        if (zVar.f(data.getInteger(0))) {
            zVar.h();
        } else {
            MMProcessBar mMProcessBar = zVar.f261711u;
            if (mMProcessBar == null) {
                o.o("loadingView");
                throw null;
            }
            mMProcessBar.setVisibility(0);
            zVar.b(0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/vertical/subtab/SubTabAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
