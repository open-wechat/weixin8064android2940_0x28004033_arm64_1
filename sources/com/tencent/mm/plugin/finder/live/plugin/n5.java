package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveRealNameVerifyJumpUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class n5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o5 f107515d;

    /* renamed from: e */
    public final /* synthetic */ String f107516e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(o5 o5Var, String str) {
        super(1);
        this.f107515d = o5Var;
        this.f107516e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        o5 o5Var = this.f107515d;
        if (zBooleanValue) {
            o5Var.f107685t.alive();
            Intent intent = new Intent();
            ViewGroup viewGroup = o5Var.f3734d;
            intent.setClass(viewGroup.getContext(), FinderLiveRealNameVerifyJumpUI.class);
            intent.putExtra("enterRealnameVerifyUI", true);
            Context context = viewGroup.getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorExceptionPlugin$showFaceVerify$1", "invoke", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorExceptionPlugin$showFaceVerify$1", "invoke", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).qc(yc2.w2.f434662f, this.f107516e);
        } else {
            aj0.c.e(o5Var.f107681p, aj0.b.f3766i, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
