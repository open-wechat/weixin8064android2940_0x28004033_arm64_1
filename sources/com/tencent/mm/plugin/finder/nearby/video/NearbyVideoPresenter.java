package com.tencent.mm.plugin.finder.nearby.video;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.t2;
import b32.i1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.storage.e0;
import com.tencent.mm.plugin.finder.assist.n3;
import com.tencent.mm.plugin.finder.extension.reddot.p9;
import com.tencent.mm.plugin.finder.extension.reddot.q9;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.feed.model.internal.m0;
import com.tencent.mm.plugin.finder.feed.model.internal.q0;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import dz0.w6;
import fg2.i0;
import fk2.f3;
import fk2.p1;
import j42.a1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import nt0.kc;
import oh5.f0;
import org.json.JSONException;
import pp2.f5;
import rg0.j1;
import s65.q1;
import s65.q3;
import sf2.j5;
import to2.l2;
import to2.q2;
import wq4.al2;
import yt4.e1;
import yt4.g0;
import yt4.h0;
import yt4.l0;

@Metadata(d1 = {"\u0000\u00ac\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 i2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001iB\u000f\u0012\u0006\u00109\u001a\u000208\u00a2\u0006\u0004\bg\u0010hJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u001a\u0010\t\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0012\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\u0016\u0010\u0016\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\u0016\u0010\u001a\u001a\u00020\u00032\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016J\u0018\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010 \u001a\u00020\fH\u0016J\b\u0010!\u001a\u00020\u0003H\u0016J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u001dH\u0016J\b\u0010$\u001a\u00020\u0003H\u0016J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016J\b\u0010(\u001a\u00020\u0003H\u0016J\b\u0010)\u001a\u00020\u001dH\u0016J\b\u0010*\u001a\u00020\u0003H\u0016J\u000e\u0010-\u001a\u00020\u00032\u0006\u0010,\u001a\u00020+J\u0006\u0010.\u001a\u00020\u0003J\u0006\u0010/\u001a\u00020\u0003J\u0006\u00100\u001a\u00020\u0003J/\u00106\u001a\u00020\u00032\u0006\u00101\u001a\u00020\f2\u000e\u00103\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e022\u0006\u00105\u001a\u000204H\u0016\u00a2\u0006\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b;\u0010<R(\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010F\u001a\u00020\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\bF\u0010<R\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020\f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bO\u0010<R\u0016\u0010P\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bP\u0010<R\u0017\u0010R\u001a\u00020Q8\u0006\u00a2\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bW\u0010XR\"\u0010Y\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bY\u0010<\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0016\u0010]\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b]\u0010<R\u0016\u0010_\u001a\u00020^8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bd\u0010<R\u0016\u0010e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\be\u0010<R\u0016\u0010f\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bf\u0010<\u00a8\u0006j"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter;", "Lcom/tencent/mm/plugin/finder/nearby/video/a;", "Lsf2/j5;", "Loh5/f0;", "requestRefresh", "requestRefreshNoPermission", "Ls65/q3;", "", "r", "checkEmptyHeader", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "findFirstPosition", "", "invokeSource", "checkAutoPlay", "checkPermission", "checkTryRequestFirstPageAgain", "requestLocationPermission", "onRefresh", TPReportKeys.PlayerStep.PLAYER_REASON, "onRefreshEnd", "onLoadMore", "Lcom/tencent/mm/plugin/finder/nearby/video/b;", "callback", "onAttach", "", "delayStart", "", "isSilence", "autoFlingToRefresh", "getCommentScene", "onFinishing", "isDouble", "onActionbarClick", "onDetach", "", "Lc75/w;", "getHeaderInfo", "onUserVisibleFocused", "checkAndShowBusinessPermissionDialog", "onUserVisibleUnFocused", "Landroid/content/Intent;", "data", "refreshRV", "onResume", "onPause", "onStop", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Lcom/tencent/mm/ui/MMActivity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "Lcom/tencent/mm/ui/MMActivity;", "firstAttach", "Z", "viewCallback", "Lcom/tencent/mm/plugin/finder/nearby/video/b;", "getViewCallback", "()Lcom/tencent/mm/plugin/finder/nearby/video/b;", "setViewCallback", "(Lcom/tencent/mm/plugin/finder/nearby/video/b;)V", "Lto2/q2;", "tlCache", "Lto2/q2;", "canTimelineRefresh", "Lph2/b;", "nextPagePreload", "Lph2/b;", "Lfg2/i0;", "liveAutoPlayManager", "Lfg2/i0;", "totalDy", "I", "isOnUserVisibleFocused", "isOnResume", "Lcom/tencent/mm/plugin/finder/nearby/video/NearbyVideoFeedLoader;", "feedLoader", "Lcom/tencent/mm/plugin/finder/nearby/video/NearbyVideoFeedLoader;", "getFeedLoader", "()Lcom/tencent/mm/plugin/finder/nearby/video/NearbyVideoFeedLoader;", "Ls65/q1;", "tagViewActionCallback", "Ls65/q1;", "isRequestingLbs", "()Z", "setRequestingLbs", "(Z)V", "isEmptyLocation", "Lsf2/q;", "emptyData", "Lsf2/q;", "Lsf2/r;", "msgNotifyData", "Lsf2/r;", "isFirstOnUserVisibleFocused", "isFirstOnResume", "lastOnPauseHasPermission", "<init>", "(Lcom/tencent/mm/ui/MMActivity;)V", "Companion", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class NearbyVideoPresenter implements a {
    public static final String TAG = "Finder.NearbyVideoPresenter";
    private byte _hellAccFlag_;
    private final MMActivity activity;
    private final boolean canTimelineRefresh;
    private sf2.q emptyData;
    private final NearbyVideoFeedLoader feedLoader;
    private boolean firstAttach;
    private boolean isEmptyLocation;
    private boolean isFirstOnResume;
    private boolean isFirstOnUserVisibleFocused;
    private boolean isOnResume;
    private boolean isOnUserVisibleFocused;
    private boolean isRequestingLbs;
    private boolean lastOnPauseHasPermission;
    private i0 liveAutoPlayManager;
    private final sf2.r msgNotifyData;
    private ph2.b nextPagePreload;
    private q1 tagViewActionCallback;
    private final q2 tlCache;
    private int totalDy;
    public b viewCallback;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$autoFlingToRefresh$1 */
    public static final class AnonymousClass1 implements Runnable {
        final /* synthetic */ boolean $isSilence;

        public AnonymousClass1(boolean z16) {
            z = z16;
        }

        @Override // java.lang.Runnable
        public final void run() {
            refreshLoadMoreLayout.L(z);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Loh5/f0;", "onOp", "(Ljava/lang/Boolean;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$checkAndShowBusinessPermissionDialog$1 */
    public static final class C01331 implements l0 {
        public C01331() {
        }

        @Override // yt4.l0
        public final void onOp(Boolean bool) {
            kotlin.jvm.internal.o.d(bool);
            if (bool.booleanValue()) {
                BaseFeedLoader.requestInit$default(NearbyVideoPresenter.this.getFeedLoader(), false, 1, null);
                return;
            }
            NearbyVideoPresenter nearbyVideoPresenter = NearbyVideoPresenter.this;
            q3 q3Var = new q3(0);
            q3Var.f352589b = -2;
            nearbyVideoPresenter.checkEmptyHeader(q3Var);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$checkEmptyHeader$1 */
    public static final class C01341 extends kotlin.jvm.internal.q implements di5.a {
        final /* synthetic */ q3 $r;
        final /* synthetic */ NearbyVideoPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01341(q3 q3Var, NearbyVideoPresenter nearbyVideoPresenter) {
            super(0);
            this.$r = q3Var;
            this.this$0 = nearbyVideoPresenter;
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() throws Resources.NotFoundException {
            m121invoke();
            return f0.f319900a;
        }

        /* renamed from: invoke */
        public final void m121invoke() throws Resources.NotFoundException {
            RecyclerView recyclerView;
            q3 q3Var = this.$r;
            if (q3Var == null) {
                q3Var = new q3(0);
                q3Var.f352590c = a3.f181960a.getResources().getString(R.string.era);
            }
            b viewCallback = this.this$0.getViewCallback();
            c2 adapter = (viewCallback == null || (recyclerView = ((d0) viewCallback).getRecyclerView()) == null) ? null : recyclerView.getAdapter();
            WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
            boolean z16 = (wxRecyclerAdapter != null ? wxRecyclerAdapter.v() : 0) <= 0;
            m2.j(NearbyVideoPresenter.TAG, "[checkEmptyHeader] isEmpty=" + z16 + " reason=" + q3Var, null);
            boolean z17 = q3Var.f352588a != 2 && q3Var.f352589b == -2;
            if (z16 || z17) {
                if (z17) {
                    this.this$0.getFeedLoader().getDataList().clear();
                    if (wxRecyclerAdapter != null) {
                        wxRecyclerAdapter.notifyDataSetChanged();
                    }
                    this.this$0.isEmptyLocation = true;
                }
                b viewCallback2 = this.this$0.getViewCallback();
                RefreshLoadMoreLayout refreshLoadMoreLayoutC = viewCallback2 != null ? ((d0) viewCallback2).c() : null;
                if (refreshLoadMoreLayoutC != null) {
                    refreshLoadMoreLayoutC.setEnableLoadMore(false);
                }
                sf2.q qVar = this.this$0.emptyData;
                String string = a3.f181960a.getResources().getString(R.string.era);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                qVar.getClass();
                qVar.f355526d = string;
                this.this$0.emptyData.f355527e = q3Var.f352589b;
                this.this$0.emptyData.f355528f = 1002;
                if ((wxRecyclerAdapter == null || wxRecyclerAdapter.S(this.this$0.emptyData)) ? false : true) {
                    wxRecyclerAdapter.M(this.this$0.emptyData, false);
                } else if (wxRecyclerAdapter != null) {
                    wxRecyclerAdapter.Z(this.this$0.emptyData.hashCode());
                }
            } else if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.e0(this.this$0.emptyData.hashCode(), false);
            }
            b viewCallback3 = this.this$0.getViewCallback();
            RefreshLoadMoreLayout refreshLoadMoreLayoutC2 = viewCallback3 != null ? ((d0) viewCallback3).c() : null;
            if (refreshLoadMoreLayoutC2 == null) {
                return;
            }
            refreshLoadMoreLayoutC2.setEnableNestedScroll((q3Var.f352589b == -1 && z16) ? false : true);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016\u00a8\u0006\t"}, d2 = {"com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter$onAttach$1", "Landroidx/recyclerview/widget/t2;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "Loh5/f0;", "onScrolled", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$onAttach$1 */
    public static final class C01351 extends t2 {
        private byte _hellAccFlag_;

        public C01351() {
        }

        @Override // androidx.recyclerview.widget.t2
        public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(recyclerView);
            arrayList.add(Integer.valueOf(i16));
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter$onAttach$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter$onAttach$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
        }

        @Override // androidx.recyclerview.widget.t2
        public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(recyclerView);
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(Integer.valueOf(i17));
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter$onAttach$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
            kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
            NearbyVideoPresenter.this.totalDy -= i17;
            ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter$onAttach$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$onRefresh$1 */
    public static final class C01361 extends kotlin.jvm.internal.q implements di5.a {

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        /* renamed from: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$onRefresh$1$1 */
        public static final class RunnableC00591 implements Runnable {
            public RunnableC00591() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                q3 q3Var = new q3(0);
                q3Var.f352589b = -2;
                ((d0) nearbyVideoPresenter.getViewCallback()).c().Q(q3Var);
            }
        }

        public C01361() {
            super(0);
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m122invoke();
            return f0.f319900a;
        }

        /* renamed from: invoke */
        public final void m122invoke() {
            ((d0) NearbyVideoPresenter.this.getViewCallback()).c().postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter.onRefresh.1.1
                public RunnableC00591() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    q3 q3Var = new q3(0);
                    q3Var.f352589b = -2;
                    ((d0) nearbyVideoPresenter.getViewCallback()).c().Q(q3Var);
                }
            }, 200L);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$onRefresh$2 */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.q implements di5.a {

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        /* renamed from: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$onRefresh$2$1 */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements di5.a {
            final /* synthetic */ NearbyVideoPresenter this$0;

            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
            /* renamed from: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$onRefresh$2$1$1 */
            public static final class C00601 extends kotlin.jvm.internal.q implements di5.a {
                final /* synthetic */ boolean $succ;
                final /* synthetic */ NearbyVideoPresenter this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00601(boolean z16, NearbyVideoPresenter nearbyVideoPresenter) {
                    super(0);
                    this.$succ = z16;
                    this.this$0 = nearbyVideoPresenter;
                }

                @Override // di5.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m125invoke();
                    return f0.f319900a;
                }

                /* renamed from: invoke */
                public final void m125invoke() {
                    if (this.$succ) {
                        this.this$0.requestRefresh();
                    } else {
                        this.this$0.requestRefreshNoPermission();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(NearbyVideoPresenter nearbyVideoPresenter) {
                super(0);
                this.this$0 = nearbyVideoPresenter;
            }

            @Override // di5.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m124invoke();
                return f0.f319900a;
            }

            /* renamed from: invoke */
            public final void m124invoke() {
                boolean zD = n3.f96932a.d();
                this.this$0.setRequestingLbs(false);
                ah0.v.V(new C00601(zD, this.this$0));
            }
        }

        public AnonymousClass2() {
            super(0);
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m123invoke();
            return f0.f319900a;
        }

        /* renamed from: invoke */
        public final void m123invoke() {
            if (NearbyVideoPresenter.this.getIsRequestingLbs()) {
                return;
            }
            NearbyVideoPresenter.this.setRequestingLbs(true);
            ah0.v.K("LbsPresenter_requestLbs", true, new AnonymousClass1(NearbyVideoPresenter.this));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$onRefresh$3 */
    public static final class AnonymousClass3 extends kotlin.jvm.internal.q implements di5.a {
        public AnonymousClass3() {
            super(0);
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m126invoke();
            return f0.f319900a;
        }

        /* renamed from: invoke */
        public final void m126invoke() {
            NearbyVideoPresenter.this.requestRefresh();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$onRefreshEnd$1 */
    public static final class C01371 extends kotlin.jvm.internal.q implements di5.a {
        public static final C01371 INSTANCE = new C01371();

        public C01371() {
            super(0);
        }

        /* renamed from: invoke */
        public final void m127invoke() {
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m127invoke();
            return f0.f319900a;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$requestRefreshNoPermission$1 */
    public static final class RunnableC01381 implements Runnable {
        public RunnableC01381() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            q3 q3Var = new q3(0);
            q3Var.f352589b = -2;
            ((d0) NearbyVideoPresenter.this.getViewCallback()).c().Q(q3Var);
        }
    }

    public NearbyVideoPresenter(MMActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.activity = activity;
        d05.u uVar = d05.u.f207372a;
        c1 c1VarA = uVar.e(w6.class).a(q2.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        q2 q2Var = (q2) c1VarA;
        this.tlCache = q2Var;
        boolean zD3 = q2Var.D3(2);
        this.canTimelineRefresh = zD3;
        m0 m0VarA = m0.f102154e.a(2);
        int i16 = !zD3 ? 1 : 0;
        al2 al2VarJ3 = ((jz) uVar.c(activity).a(jz.class)).J3();
        al2VarJ3.set(5, Integer.valueOf(getCommentScene()));
        final NearbyVideoFeedLoader nearbyVideoFeedLoader = new NearbyVideoFeedLoader(m0VarA, i16, al2VarJ3);
        nearbyVideoFeedLoader.setInitDone(new q0() { // from class: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$feedLoader$2$1
            private byte _hellAccFlag_;

            @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
            public void call(int i17) {
                m2.j(nearbyVideoFeedLoader.getF116508d(), "[initData] canTimelineRefresh=" + this.canTimelineRefresh + ", incrementCount=" + i17, null);
                if (this.canTimelineRefresh) {
                    this.autoFlingToRefresh(0L, false);
                    ((d0) this.getViewCallback()).c().post(new Runnable() { // from class: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$feedLoader$2$1$call$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            p1.f230543a.b(2);
                        }
                    });
                } else {
                    l2 l2VarB3 = this.tlCache.B3(2);
                    final int i18 = l2VarB3.f366288c;
                    final int i19 = l2VarB3.f366289d;
                    m2.j(nearbyVideoFeedLoader.getF116508d(), "[initData] canTimelineRefresh " + this.canTimelineRefresh + " lastPos=" + i18 + " fromTopPixel=" + i19, null);
                    final RecyclerView.LayoutManager layoutManager = ((d0) this.getViewCallback()).getRecyclerView().getLayoutManager();
                    this.totalDy = i19;
                    if (layoutManager instanceof StaggeredGridLayoutManager) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(i19));
                        arrayList.add(Integer.valueOf(i18));
                        Collections.reverse(arrayList);
                        ie0.a.d(staggeredGridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter$feedLoader$2$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                        staggeredGridLayoutManager.O(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                        ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter$feedLoader$2$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                        RecyclerView recyclerView = ((d0) this.getViewCallback()).getRecyclerView();
                        final NearbyVideoPresenter nearbyVideoPresenter = this;
                        recyclerView.post(new Runnable() { // from class: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$feedLoader$2$1$call$2
                            private byte _hellAccFlag_;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                StaggeredGridLayoutManager staggeredGridLayoutManager2 = (StaggeredGridLayoutManager) layoutManager;
                                int i26 = i18;
                                int i27 = i19;
                                ArrayList arrayList2 = new ArrayList();
                                ThreadLocal threadLocal2 = je0.c.f279565a;
                                arrayList2.add(Integer.valueOf(i27));
                                arrayList2.add(Integer.valueOf(i26));
                                Collections.reverse(arrayList2);
                                ie0.a.d(staggeredGridLayoutManager2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter$feedLoader$2$1$call$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                                staggeredGridLayoutManager2.O(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
                                ie0.a.f(staggeredGridLayoutManager2, "com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter$feedLoader$2$1$call$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                                nearbyVideoPresenter.checkAutoPlay("IInitDone");
                            }
                        });
                    }
                    if (i17 <= 0) {
                        this.checkEmptyHeader(null);
                    }
                }
                ((d0) this.getViewCallback()).c().post(new Runnable() { // from class: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$feedLoader$2$1$call$3
                    @Override // java.lang.Runnable
                    public final void run() {
                        p1.f230543a.c();
                    }
                });
                ph2.b bVar = this.nextPagePreload;
                if (bVar != null) {
                    bVar.f327332g = true;
                }
            }
        });
        this.feedLoader = nearbyVideoFeedLoader;
        this.tagViewActionCallback = new q1() { // from class: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter$tagViewActionCallback$1
            public final WxRecyclerAdapter<?> getAdapter() {
                c2 adapter = ((d0) this.this$0.getViewCallback()).getRecyclerView().getAdapter();
                kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.WxRecyclerAdapter<*>");
                return (WxRecyclerAdapter) adapter;
            }

            @Override // s65.m1
            public void onChanged() {
                b viewCallback = this.this$0.getViewCallback();
                if (viewCallback != null) {
                    ((d0) viewCallback).c().onChanged();
                }
            }

            @Override // s65.m1
            public void onItemRangeChanged(int i17, int i18) {
                b viewCallback = this.this$0.getViewCallback();
                if (viewCallback != null) {
                    RefreshLoadMoreLayout refreshLoadMoreLayoutC = ((d0) viewCallback).c();
                    WxRecyclerAdapter<?> adapter = getAdapter();
                    refreshLoadMoreLayoutC.onItemRangeChanged(i17 + (adapter != null ? adapter.X() : 0), i18);
                }
            }

            @Override // s65.m1
            public void onItemRangeInserted(int i17, int i18) {
                b viewCallback = this.this$0.getViewCallback();
                if (viewCallback != null) {
                    RefreshLoadMoreLayout refreshLoadMoreLayoutC = ((d0) viewCallback).c();
                    WxRecyclerAdapter<?> adapter = getAdapter();
                    refreshLoadMoreLayoutC.onItemRangeInserted(i17 + (adapter != null ? adapter.X() : 0), i18);
                }
            }

            @Override // s65.m1
            public void onItemRangeMoved(int i17, int i18, int i19) {
                b viewCallback = this.this$0.getViewCallback();
                if (viewCallback != null) {
                    RefreshLoadMoreLayout refreshLoadMoreLayoutC = ((d0) viewCallback).c();
                    WxRecyclerAdapter<?> adapter = getAdapter();
                    int iX = i17 + (adapter != null ? adapter.X() : 0);
                    WxRecyclerAdapter<?> adapter2 = getAdapter();
                    refreshLoadMoreLayoutC.onItemRangeMoved(iX, i18 + (adapter2 != null ? adapter2.X() : 0), i19);
                }
            }

            @Override // s65.m1
            public void onItemRangeRemoved(int i17, int i18) {
                b viewCallback = this.this$0.getViewCallback();
                if (viewCallback != null) {
                    RefreshLoadMoreLayout refreshLoadMoreLayoutC = ((d0) viewCallback).c();
                    WxRecyclerAdapter<?> adapter = getAdapter();
                    refreshLoadMoreLayoutC.onItemRangeRemoved(i17 + (adapter != null ? adapter.X() : 0), i18);
                }
            }

            @Override // s65.p1
            public void onPreFinishLoadMore(q3 reason) {
                kotlin.jvm.internal.o.g(reason, "reason");
                ((d0) this.this$0.getViewCallback()).c().O(reason);
            }

            @Override // s65.p1
            public void onPreFinishLoadMoreSmooth(q3 reason) {
                kotlin.jvm.internal.o.g(reason, "reason");
                ((d0) this.this$0.getViewCallback()).c().onPreFinishLoadMoreSmooth(reason);
                ph2.b bVar = this.this$0.nextPagePreload;
                if (bVar != null) {
                    bVar.a(reason.f352593f);
                }
            }

            @Override // s65.p1
            public void onPreFinishRefresh(q3 reason) {
                kotlin.jvm.internal.o.g(reason, "reason");
                ((d0) this.this$0.getViewCallback()).c().onPreFinishRefresh(reason);
            }

            @Override // s65.m1
            public void onItemRangeChanged(int i17, int i18, Object obj) {
                b viewCallback = this.this$0.getViewCallback();
                if (viewCallback != null) {
                    RefreshLoadMoreLayout refreshLoadMoreLayoutC = ((d0) viewCallback).c();
                    WxRecyclerAdapter<?> adapter = getAdapter();
                    refreshLoadMoreLayoutC.onItemRangeChanged(i17 + (adapter != null ? adapter.X() : 0), i18, obj);
                }
            }
        };
        this.emptyData = new sf2.q(null, 0, 0, null, 15, null);
        this.msgNotifyData = new sf2.r();
        this.isFirstOnUserVisibleFocused = true;
        this.isFirstOnResume = true;
    }

    public final void checkAutoPlay(String str) throws JSONException {
        if (!this.isOnResume) {
            m2.j(TAG, "checkAutoPlay " + str + " return for isOnResume:" + this.isOnResume + ' ', null);
            return;
        }
        if (this.isOnUserVisibleFocused) {
            i0 i0Var = this.liveAutoPlayManager;
            if (i0Var != null) {
                i0Var.g();
                return;
            }
            return;
        }
        m2.j(TAG, "checkAutoPlay " + str + " return for isOnUserVisibleFocused:" + this.isOnUserVisibleFocused + '}', null);
    }

    public static /* synthetic */ void checkAutoPlay$default(NearbyVideoPresenter nearbyVideoPresenter, String str, int i16, Object obj) throws JSONException {
        if ((i16 & 1) != 0) {
            str = "";
        }
        nearbyVideoPresenter.checkAutoPlay(str);
    }

    public final void checkEmptyHeader(q3 q3Var) {
        ah0.v.V(new C01341(q3Var, this));
    }

    public static /* synthetic */ void checkEmptyHeader$default(NearbyVideoPresenter nearbyVideoPresenter, q3 q3Var, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            q3Var = null;
        }
        nearbyVideoPresenter.checkEmptyHeader(q3Var);
    }

    private final void checkPermission() {
        this.lastOnPauseHasPermission = ((to2.c0) ((i1) d05.u.f207372a.e(f5.class).c(i1.class))).A3();
    }

    private final void checkTryRequestFirstPageAgain() {
        if (!this.isOnResume) {
            m2.j(TAG, "shouldTryRequestFirstPageAgain return for isOnResume:" + this.isOnResume, null);
            return;
        }
        if (!this.isOnUserVisibleFocused) {
            m2.j(TAG, "shouldTryRequestFirstPageAgain return for isOnUserVisibleFocused:" + this.isOnUserVisibleFocused, null);
            return;
        }
        if (this.lastOnPauseHasPermission) {
            m2.j(TAG, "shouldTryRequestFirstPageAgain return for lastOnPauseHasPermission:" + this.lastOnPauseHasPermission, null);
        } else if (!((to2.c0) ((i1) d05.u.f207372a.e(f5.class).c(i1.class))).A3()) {
            m2.j(TAG, "shouldTryRequestFirstPageAgain return for permission:" + this.lastOnPauseHasPermission, null);
        } else {
            m2.j(TAG, "shouldTryRequestFirstPageAgain requestInit", null);
            checkEmptyHeader$default(this, null, 1, null);
            NearbyVideoFeedLoader nearbyVideoFeedLoader = this.feedLoader;
            kotlin.jvm.internal.o.d(nearbyVideoFeedLoader);
            BaseFeedLoader.requestInit$default(nearbyVideoFeedLoader, false, 1, null);
        }
    }

    private final int findFirstPosition(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            int[] iArr = new int[2];
            ((StaggeredGridLayoutManager) layoutManager).u(iArr);
            return iArr[0];
        }
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).w();
        }
        return 0;
    }

    private final void requestLocationPermission() {
        boolean zGa;
        Object objL = j1.u().d().l(274436, null);
        if (cv0.c.f(objL instanceof String ? (String) objL : null)) {
            h70.j jVar = (h70.j) n0.c(h70.j.class);
            MMActivity mMActivity = this.activity;
            ((g70.f) jVar).getClass();
            zGa = pp4.u.d(mMActivity, "android.permission.ACCESS_FINE_LOCATION", true);
            if (!zGa) {
                if (j1.u().d().o(y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, false)) {
                    h70.j jVar2 = (h70.j) n0.c(h70.j.class);
                    MMActivity mMActivity2 = this.activity;
                    ((g70.f) jVar2).getClass();
                    pp4.u.i(mMActivity2, "android.permission.ACCESS_FINE_LOCATION", ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS);
                } else {
                    dr.c0 c0Var = (dr.c0) n0.c(dr.c0.class);
                    MMActivity mMActivity3 = this.activity;
                    String string = mMActivity3.getString(R.string.gh2, k2.d());
                    ((cr.a) c0Var).getClass();
                    c01.b.c(mMActivity3, string, 30764, true);
                }
            }
        } else {
            zGa = ((g70.f) ((h70.j) n0.c(h70.j.class))).ga(this.activity, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS, null, null);
        }
        m2.j(TAG, "requestLocationPermission checkLocation:" + zGa, null);
    }

    public final void requestRefresh() {
        if (!((e1) ((yt4.n0) n0.c(yt4.n0.class))).sa(h0.LOCAION, g0.f439603n)) {
            requestRefreshNoPermission();
        } else {
            ((f3) n0.c(f3.class)).Ta(this.activity, 6);
            this.feedLoader.requestRefresh();
        }
    }

    public final void requestRefreshNoPermission() {
        ((f3) n0.c(f3.class)).Ta(this.activity, 7);
        ((d0) getViewCallback()).c().postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter.requestRefreshNoPermission.1
            public RunnableC01381() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                q3 q3Var = new q3(0);
                q3Var.f352589b = -2;
                ((d0) NearbyVideoPresenter.this.getViewCallback()).c().Q(q3Var);
            }
        }, 200L);
    }

    public void autoFlingToRefresh(long j16, boolean z16) {
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = ((d0) getViewCallback()).c();
        refreshLoadMoreLayoutC.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter.autoFlingToRefresh.1
            final /* synthetic */ boolean $isSilence;

            public AnonymousClass1(boolean z162) {
                z = z162;
            }

            @Override // java.lang.Runnable
            public final void run() {
                refreshLoadMoreLayout.L(z);
            }
        }, j16);
    }

    @Override // com.tencent.mm.plugin.finder.nearby.video.a
    public boolean checkAndShowBusinessPermissionDialog() {
        if (!((e1) ((yt4.n0) n0.c(yt4.n0.class))).ga(h0.LOCAION, g0.f439603n, new l0() { // from class: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter.checkAndShowBusinessPermissionDialog.1
            public C01331() {
            }

            @Override // yt4.l0
            public final void onOp(Boolean bool) {
                kotlin.jvm.internal.o.d(bool);
                if (bool.booleanValue()) {
                    BaseFeedLoader.requestInit$default(NearbyVideoPresenter.this.getFeedLoader(), false, 1, null);
                    return;
                }
                NearbyVideoPresenter nearbyVideoPresenter = NearbyVideoPresenter.this;
                q3 q3Var = new q3(0);
                q3Var.f352589b = -2;
                nearbyVideoPresenter.checkEmptyHeader(q3Var);
            }
        })) {
            return false;
        }
        m2.j(TAG, "shouldTryRequestFirstPageAgain return for permission:" + this.lastOnPauseHasPermission, null);
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.nearby.video.a
    public int getCommentScene() {
        return 15;
    }

    public final NearbyVideoFeedLoader getFeedLoader() {
        return this.feedLoader;
    }

    public List<c75.w> getHeaderInfo() {
        LinkedList linkedList = new LinkedList();
        int iR = j1.u().d().r(y2.USERINFO_FINDER_WX_MENTION_COMMENT_INT_SYNC, 0);
        int iR2 = j1.u().d().r(y2.USERINFO_FINDER_WX_MENTION_LIKE_INT_SYNC, 0);
        int iR3 = j1.u().d().r(y2.USERINFO_FINDER_WX_MENTION_OBJECT_LIEK_LIKE_INT_SYNC, 0);
        int iR4 = j1.u().d().r(y2.USERINFO_FINDER_WX_MENTION_OBJECT_RECOMMEND_LIKE_INT_SYNC, 0);
        sf2.r rVar = this.msgNotifyData;
        rVar.f355549d = iR + iR2 + iR3 + iR4;
        Object objM = j1.u().d().m(y2.USERINFO_FINDER_WX_MENTION_AVATAR_STRING_SYNC, "");
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
        rVar.getClass();
        rVar.f355553h = (String) objM;
        linkedList.add(this.msgNotifyData);
        return linkedList;
    }

    public final b getViewCallback() {
        b bVar = this.viewCallback;
        if (bVar != null) {
            return bVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    /* renamed from: isRequestingLbs, reason: from getter */
    public final boolean getIsRequestingLbs() {
        return this.isRequestingLbs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v4 */
    public void onActionbarClick(boolean z16) {
        String str;
        ?? r122;
        RecyclerView recyclerView = ((d0) getViewCallback()).getRecyclerView();
        int iFindFirstPosition = findFirstPosition(recyclerView);
        m2.j(TAG, "[onActionbarClick] position=" + iFindFirstPosition + " isDouble=" + z16, null);
        if (!z16) {
            MMActivity context = this.activity;
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
            if (jzVar != null) {
                bv4.m mVarC = n0.c(f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((f3) mVarC).Ba(jzVar.J3(), 1, 0);
                return;
            }
            return;
        }
        if (iFindFirstPosition <= 12) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            str = "getService(...)";
            r122 = 0;
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter", "onActionbarClick", "(Z)V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter", "onActionbarClick", "(Z)V", "Undefined", "smoothScrollToPosition", "(I)V");
        } else {
            str = "getService(...)";
            r122 = 0;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter", "onActionbarClick", "(Z)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter", "onActionbarClick", "(Z)V", "Undefined", "scrollToPosition", "(I)V");
        }
        if (iFindFirstPosition <= 12) {
            autoFlingToRefresh(20L, r122);
        } else {
            autoFlingToRefresh(600L, r122);
        }
        MMActivity context2 = this.activity;
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar2 = (jz) d05.z.f207384a.a(context2).a(jz.class);
        if (jzVar2 != null) {
            bv4.m mVarC2 = n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC2, str);
            ((f3) mVarC2).Ba(jzVar2.J3(), 5, r122);
        }
    }

    @Override // gj2.a
    public void onDetach() {
        this.feedLoader.unregister(this.tagViewActionCallback);
        NearbyVideoFeedLoader nearbyVideoFeedLoader = this.feedLoader;
        kotlin.jvm.internal.o.d(nearbyVideoFeedLoader);
        if (nearbyVideoFeedLoader.getDataListJustForAdapter().size() > 0) {
            ((q2) d05.u.f207372a.e(w6.class).a(q2.class)).E3(2);
        }
        this.firstAttach = false;
        i0 i0Var = this.liveAutoPlayManager;
        if (i0Var != null) {
            i0Var.o();
        }
    }

    public void onFinishing() {
        m2.j(TAG, "[onFinishing] position=" + findFirstPosition(((d0) getViewCallback()).getRecyclerView()) + " totalDy=" + this.totalDy, null);
        for (j5 j5Var : this.feedLoader.getDataListJustForAdapter()) {
            if (j5Var instanceof BaseFinderFeed) {
                ((BaseFinderFeed) j5Var).I0();
            }
        }
        q2.F3(this.tlCache, 2, 0, this.totalDy, this.feedLoader.getDataListJustForAdapter(), null, null, false, 0, null, e0.CTRL_INDEX, null);
    }

    @Override // com.tencent.mm.plugin.finder.nearby.video.a
    public void onLoadMore() {
        ph2.b bVar = this.nextPagePreload;
        if (bVar != null && bVar.f327333h) {
            m2.j(TAG, "onLoadMore is preloading.", null);
        } else {
            BaseFeedLoader.requestLoadMore$default(this.feedLoader, false, 1, null);
        }
    }

    public final void onPause() {
        this.isOnResume = false;
        i0 i0Var = this.liveAutoPlayManager;
        if (i0Var != null) {
            i0Var.m();
        }
        i0 i0Var2 = this.liveAutoPlayManager;
        if (i0Var2 != null) {
            y00.i0.a(i0Var2, null, 1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.nearby.video.a
    public void onRefresh() {
        C01361 c01361 = new C01361();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        to2.c0 c0Var = (to2.c0) ((i1) d05.u.f207372a.e(f5.class).c(i1.class));
        if (!c0Var.A3()) {
            c01361.invoke();
        } else if (kc.a() - c0Var.D3() < 300000) {
            anonymousClass3.invoke();
        } else {
            anonymousClass2.invoke();
        }
    }

    @Override // com.tencent.mm.plugin.finder.nearby.video.a
    public void onRefreshEnd(q3 reason) throws JSONException {
        View viewFindViewById;
        TextView textView;
        kotlin.jvm.internal.o.g(reason, "reason");
        if (reason.f352595h <= 0) {
            ((d0) getViewCallback()).c().W(0L, C01371.INSTANCE);
        }
        if (reason.f352593f) {
            if (!((d0) getViewCallback()).c().isHasBottomMore) {
                ((d0) getViewCallback()).c().setHasBottomMore(true);
                View f200111x = ((d0) getViewCallback()).c().getF200111x();
                if (f200111x != null && (textView = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                    textView.setVisibility(0);
                }
                View f200111x2 = ((d0) getViewCallback()).c().getF200111x();
                if (f200111x2 != null && (viewFindViewById = f200111x2.findViewById(R.id.ilg)) != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            if (!((d0) getViewCallback()).c().getEnableLoadMore()) {
                ((d0) getViewCallback()).c().setEnableLoadMore(true);
                RefreshLoadMoreLayout refreshLoadMoreLayoutC = ((d0) getViewCallback()).c();
                View viewInflate = ad.b(this.activity).inflate(R.layout.bs5, (ViewGroup) null);
                kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                refreshLoadMoreLayoutC.setLoadMoreFooter(viewInflate);
            }
        }
        checkEmptyHeader(reason);
        ((w6) n0.c(w6.class)).ke().Q("finder_tl_nearby_tab");
        ((w6) n0.c(w6.class)).ke().o0("finder_tl_nearby_tab", "onRefreshEnd");
        p9 p9Var = q9.f100003a;
        MMActivity activity = this.activity;
        kotlin.jvm.internal.o.g(activity, "activity");
        p9Var.n(2, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3());
        ((w6) n0.c(w6.class)).ke().Q("NearbyFeedTab");
        ph2.b bVar = this.nextPagePreload;
        if (bVar != null) {
            bVar.a(reason.f352593f);
        }
        checkAutoPlay("onRefreshEnd");
    }

    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        m2.j(TAG, "onRequestPermissionsResult requestCode:" + requestCode + " grantResults[0]:" + grantResults[0], null);
        if (requestCode == 79 || requestCode == 153) {
            if (grantResults[0] == 0) {
                checkTryRequestFirstPageAgain();
            } else {
                m2.j(TAG, "onRequestPermissionsResult return for grant.", null);
            }
        }
    }

    public final void onResume() throws JSONException {
        this.isOnResume = true;
        if (!this.isFirstOnResume) {
            checkTryRequestFirstPageAgain();
        }
        checkAutoPlay("onStart");
        this.isFirstOnResume = false;
    }

    public final void onStop() {
        checkPermission();
    }

    public void onUserVisibleFocused() throws JSONException {
        if (this.firstAttach) {
            if (!((to2.c0) ((i1) d05.u.f207372a.e(f5.class).c(i1.class))).A3()) {
                q3 q3Var = new q3(0);
                q3Var.f352589b = -2;
                checkEmptyHeader(q3Var);
                requestLocationPermission();
            } else if (checkAndShowBusinessPermissionDialog()) {
                return;
            } else {
                BaseFeedLoader.requestInit$default(this.feedLoader, false, 1, null);
            }
            this.firstAttach = false;
        }
        this.isOnUserVisibleFocused = true;
        if (!this.isFirstOnUserVisibleFocused) {
            checkTryRequestFirstPageAgain();
        }
        checkAutoPlay("onUserVisibleFocused");
        this.isFirstOnUserVisibleFocused = false;
    }

    public void onUserVisibleUnFocused() {
        this.isOnUserVisibleFocused = false;
        i0 i0Var = this.liveAutoPlayManager;
        if (i0Var != null) {
            i0Var.m();
        }
        i0 i0Var2 = this.liveAutoPlayManager;
        if (i0Var2 != null) {
            y00.i0.a(i0Var2, null, 1, null);
        }
    }

    public final void refreshRV(Intent data) {
        RecyclerView recyclerView;
        com.tencent.mm.protobuf.g gVar;
        kotlin.jvm.internal.o.g(data, "data");
        b viewCallback = getViewCallback();
        if (viewCallback == null || (recyclerView = ((d0) viewCallback).getRecyclerView()) == null) {
            return;
        }
        s9 s9VarT = a1.t(recyclerView, data, this.feedLoader, false, NearbyVideoPresenter$refreshRV$1$backCache$1.INSTANCE);
        j1.u().d().x(j42.y.c(2), x8.l((s9VarT == null || (gVar = s9VarT.f102467b) == null) ? null : gVar.g()));
    }

    public final void setRequestingLbs(boolean z16) {
        this.isRequestingLbs = z16;
    }

    public final void setViewCallback(b bVar) {
        kotlin.jvm.internal.o.g(bVar, "<set-?>");
        this.viewCallback = bVar;
    }

    public void onAttach(b callback) {
        String string;
        kotlin.jvm.internal.o.g(callback, "callback");
        setViewCallback(callback);
        b viewCallback = getViewCallback();
        ArrayList data = this.feedLoader.getDataListJustForAdapter();
        d0 d0Var = (d0) viewCallback;
        d0Var.getClass();
        kotlin.jvm.internal.o.g(data, "data");
        Resources resources = a3.f181960a.getResources();
        d0Var.e().setLimitTopRequest(((int) resources.getDimension(R.dimen.zi)) - ((int) resources.getDimension(R.dimen.bu)));
        d0Var.e().setRefreshTargetY(((int) resources.getDimension(R.dimen.dj)) - ((int) resources.getDimension(R.dimen.zi)));
        d0Var.e().setDamping(1.85f);
        RecyclerView recyclerView = d0Var.e().getRecyclerView();
        jd0 jd0Var = d0Var.f115242h;
        Context context = d0Var.f115241g.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        recyclerView.setLayoutManager(jd0Var.d(context));
        r rVar = (r) jd0Var;
        recyclerView.N(new q());
        recyclerView.setRecycledViewPool(jd0Var.e(d0Var.f115238d));
        androidx.recyclerview.widget.k2 itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        recyclerView.setTag(R.id.swn, Boolean.TRUE);
        y yVar = new y(data, new NearbyVideoStaggeredConfig$getItemConvertFactory$1(rVar, new b0(d0Var)));
        yVar.f20416o = new u(data, d0Var, recyclerView);
        recyclerView.setAdapter(yVar);
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemViewCacheSize(4);
        a20 a20Var = a20.f118939a;
        ((WxRecyclerView) recyclerView).setFlingSpeedFactor(((Number) ((o32.g) ((oh5.n) a20.U0).getValue()).p()).intValue());
        d0Var.e().setActionCallback(new v(d0Var));
        AbsNearByFragment fragment = d0Var.f115239e;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        d05.z zVar = d05.z.f207384a;
        c1 c1VarA = zVar.b(fragment).a(jz.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        h42.n nVarM3 = ((jz) c1VarA).M3(-1);
        if (nVarM3 != null) {
            nVarM3.d(recyclerView);
        }
        c75.o.b(recyclerView, new w(d0Var), x.f115289d);
        ((d0) getViewCallback()).getRecyclerView().f(new t2() { // from class: com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter.onAttach.1
            private byte _hellAccFlag_;

            public C01351() {
            }

            @Override // androidx.recyclerview.widget.t2
            public void onScrollStateChanged(RecyclerView recyclerView2, int i16) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(recyclerView2);
                arrayList.add(Integer.valueOf(i16));
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter$onAttach$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
                ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter$onAttach$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
            }

            @Override // androidx.recyclerview.widget.t2
            public void onScrolled(RecyclerView recyclerView2, int i16, int i17) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(recyclerView2);
                arrayList.add(Integer.valueOf(i16));
                arrayList.add(Integer.valueOf(i17));
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter$onAttach$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
                kotlin.jvm.internal.o.g(recyclerView2, "recyclerView");
                NearbyVideoPresenter.this.totalDy -= i17;
                ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/video/NearbyVideoPresenter$onAttach$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            }
        });
        this.nextPagePreload = new ph2.b(((d0) getViewCallback()).getRecyclerView(), this.feedLoader, null, getCommentScene());
        Dispatcher.register$default(this.feedLoader, this.tagViewActionCallback, false, 2, null);
        this.firstAttach = true;
        MMActivity mMActivity = this.activity;
        RecyclerView recyclerView2 = ((d0) getViewCallback()).getRecyclerView();
        NearbyVideoFeedLoader nearbyVideoFeedLoader = this.feedLoader;
        kotlin.jvm.internal.o.d(nearbyVideoFeedLoader);
        List dataListJustForAdapter = nearbyVideoFeedLoader.getDataListJustForAdapter();
        xh0.y yVar2 = xh0.y.f423704q;
        MMActivity activity = this.activity;
        kotlin.jvm.internal.o.g(activity, "activity");
        jz jzVar = (jz) zVar.a(activity).a(jz.class);
        if (jzVar == null || (string = Integer.valueOf(jzVar.f126830m).toString()) == null) {
            string = "";
        }
        i0 i0Var = new i0(mMActivity, recyclerView2, dataListJustForAdapter, false, 0, false, false, false, null, yVar2, 11, string, 0, false, null, 29152, null);
        this.liveAutoPlayManager = i0Var;
        i0Var.e(null);
        checkPermission();
    }
}
