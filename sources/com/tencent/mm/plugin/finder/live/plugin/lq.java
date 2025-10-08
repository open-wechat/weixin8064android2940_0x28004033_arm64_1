package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.accessibility.base.MapExpandKt;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class lq implements yo2.r {

    /* renamed from: a */
    public final /* synthetic */ nr f107365a;

    public lq(nr nrVar) {
        this.f107365a = nrVar;
    }

    public void a(boolean z16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "[onVoiceStart] start=" + z16, null);
        nr nrVar = this.f107365a;
        if (z16) {
            nrVar.f107622t1 = true;
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((yc2.p0) mVarC).Jd(2, 12, null);
        }
        float f16 = z16 ? 0.3f : 1.0f;
        View view = nrVar.f107629x;
        kotlin.jvm.internal.o.f(view, "access$getInputParent$p(...)");
        MapExpandKt.visitChild(view, new kq(nrVar, f16));
        vf vfVar = nrVar.Q;
        ViewGroup viewGroup = vfVar != null ? vfVar.f3734d : null;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setAlpha(f16);
    }
}
