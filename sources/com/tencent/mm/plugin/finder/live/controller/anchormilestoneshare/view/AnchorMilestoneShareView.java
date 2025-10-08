package com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import b72.a0;
import b72.j;
import b72.z;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.util.CommonCircleIndicator;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import ph5.n0;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\b\u0010\tJ\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/view/AnchorMilestoneShareView;", "Landroid/widget/RelativeLayout;", "Lb72/z;", "getCurrentPostExtraInfo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class AnchorMilestoneShareView extends RelativeLayout {

    /* renamed from: t */
    public static final /* synthetic */ int f105707t = 0;

    /* renamed from: d */
    public LiveRoomController f105708d;

    /* renamed from: e */
    public FinderContact f105709e;

    /* renamed from: f */
    public String f105710f;

    /* renamed from: g */
    public String f105711g;

    /* renamed from: h */
    public CommonCircleIndicator f105712h;

    /* renamed from: i */
    public ViewPager f105713i;

    /* renamed from: m */
    public View f105714m;

    /* renamed from: n */
    public View f105715n;

    /* renamed from: o */
    public View f105716o;

    /* renamed from: p */
    public a0 f105717p;

    /* renamed from: q */
    public ArrayList f105718q;

    /* renamed from: r */
    public final Map f105719r;

    /* renamed from: s */
    public int f105720s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorMilestoneShareView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f105719r = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView r7, java.lang.String r8, java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView.b(com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView r8, kotlin.coroutines.Continuation r9) {
        /*
            r8.getClass()
            boolean r0 = r9 instanceof b72.t
            if (r0 == 0) goto L16
            r0 = r9
            b72.t r0 = (b72.t) r0
            int r1 = r0.f12913i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f12913i = r1
            goto L1b
        L16:
            b72.t r0 = new b72.t
            r0.<init>(r8, r9)
        L1b:
            java.lang.Object r9 = r0.f12911g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f12913i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L49
            if (r2 == r4) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r8 = r0.f12910f
            kotlin.jvm.internal.c0 r8 = (kotlin.jvm.internal.c0) r8
            java.lang.Object r1 = r0.f12909e
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.f12908d
            com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView r0 = (com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L88
        L39:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L41:
            java.lang.Object r8 = r0.f12908d
            com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView r8 = (com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L57
        L49:
            kotlin.ResultKt.throwOnFailure(r9)
            r0.f12908d = r8
            r0.f12913i = r4
            java.lang.Object r9 = r8.f(r0)
            if (r9 != r1) goto L57
            goto La4
        L57:
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            if (r9 == 0) goto La2
            java.lang.Class<dz0.pa> r2 = dz0.pa.class
            bv4.m r2 = bv4.n0.c(r2)
            dz0.pa r2 = (dz0.pa) r2
            dz0.d2 r2 = (dz0.d2) r2
            java.lang.String r2 = r2.Ka()
            kotlin.jvm.internal.c0 r4 = new kotlin.jvm.internal.c0
            r4.<init>()
            kotlinx.coroutines.o0 r5 = kotlinx.coroutines.p1.f293216c
            b72.u r6 = new b72.u
            r7 = 0
            r6.<init>(r4, r9, r2, r7)
            r0.f12908d = r8
            r0.f12909e = r2
            r0.f12910f = r4
            r0.f12913i = r3
            java.lang.Object r9 = kotlinx.coroutines.l.g(r5, r6, r0)
            if (r9 != r1) goto L85
            goto La4
        L85:
            r0 = r8
            r1 = r2
            r8 = r4
        L88:
            boolean r8 = r8.f292771d
            if (r8 == 0) goto La2
            java.lang.Class<n70.b0> r8 = n70.b0.class
            bv4.m r8 = bv4.n0.c(r8)
            n70.b0 r8 = (n70.b0) r8
            android.content.Context r9 = r0.getContext()
            b72.v r2 = new b72.v
            r2.<init>(r0)
            m70.g r8 = (m70.g) r8
            r8.aa(r9, r1, r2)
        La2:
            oh5.f0 r1 = oh5.f0.f319900a
        La4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView.c(com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object d(com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView r11, java.lang.String r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView.d(com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final z getCurrentPostExtraInfo() {
        ArrayList arrayList = this.f105718q;
        if (arrayList == null) {
            o.o("postViewList");
            throw null;
        }
        z zVar = (z) ((LinkedHashMap) this.f105719r).getOrDefault((View) n0.Y(arrayList, this.f105720s), null);
        if (zVar == null) {
            m2.e("FinderLiveAnchorMilestoneShareView", "null post extra info at " + this.f105720s, null);
        }
        return zVar;
    }

    public final void e(View view) {
        Map map = this.f105719r;
        if (map.containsKey(view)) {
            return;
        }
        map.put(view, new z());
    }

    public final Object f(Continuation continuation) {
        View viewFindViewById;
        ArrayList arrayList = this.f105718q;
        if (arrayList == null) {
            o.o("postViewList");
            throw null;
        }
        View view = (View) n0.Y(arrayList, this.f105720s);
        if (view == null || (viewFindViewById = view.findViewById(R.id.ci6)) == null) {
            return null;
        }
        return l.g(p1.f293216c, new j(this, viewFindViewById, view, null), continuation);
    }
}
