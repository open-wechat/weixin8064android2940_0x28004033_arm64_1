package com.tencent.mm.plugin.finder.live.multistream;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.live.core.view.LiveVideoView;
import com.tencent.mm.plugin.finder.live.plugin.fy;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ui.TXCloudVideoView;
import d15.v;
import ec2.d;
import ec2.e;
import ec2.i;
import f82.j0;
import gc2.a;
import hc2.b;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ld2.f;
import oh5.g;
import oh5.h;
import qb2.nc;
import xh0.t;
import xh0.w;
import y00.n0;
import zd2.v0;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bB#\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u00a2\u0006\u0004\b\u001a\u0010\u001eJ\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R#\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR#\u0010\u0011\u001a\n \u0007*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00048B@\u0002X\u0082\u000e\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/multistream/FinderLiveMultiStreamViewLayout;", "Landroid/widget/RelativeLayout;", "Lxh0/w;", "getPlayer", "Lcom/tencent/mm/live/core/view/LiveVideoView;", "getPlayerView", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "e", "Loh5/g;", "getBgView", "()Landroid/widget/ImageView;", "bgView", "Landroid/widget/ProgressBar;", "f", "getLoadingView", "()Landroid/widget/ProgressBar;", "loadingView", "liveTxLivePlayerPreview", "Lcom/tencent/mm/live/core/view/LiveVideoView;", "getLiveTxLivePlayerPreview", "()Lcom/tencent/mm/live/core/view/LiveVideoView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveMultiStreamViewLayout extends RelativeLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f105862m = 0;

    /* renamed from: d, reason: collision with root package name */
    public final String f105863d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g bgView;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g loadingView;

    /* renamed from: g, reason: collision with root package name */
    public b f105866g;

    /* renamed from: h, reason: collision with root package name */
    public a f105867h;

    /* renamed from: i, reason: collision with root package name */
    public w f105868i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveMultiStreamViewLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f105863d = "MultiStreamViewLayout_" + hashCode();
        this.bgView = h.a(new e(this));
        this.loadingView = h.a(new i(this));
    }

    private final ImageView getBgView() {
        return (ImageView) this.bgView.getValue();
    }

    private final LiveVideoView getLiveTxLivePlayerPreview() {
        return (LiveVideoView) findViewById(R.id.ig8);
    }

    private final ProgressBar getLoadingView() {
        return (ProgressBar) this.loadingView.getValue();
    }

    public final void a(k0 k0Var, w wVar, TXCloudVideoView tXCloudVideoView, b data) {
        o.g(data, "data");
        StringBuilder sb6 = new StringBuilder("bindCurrentPlayer ");
        sb6.append(wVar);
        sb6.append(" currentBindData: ");
        sb6.append(this.f105866g);
        sb6.append(" curView: ");
        sb6.append(tXCloudVideoView);
        sb6.append(" parent: ");
        sb6.append(tXCloudVideoView != null ? tXCloudVideoView.getParent() : null);
        String string = sb6.toString();
        String str = this.f105863d;
        m2.j(str, string, null);
        d(false);
        if (wVar == null || tXCloudVideoView == null) {
            c(data);
            return;
        }
        m2.j(str, "onPreDraw finish", null);
        this.f105866g = data;
        this.f105868i = wVar;
        if (((j0) ((n0) bv4.n0.c(n0.class))).q9()) {
            LiveVideoView liveTxLivePlayerPreview = getLiveTxLivePlayerPreview();
            if (liveTxLivePlayerPreview == null) {
                return;
            }
            j0 j0Var = (j0) bv4.n0.c(j0.class);
            Context context = k0Var != null ? k0Var.getContext() : null;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            long j16 = data.f260520c.f423643d;
            ec2.g gVar = new ec2.g(this, liveTxLivePlayerPreview, tXCloudVideoView);
            j0Var.getClass();
            v vVarA = v.f207547g.a(String.valueOf(j16));
            if (k0Var != null) {
                t tVar = (t) wVar;
                if (!o.b(tVar.l(), liveTxLivePlayerPreview)) {
                    liveTxLivePlayerPreview.a(true);
                    tVar.I(liveTxLivePlayerPreview, new f82.o(gVar, k0Var, activity, vVarA));
                }
            }
        } else {
            ViewParent parent = tXCloudVideoView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(tXCloudVideoView);
            }
            if (viewGroup instanceof FinderLiveMultiStreamViewLayout) {
                Context context2 = getContext();
                o.f(context2, "getContext(...)");
                LiveVideoView liveVideoView = new LiveVideoView(context2);
                liveVideoView.setId(R.id.ig8);
                ((FinderLiveMultiStreamViewLayout) viewGroup).addView(liveVideoView, new RelativeLayout.LayoutParams(-1, -1));
            }
            removeView(getLiveTxLivePlayerPreview());
            tXCloudVideoView.setId(R.id.ig8);
            addView(tXCloudVideoView);
        }
        b bVar = this.f105866g;
        if (bVar != null) {
            HashMap map = d.f220409a;
            m2.j("MultiStreamPlayerManager", "savePlayer key: " + bVar.a() + " player: " + wVar, null);
            d.f220409a.put(bVar.a(), wVar);
        }
        nc ncVar = nc.f334681a;
        v0 v0Var = (v0) ncVar.i(v0.class);
        boolean zY = ah0.v.y(v0Var != null ? v0Var.W1 : 0, 524288);
        w wVar2 = this.f105868i;
        if (wVar2 != null) {
            a aVar = this.f105867h;
            ((t) wVar2).D((aVar != null && ((zd2.w) ((fy) aVar).P0(zd2.w.class)).B3()) || ncVar.z() || zY);
        }
    }

    public final void b(b data) {
        String strU1;
        o.g(data, "data");
        m2.j(this.f105863d, "bindViewData: " + data, null);
        this.f105866g = data;
        f(false);
        f fVar = f.f297606a;
        a aVar = this.f105867h;
        if (aVar == null || (strU1 = ((fy) aVar).u1()) == null) {
            strU1 = "";
        }
        ImageView bgView = getBgView();
        o.f(bgView, "<get-bgView>(...)");
        fVar.b(data.f260518a, strU1, bgView, ec2.h.f220416d);
    }

    public final void c(b data) {
        o.g(data, "data");
        this.f105866g = data;
        for (Map.Entry entry : d.f220409a.entrySet()) {
            if (!o.b(entry.getKey(), data.a())) {
                w.s((w) entry.getValue(), false, false, false, 6, null);
            }
        }
        w wVar = this.f105868i;
        boolean z16 = false;
        boolean z17 = wVar != null && ((t) wVar).u();
        String str = this.f105863d;
        if (z17) {
            m2.j(str, "onItemStartPlay: data: " + data.a() + " is playing", null);
            w wVar2 = this.f105868i;
            if (wVar2 != null) {
                a aVar = this.f105867h;
                if (aVar != null && ((zd2.w) ((fy) aVar).P0(zd2.w.class)).B3()) {
                    z16 = true;
                }
                ((t) wVar2).D(z16);
                return;
            }
            return;
        }
        d(true);
        m2.j(str, "onItemStartPlay: data: " + data.a() + " start play", null);
        e();
        w wVar3 = this.f105868i;
        if (wVar3 != null) {
            a aVar2 = this.f105867h;
            if (aVar2 != null && ((zd2.w) ((fy) aVar2).P0(zd2.w.class)).B3()) {
                z16 = true;
            }
            ((t) wVar3).D(z16);
        }
    }

    public final void d(boolean z16) {
        m2.j(this.f105863d, "showCoverView isShow: " + z16, null);
        ImageView bgView = getBgView();
        num.intValue();
        num = z16 ? 0 : null;
        bgView.setVisibility(num != null ? num.intValue() : 8);
        ProgressBar loadingView = getLoadingView();
        Integer num = 0;
        num.intValue();
        Integer num2 = z16 ? num : null;
        loadingView.setVisibility(num2 != null ? num2.intValue() : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x023a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() {
        /*
            Method dump skipped, instructions count: 632
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamViewLayout.e():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(boolean r10) {
        /*
            r9 = this;
            hc2.b r0 = r9.f105866g
            if (r0 == 0) goto Lbb
            android.view.ViewGroup$LayoutParams r1 = r9.getLayoutParams()
            boolean r2 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            r3 = 0
            if (r2 == 0) goto L10
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            goto L11
        L10:
            r1 = r3
        L11:
            if (r1 == 0) goto Lb8
            wq4.sz3 r0 = r0.f260519b
            wq4.rz3 r2 = r0.f410318d
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L23
            int r6 = r2.V
            int r7 = r2.W
            if (r6 < r7) goto L23
            r6 = r4
            goto L24
        L23:
            r6 = r5
        L24:
            if (r6 == 0) goto Lb1
            if (r2 == 0) goto L32
            int r6 = r2.V
            if (r6 == 0) goto L32
            int r2 = r2.W
            if (r2 == 0) goto L32
            r2 = r4
            goto L33
        L32:
            r2 = r5
        L33:
            if (r2 == 0) goto Lb1
            android.content.Context r2 = r9.getContext()
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            int r2 = r2.orientation
            r6 = 2
            if (r2 == r6) goto Lb1
            wq4.rz3 r0 = r0.f410318d
            int r2 = r0.V
            int r0 = r0.W
            gc2.a r6 = r9.f105867h
            if (r6 == 0) goto L68
            com.tencent.mm.plugin.finder.live.plugin.fy r6 = (com.tencent.mm.plugin.finder.live.plugin.fy) r6
            md2.k4 r7 = md2.k4.f304092a
            int r7 = r7.E0(r2, r0)
            java.lang.Class<y62.at> r8 = y62.at.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r6 = r6.T0(r8)
            y62.at r6 = (y62.at) r6
            if (r6 == 0) goto L65
            int r6 = r6.f430256q
            goto L66
        L65:
            r6 = r5
        L66:
            int r7 = r7 + r6
            goto L69
        L68:
            r7 = r5
        L69:
            r1.topMargin = r7
            boolean r6 = com.tencent.mm.ui.oj.Q()
            if (r6 == 0) goto L9e
            if (r10 != 0) goto L9e
            gc2.a r10 = r9.f105867h
            if (r10 == 0) goto L95
            com.tencent.mm.plugin.finder.live.plugin.fy r10 = (com.tencent.mm.plugin.finder.live.plugin.fy) r10
            android.view.ViewGroup r10 = r10.f3734d
            int r10 = r10.getWidth()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            int r6 = r10.intValue()
            if (r6 <= 0) goto L8a
            goto L8b
        L8a:
            r4 = r5
        L8b:
            if (r4 == 0) goto L8e
            r3 = r10
        L8e:
            if (r3 == 0) goto L95
            int r10 = r3.intValue()
            goto La6
        L95:
            android.content.Context r10 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.graphics.Point r10 = com.tencent.mm.ui.nk.b(r10)
            int r10 = r10.x
            goto La6
        L9e:
            android.content.Context r10 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.graphics.Point r10 = com.tencent.mm.ui.nk.b(r10)
            int r10 = r10.x
        La6:
            r1.width = r10
            float r10 = (float) r10
            float r2 = (float) r2
            float r0 = (float) r0
            float r2 = r2 / r0
            float r10 = r10 / r2
            int r10 = (int) r10
            r1.height = r10
            goto Lb8
        Lb1:
            r1.topMargin = r5
            r10 = -1
            r1.width = r10
            r1.height = r10
        Lb8:
            r9.requestLayout()
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamViewLayout.f(boolean):void");
    }

    /* renamed from: getPlayer, reason: from getter */
    public final w getF105868i() {
        return this.f105868i;
    }

    public final LiveVideoView getPlayerView() {
        return getLiveTxLivePlayerPreview();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveMultiStreamViewLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f105863d = "MultiStreamViewLayout_" + hashCode();
        this.bgView = h.a(new e(this));
        this.loadingView = h.a(new i(this));
    }
}
