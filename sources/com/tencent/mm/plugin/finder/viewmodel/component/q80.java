package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class q80 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f127489d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f127490e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q80(Context context, String str) {
        super(0);
        this.f127489d = context;
        this.f127490e = str;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        Context context = this.f127489d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        View decorView = ((Activity) context).getWindow().getDecorView();
        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewFindViewWithTag = ((ViewGroup) decorView).findViewWithTag(Integer.valueOf(R.id.rl8));
        ViewGroup viewGroup = viewFindViewWithTag instanceof ViewGroup ? (ViewGroup) viewFindViewWithTag : null;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
        dz0.w8 w8Var = (dz0.w8) ((y00.v0) bv4.n0.c(y00.v0.class));
        w8Var.getClass();
        String mediaId = this.f127490e;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        d15.v vVarA = d15.v.f207547g.a(mediaId);
        if (vVarA == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderVideoSurfaceViewService", "changeToTimelineSurface findViewPerformer == null, mediaId: " + mediaId + ' ', null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderVideoSurfaceViewService", "changeToTimelineSurface mediaId: " + mediaId + ' ', null);
            View view = vVarA.f207552c;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/FinderVideoFeatureService", "changeToTimelineSurface", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/FinderVideoFeatureService", "changeToTimelineSurface", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            w8Var.fa(vVarA, false);
        }
        return oh5.f0.f319900a;
    }
}
