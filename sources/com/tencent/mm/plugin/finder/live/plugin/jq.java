package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class jq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f107104d;

    public jq(nr nrVar) {
        this.f107104d = nrVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$initVoicePanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nr nrVar = this.f107104d;
        nrVar.R1();
        nrVar.O1(0);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((yc2.p0) mVarC).Jd(2, 15, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$initVoicePanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
