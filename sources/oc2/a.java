package oc2;

import android.view.View;
import bv4.m;
import bv4.n0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import yc2.p0;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f317833d;

    public a(c cVar) {
        this.f317833d = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveFloatWindowEnabledPanel$openPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVarC = n0.c(p0.class);
        o.f(mVarC, "getService(...)");
        p0.Vc((p0) mVarC, 2, null, null, null, null, 30, null);
        this.f317833d.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/FinderLiveFloatWindowEnabledPanel$openPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
