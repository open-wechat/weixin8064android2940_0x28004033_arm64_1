package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.thumbplayer.render.MMSurfaceViewRender;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.LinkedList;
import wq4.cf2;
import wq4.q04;

/* loaded from: classes2.dex */
public final class di extends UIComponent {
    public static boolean H;
    public Boolean A;
    public long B;
    public int C;
    public int D;
    public final oh5.g E;
    public final by0.c F;
    public final h42.d G;

    /* renamed from: d */
    public boolean f126107d;

    /* renamed from: e */
    public final oh5.g f126108e;

    /* renamed from: f */
    public ViewGroup f126109f;

    /* renamed from: g */
    public int f126110g;

    /* renamed from: h */
    public ViewGroup.LayoutParams f126111h;

    /* renamed from: i */
    public View f126112i;

    /* renamed from: m */
    public int f126113m;

    /* renamed from: n */
    public c75.s0 f126114n;

    /* renamed from: o */
    public c75.s0 f126115o;

    /* renamed from: p */
    public int f126116p;

    /* renamed from: q */
    public int f126117q;

    /* renamed from: r */
    public int f126118r;

    /* renamed from: s */
    public boolean f126119s;

    /* renamed from: t */
    public boolean f126120t;

    /* renamed from: u */
    public boolean f126121u;

    /* renamed from: v */
    public boolean f126122v;

    /* renamed from: w */
    public int f126123w;

    /* renamed from: x */
    public boolean f126124x;

    /* renamed from: y */
    public boolean f126125y;

