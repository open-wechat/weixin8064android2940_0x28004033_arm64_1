package m72;

import ah0.v;
import android.content.Context;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import l72.n;
import ld2.u;
import s65.i2;
import s65.k2;
import s65.x5;
import x52.nl;
import zd2.x0;

/* loaded from: classes3.dex */
public final class f extends d72.b implements h72.c {

    /* renamed from: m, reason: collision with root package name */
    public final Map f303016m;

    /* renamed from: n, reason: collision with root package name */
    public final Map f303017n;

    /* renamed from: o, reason: collision with root package name */
    public final Map f303018o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(LiveRoomControllerStore store) {
        super(store);
        o.g(store, "store");
        this.f303016m = new LinkedHashMap();
        this.f303017n = new LinkedHashMap();
        this.f303018o = new LinkedHashMap();
    }

    public static final boolean N3(f fVar, a aVar, int i16) {
        fVar.getClass();
        if (i16 > 100 || i16 < 0) {
            return false;
        }
        FrameLayout frameLayout = aVar.f303000a;
        ViewGroup viewGroupP3 = fVar.P3();
        int width = viewGroupP3 != null ? viewGroupP3.getWidth() : 0;
        ViewGroup viewGroupP32 = fVar.P3();
        int height = viewGroupP32 != null ? viewGroupP32.getHeight() : 0;
        if (width != 0 && height != 0) {
            Rect rect = aVar.f303002c;
            int i17 = rect != null ? rect.left : 0;
            int i18 = rect != null ? rect.top : 0;
            if (rect != null) {
                width = rect.right;
            }
            if (rect != null) {
                height = rect.bottom;
            }
            int i19 = height - i18;
            int i26 = (int) (i16 * i19 * 0.01f);
            frameLayout.setTranslationX(i17);
            frameLayout.setTranslationY(i18);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = width - i17;
                layoutParams.height = i19;
                frameLayout.setLayoutParams(layoutParams);
            }
            MMPAGView mMPAGView = aVar.f303001b;
            float translationY = mMPAGView.getTranslationY();
            float f16 = i19 - i26;
            if (translationY < f16) {
                mMPAGView.setTranslationY(f16);
            } else {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = mMPAGView.animate();
                viewPropertyAnimatorAnimate.setUpdateListener(new b(f16, translationY, mMPAGView));
                viewPropertyAnimatorAnimate.setListener(new c(mMPAGView, f16));
                viewPropertyAnimatorAnimate.start();
            }
            ViewGroup.LayoutParams layoutParams2 = mMPAGView.getLayoutParams();
            if (layoutParams2 != null) {
                int i27 = width - i17;
                layoutParams2.width = i27;
                layoutParams2.height = Math.max(i26, i27);
                mMPAGView.setLayoutParams(layoutParams2);
            }
        }
        return true;
    }

    @Override // h72.c
    public void O1(l92.b micInfoData) {
        o.g(micInfoData, "micInfoData");
        StringBuilder sb6 = new StringBuilder();
        for (Map.Entry entry : micInfoData.f296808a.entrySet()) {
            sb6.append(((String) entry.getKey()) + ':' + entry.getValue() + ' ');
        }
        m2.j("Finder.PkGiftForegroundPagController", "#onMicUserChanged " + ((Object) sb6), null);
        v.V(new d(this, micInfoData));
    }

    public final void O3() {
        m2.j("Finder.PkGiftForegroundPagController", "#cleanAllStreamWidget", null);
        Map map = this.f303016m;
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            Q3((a) ((Map.Entry) it.next()).getValue());
        }
        ((LinkedHashMap) map).clear();
    }

    public final ViewGroup P3() {
        ViewGroup viewGroup = (ViewGroup) G3(R.id.r9z, R.id.r9y);
        if (viewGroup != null) {
            return (ViewGroup) viewGroup.findViewById(R.id.r_8);
        }
        return null;
    }

    public final void Q3(a aVar) {
        m2.j("Finder.PkGiftForegroundPagController", "#removeStreamWidget widget=" + aVar, null);
        aVar.f303001b.n();
        FrameLayout frameLayout = aVar.f303000a;
        ViewParent parent = frameLayout.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(frameLayout);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R3(java.lang.String r8, java.lang.String r9, int r10) {
        /*
            r7 = this;
            java.lang.String r0 = "sdkId"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.String r0 = "giftId"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "#updateForegroundInfo sdkId="
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r1 = " giftId="
            r0.append(r1)
            r0.append(r9)
            java.lang.String r1 = " height="
            r0.append(r1)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Finder.PkGiftForegroundPagController"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            qb2.w6 r0 = qb2.w6.f335063a
            java.util.Map r0 = qb2.w6.f335075m
            java.lang.Object r0 = r0.get(r9)
            wq4.jv2 r0 = (wq4.jv2) r0
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L57
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r4)
            wq4.wf5 r0 = (wq4.wf5) r0
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.getString(r4)
            if (r0 == 0) goto L57
            int r0 = r0.length()
            if (r0 != 0) goto L52
            r0 = r3
            goto L53
        L52:
            r0 = r4
        L53:
            if (r0 != r3) goto L57
            r0 = r3
            goto L58
        L57:
            r0 = r4
        L58:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "#updateForegroundInfo pagIsEmpty="
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r2)
            if (r10 <= 0) goto L96
            if (r0 == 0) goto L6e
            goto L96
        L6e:
            java.util.Map r0 = r7.f303017n
            oh5.o r1 = new oh5.o
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r1.<init>(r9, r2, r5)
            r0.put(r8, r1)
            java.lang.Class<l72.n> r0 = l72.n.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r7.controller(r0)
            l72.n r0 = (l72.n) r0
            if (r0 == 0) goto L8f
            boolean r0 = r0.f296385m
            if (r0 != r3) goto L8f
            goto L90
        L8f:
            r3 = r4
        L90:
            if (r3 != 0) goto L93
            return
        L93:
            r7.S3(r8, r9, r10)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m72.f.R3(java.lang.String, java.lang.String, int):void");
    }

    public final void S3(String str, String str2, int i16) {
        a aVar;
        m2.j("Finder.PkGiftForegroundPagController", "#updateForegroundInfoInner sdkId=" + str + " giftId=" + str2 + " height=" + i16, null);
        ViewGroup viewGroupP3 = P3();
        Context context = viewGroupP3 != null ? viewGroupP3.getContext() : null;
        if (context == null) {
            aVar = null;
        } else {
            boolean zB = o.b(str, ((x0) business(x0.class)).f444316p.f411178n);
            Map map = this.f303018o;
            String str3 = (zB || map.containsKey(str)) ? str : "";
            if (str3.length() == 0) {
                m2.j("Finder.PkGiftForegroundPagController", "#getOrNewInstanceStreamWidgetForSdkId sdkId not found in business:" + str, null);
                aVar = null;
            } else {
                Map map2 = this.f303016m;
                a aVar2 = (a) ((LinkedHashMap) map2).get(str);
                if (aVar2 == null) {
                    FrameLayout frameLayout = new FrameLayout(context);
                    ViewGroup viewGroupP32 = P3();
                    if (viewGroupP32 != null) {
                        viewGroupP32.addView(frameLayout);
                    }
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    if (layoutParams != null && (layoutParams instanceof FrameLayout.LayoutParams)) {
                        layoutParams.width = -1;
                        layoutParams.height = -1;
                        frameLayout.requestLayout();
                    }
                    MMPAGView mMPAGView = new MMPAGView(context);
                    k2 k2Var = k2.f352543a;
                    i2[] i2VarArr = i2.f352507d;
                    mMPAGView.o(nl.f420402a.a(x5.L1));
                    frameLayout.addView(mMPAGView, new FrameLayout.LayoutParams(-1, -1));
                    aVar2 = new a(frameLayout, mMPAGView, null, null, 8, null);
                    map2.put(str, aVar2);
                    m2.j("Finder.PkGiftForegroundPagController", "#getOrNewInstanceStreamWidgetForSdkId now widgetBucket.count=" + map2.size(), null);
                }
                aVar2.f303002c = (Rect) ((LinkedHashMap) map).get(str3);
                aVar = aVar2;
            }
        }
        if (aVar == null) {
            return;
        }
        u.p(this, null, null, new e(this, aVar, i16, str2, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        ((LinkedHashMap) this.f303017n).clear();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        n nVar = (n) controller(n.class);
        boolean z16 = false;
        if (nVar != null && nVar.f296385m) {
            z16 = true;
        }
        if (z16) {
            for (Map.Entry entry : ((LinkedHashMap) this.f303017n).entrySet()) {
                S3((String) entry.getKey(), (String) ((oh5.o) entry.getValue()).f319915d, ((Number) ((oh5.o) entry.getValue()).f319916e).intValue());
            }
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        o.g(pluginLayout, "pluginLayout");
        O3();
    }
}
