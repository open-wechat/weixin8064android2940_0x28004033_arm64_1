package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class k70 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f107135p;

    /* renamed from: q, reason: collision with root package name */
    public final String f107136q;

    /* renamed from: r, reason: collision with root package name */
    public final View f107137r;

    /* renamed from: s, reason: collision with root package name */
    public final View f107138s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k70(ViewGroup root, aj0.c statueMonitor) {
        super(root, statueMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statueMonitor, "statueMonitor");
        this.f107135p = statueMonitor;
        this.f107136q = "FinderLiveShadowPlugin";
        View viewFindViewById = root.findViewById(R.id.ien);
        this.f107137r = viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.iep);
        this.f107138s = viewFindViewById2;
        if (!v0()) {
            viewFindViewById.getLayoutParams().height = (int) (com.tencent.mm.ui.nk.b(root.getContext()).y * 0.463d);
            return;
        }
        int i16 = com.tencent.mm.ui.nk.b(root.getContext()).y;
        double d16 = i16;
        viewFindViewById.getLayoutParams().height = (int) (0.463d * d16);
        viewFindViewById2.getLayoutParams().height = (int) (d16 * 0.232d);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShadowPlugin", "screenHeight:" + i16 + ",shadowDown.height:" + viewFindViewById.getLayoutParams().height + ",shadowUp.height:" + viewFindViewById2.getLayoutParams().height, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        this.f106922i = i16;
        ViewGroup viewGroup = this.f3734d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean z16 = ((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14521e;
        int i17 = 8;
        if (z16) {
            i16 = 0;
        } else if (this.f106923m == 8) {
            i16 = 8;
        }
        if (ah0.v.y(((zd2.x0) P0(zd2.x0.class)).f444317q.getInteger(37), 4096)) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f107136q, "flag check Live_Flag_Weakening_Shadows = true, gone", null);
        } else {
            i17 = i16;
        }
        viewGroup.setVisibility(i17);
        if (i17 == 0) {
            viewGroup.setAlpha(1.0f);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 5) {
            if (iOrdinal == 6) {
                if (this.f107135p.getLiveRole() != 1) {
                    K0(4);
                    return;
                }
                return;
            } else {
                if (iOrdinal == 7) {
                    K0(0);
                    if (((zd2.x0) P0(zd2.x0.class)).S3()) {
                        this.f107137r.setBackgroundResource(R.raw.live_anchor_bottom_shadow_new);
                        this.f107138s.setBackgroundResource(R.raw.live_anchor_top_shadow_new);
                        return;
                    }
                    return;
                }
                if (iOrdinal != 27 && iOrdinal != 28) {
                    return;
                }
            }
        }
        K0(4);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void b1(boolean z16) {
        K0(this.f106922i);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1() {
        View view = this.f107137r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveShadowPlugin", "playEnterAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveShadowPlugin", "playEnterAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f107138s;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveShadowPlugin", "playEnterAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveShadowPlugin", "playEnterAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        K0(0);
        this.f3734d.post(new j70(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        ((zd2.x0) S0().a(zd2.x0.class)).f444315o.observe(this, new i70(this));
    }
}