    /* renamed from: z */
    public boolean f126126z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126108e = oh5.h.a(new vh(this, activity));
        this.f126110g = -1;
        this.f126113m = -1;
        this.f126116p = 1;
        this.f126117q = -1;
        this.f126124x = true;
        this.E = oh5.h.a(wh.f128201d);
        this.F = new by0.c(activity, new uh(this, activity));
        this.G = new th(this, activity);
    }

    public final void B3(boolean z16) {
        View decorView = getActivity().getWindow().getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            if (z16) {
                viewGroup.removeView(F3());
            } else {
                viewGroup.removeView(F3());
                viewGroup.addView(F3(), new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    public final boolean C3(String source) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        c75.s0 s0Var;
        FinderVideoLayout finderVideoLayout;
        FinderItem feedObject;
        FinderItem feedObject2;
        LinkedList<q04> mediaList;
        q04 q04Var;
        FinderItem feedObject3;
        LinkedList<q04> mediaList2;
        q04 q04Var2;
        FinderItem feedObject4;
        LinkedList<q04> mediaList3;
        q04 q04Var3;
        kotlin.jvm.internal.o.g(source, "source");
        System.nanoTime();
        boolean z16 = false;
        boolean z17 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z17) {
            return false;
        }
        if (getActivity() instanceof FinderHomeUI) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            View view = ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).getActiveFragment().getView();
            refreshLoadMoreLayout = view != null ? (RefreshLoadMoreLayout) view.findViewById(R.id.m6e) : null;
        } else {
            refreshLoadMoreLayout = (RefreshLoadMoreLayout) findViewById(R.id.m6e);
        }
        RecyclerView recyclerView = refreshLoadMoreLayout != null ? refreshLoadMoreLayout.getRecyclerView() : null;
        if (recyclerView == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderVideoOrientationUIC", "checkCanLandscape, recyclerView is null", null);
            this.f126114n = null;
            getContext().setRequestedOrientation(1);
            return false;
        }
        if (this.f126124x) {
            Rect rect = new Rect();
            int childCount = recyclerView.getChildCount();
            int iHeight = 0;
            s0Var = null;
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = recyclerView.getChildAt(i16);
                if (childAt.getGlobalVisibleRect(rect) && iHeight < rect.height()) {
                    androidx.recyclerview.widget.h3 h3VarL0 = recyclerView.l0(childAt);
                    s0Var = h3VarL0 instanceof c75.s0 ? (c75.s0) h3VarL0 : null;
                    iHeight = rect.height();
                }
            }
        } else {
            s0Var = j42.a1.g(recyclerView, 0, 0, null, 7, null).f97006g;
        }
        if (s0Var != null && (finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k)) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderVideoOrientationUIC", "checkCanLandscape: source=" + source + ", videoView = " + finderVideoLayout.getVideoView() + ", isFullScreenTimeline=" + this.f126124x, null);
            Object videoView = finderVideoLayout.getVideoView();
            View view2 = videoView instanceof View ? (View) videoView : null;
            if (view2 != null) {
                Object obj = s0Var.f20435i;
                sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
                cf2 cf2Var = (r1Var == null || (feedObject4 = r1Var.getFeedObject()) == null || (mediaList3 = feedObject4.getMediaList()) == null || (q04Var3 = (q04) ph5.n0.X(mediaList3)) == null) ? null : (cf2) q04Var3.getCustom(45);
                Object obj2 = s0Var.f20435i;
                sf2.r1 r1Var2 = obj2 instanceof sf2.r1 ? (sf2.r1) obj2 : null;
                int width = (r1Var2 == null || (feedObject3 = r1Var2.getFeedObject()) == null || (mediaList2 = feedObject3.getMediaList()) == null || (q04Var2 = (q04) ph5.n0.X(mediaList2)) == null) ? 0 : (int) q04Var2.getFloat(4);
                if (width == 0) {
                    width = view2.getWidth();
                }
                Object obj3 = s0Var.f20435i;
                sf2.r1 r1Var3 = obj3 instanceof sf2.r1 ? (sf2.r1) obj3 : null;
                int height = (r1Var3 == null || (feedObject2 = r1Var3.getFeedObject()) == null || (mediaList = feedObject2.getMediaList()) == null || (q04Var = (q04) ph5.n0.X(mediaList)) == null) ? 0 : (int) q04Var.getFloat(5);
                if (height == 0) {
                    height = view2.getHeight();
                }
                Object obj4 = s0Var.f20435i;
                sf2.r1 r1Var4 = obj4 instanceof sf2.r1 ? (sf2.r1) obj4 : null;
                boolean z18 = (r1Var4 == null || (feedObject = r1Var4.getFeedObject()) == null || !j42.a0.h(feedObject)) ? false : true;
                StringBuilder sb6 = new StringBuilder("checkCanLandscape: pos=");
                sb6.append(s0Var.getAdapterPosition());
                sb6.append(", itemViewType=");
                sb6.append(s0Var.getItemViewType());
                sb6.append(", video:[");
                sb6.append(view2.getWidth());
                sb6.append(", ");
                sb6.append(view2.getHeight());
                sb6.append("], fix[");
                sb6.append(width);
                sb6.append(", ");
                sb6.append(height);
                sb6.append("] scaleInfo:[");
                sb6.append(cf2Var != null ? Boolean.valueOf(cf2Var.getBoolean(1)) : null);
                sb6.append(", ");
                sb6.append(cf2Var != null ? Boolean.valueOf(cf2Var.getBoolean(2)) : null);
                sb6.append(", ");
                sb6.append(cf2Var != null ? Float.valueOf(cf2Var.getFloat(3)) : null);
                sb6.append(',');
                sb6.append(cf2Var != null ? Float.valueOf(cf2Var.getFloat(4)) : null);
                sb6.append("]isSupportHorizontal=");
                sb6.append(z18);
                sb6.append(", isSurfaceView=");
                boolean z19 = view2 instanceof FinderThumbPlayerProxy;
                FinderThumbPlayerProxy finderThumbPlayerProxy = z19 ? (FinderThumbPlayerProxy) view2 : null;
                sb6.append((finderThumbPlayerProxy != null ? finderThumbPlayerProxy.getRenderView() : null) instanceof MMSurfaceViewRender);
                com.tencent.mm.sdk.platformtools.m2.j("FinderVideoOrientationUIC", sb6.toString(), null);
                z16 = s0Var.getItemViewType() == 4 && z18 && z19;
            }
        }
        this.f126114n = z16 ? s0Var : null;
        this.f126117q = s0Var != null ? s0Var.getAdapterPosition() : -1;
        return z16;
    }

    public final void D3() {
        System.nanoTime();
        boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z16) {
            return;
        }
        if (this.f126114n != null || C3("enterLandscape")) {
            this.f126126z = true;
            getContext().setRequestedOrientation(11);
        }
    }

    public final void E3(int i16) {
        System.nanoTime();
        boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z16) {
            return;
        }
        getContext().setRequestedOrientation(1);
        this.f126123w = i16;
    }

    public final sh F3() {
        return (sh) ((oh5.n) this.f126108e).getValue();
    }

    public final boolean G3() {
        if (!((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.U().p()).booleanValue()) {
            return e32.b0.f218143a.a(F3()) != null;
        }
        sh shVarF3 = !this.f126107d ? null : F3();
        if (shVarF3 == null) {
            return false;
        }
        return e32.b0.f218143a.a(shVarF3) != null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        if (((FinderSpeedControlUIC) d05.z.f207384a.a(activity).a(FinderSpeedControlUIC.class)).onBackPressed()) {
            return true;
        }
        if (this.f126115o == null || getContext().getResources().getConfiguration().orientation != 2) {
            return false;
        }
        E3(0);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:490:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:821:0x0b32  */
    /* JADX WARN: Removed duplicated region for block: B:823:0x0b35  */
    /* JADX WARN: Removed duplicated region for block: B:824:0x0b43  */
    /* JADX WARN: Removed duplicated region for block: B:852:0x0caf  */
    /* JADX WARN: Removed duplicated region for block: B:887:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onConfigurationChanged(android.content.res.Configuration r43) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.di.onConfigurationChanged(android.content.res.Configuration):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws PackageManager.NameNotFoundException {
        this.F.enable();
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        for (h42.c cVar : ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).E3()) {
            if (cVar != null) {
                cVar.a(this.G);
            }
        }
        getContext().setRequestedOrientation(1);
        ActivityInfo activityInfo = getActivity().getPackageManager().getActivityInfo(getActivity().getComponentName(), 128);
        kotlin.jvm.internal.o.f(activityInfo, "getActivityInfo(...)");
        this.f126120t = (activityInfo.configChanges & 128) > 0;
        AppCompatActivity activity = getActivity();
        MMFinderUI mMFinderUI = activity instanceof MMFinderUI ? (MMFinderUI) activity : null;
        if (mMFinderUI != null) {
            mMFinderUI.S6(this.f126120t);
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f16 = displayMetrics.widthPixels;
        float f17 = displayMetrics.density;
        this.C = (int) (f16 / f17);
        this.D = (int) (displayMetrics.heightPixels / f17);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.F.disable();
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        for (h42.c cVar : ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).E3()) {
            if (cVar != null) {
                cVar.d(this.G);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        this.f126121u = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        this.f126121u = true;
        if (com.tencent.mm.ui.oj.s0() && this.A == null) {
            this.A = Boolean.valueOf((com.tencent.mm.ui.oj.s0() && (com.tencent.mm.ui.oj.P(getActivity()) || com.tencent.mm.ui.oj.O(getActivity().getContentResolver()) || (com.tencent.mm.ui.oj.N(getActivity().getTaskId()) && !getActivity().isInMultiWindowMode()))) && !com.tencent.mm.ui.oj.z(getContext().getTaskId()));
        }
    }
}
