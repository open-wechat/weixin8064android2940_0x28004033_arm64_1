package oc2;

import android.view.View;
import bv4.m;
import bv4.n0;
import cc2.i9;
import cc2.p8;
import com.tencent.mm.plugin.finder.live.view.kc;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import y62.xu;
import yc2.p0;

/* loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f317834d;

    public b(c cVar) {
        this.f317834d = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        xu xuVar;
        p8 p8Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveFloatWindowEnabledPanel$openPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c cVar = this.f317834d;
        cVar.a();
        m mVarC = n0.c(p0.class);
        o.f(mVarC, "getService(...)");
        p0.Vc((p0) mVarC, 3, null, null, null, null, 30, null);
        kc kcVar = cVar.f317835h;
        if (kcVar != null && (xuVar = (xu) kcVar.getController(xu.class)) != null && (p8Var = xuVar.f432198q) != null) {
            i9.a(p8Var, false, 2, 1, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveFloatWindowEnabledPanel$openPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
