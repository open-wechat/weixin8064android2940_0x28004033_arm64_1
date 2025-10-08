package com.tencent.mm.plugin.finder.convert;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class k9 implements com.tencent.mm.plugin.finder.view.rq {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ od f98178a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98179b;

    public k9(od odVar, c75.s0 s0Var) {
        this.f98178a = odVar;
        this.f98179b = s0Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.rq
    public boolean a(View view, MotionEvent motionEvent) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (motionEvent == null) {
            return false;
        }
        od odVar = this.f98178a;
        c75.s0 s0Var = this.f98179b;
        odVar.l0(s0Var, view, ((BaseFinderFeed) s0Var.f20435i).getFeedObject().getFeedObject(), motionEvent, null);
        return true;
    }
}
