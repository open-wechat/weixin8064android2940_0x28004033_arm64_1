package com.tencent.mm.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.u3;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.MMProcessBar;
import di5.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import oh5.f0;
import s65.c4;
import s65.d4;
import s65.f4;
import s65.h4;
import s65.i4;
import s65.l4;
import s65.o3;
import s65.p3;
import s65.p4;
import s65.q1;
import s65.q4;
import s65.r3;
import s65.r4;
import s65.s3;
import s65.s4;
import s65.t3;
import s65.v3;
import s65.w3;
import s65.w4;
import s65.x3;
import s65.y3;
import s65.z3;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002:\u0006|=\u008d\u0001\u008e\u0001B!\b\u0016\u0012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u0001\u0012\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001\u00a2\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001B*\b\u0016\u0012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u0001\u0012\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001\u0012\u0007\u0010\u008b\u0001\u001a\u00020\u0010\u00a2\u0006\u0006\b\u0089\u0001\u0010\u008c\u0001J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\b\u0010\n\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\u0010R$\u0010\u0018\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010#\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\"\u0010&\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R\"\u00100\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010\u001a\u001a\u0004\b.\u0010\u001c\"\u0004\b/\u0010\u001eR\"\u00106\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b1\u0010*\u001a\u0004\b2\u00103\"\u0004\b4\u00105R*\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\r8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010%\u001a\u0004\b8\u0010'\"\u0004\b9\u0010)R\"\u0010;\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b:\u0010%\u001a\u0004\b;\u0010'\"\u0004\b<\u0010)R$\u0010D\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010H\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bE\u0010?\u001a\u0004\bF\u0010A\"\u0004\bG\u0010CR\"\u0010L\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bI\u0010\u001a\u001a\u0004\bJ\u0010\u001c\"\u0004\bK\u0010\u001eR$\u0010T\u001a\u0004\u0018\u00010M8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010V\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bU\u0010%\u001a\u0004\bV\u0010'\"\u0004\bW\u0010)R\"\u0010[\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bX\u0010%\u001a\u0004\bY\u0010'\"\u0004\bZ\u0010)R\"\u0010_\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\\\u0010%\u001a\u0004\b]\u0010'\"\u0004\b^\u0010)R\"\u0010c\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b`\u0010%\u001a\u0004\ba\u0010'\"\u0004\bb\u0010)R*\u0010g\u001a\u00020\r2\u0006\u00107\u001a\u00020\r8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\bd\u0010%\u001a\u0004\be\u0010'\"\u0004\bf\u0010)R*\u0010k\u001a\u00020\r2\u0006\u00107\u001a\u00020\r8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\bh\u0010%\u001a\u0004\bi\u0010'\"\u0004\bj\u0010)R\"\u0010o\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bl\u0010%\u001a\u0004\bm\u0010'\"\u0004\bn\u0010)R$\u0010w\u001a\u0004\u0018\u00010p8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR$\u0010{\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bx\u0010\u0013\u001a\u0004\by\u0010\u0015\"\u0004\bz\u0010\u0017R'\u0010}\u001a\u0004\u0018\u00010|8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001d\u0010\u0083\u0001\u001a\u00020\r8\u0006X\u0086D\u00a2\u0006\u000e\n\u0005\b\u0083\u0001\u0010%\u001a\u0005\b\u0084\u0001\u0010'\u00a8\u0006\u008f\u0001"}, d2 = {"Lcom/tencent/mm/view/RefreshLoadMoreLayout;", "Lcom/tencent/mm/view/HeadFooterLayout;", "Ls65/q1;", "", "translationY", "Loh5/f0;", "setTranslationY", "Landroid/view/View;", "footer", "setLoadMoreFooter", "getLoadMoreFooter", "header", "setRefreshHeaderView", "", "refreshing", "setRefreshingState", "", "getRefreshHeaderHeight", "w", "Landroid/view/View;", "getRefreshHeader", "()Landroid/view/View;", "setRefreshHeader", "(Landroid/view/View;)V", "refreshHeader", "y", "I", "getLimitTopRequest", "()I", "setLimitTopRequest", "(I)V", "limitTopRequest", "z", "getLimitBottomRequest", "setLimitBottomRequest", "limitBottomRequest", "D", "Z", "isRefreshing", "()Z", "setRefreshing", "(Z)V", "F", "isLoadingMore", "setLoadingMore", "G", "getRefreshTargetY", "setRefreshTargetY", "refreshTargetY", "H", "getDamping", "()F", "setDamping", "(F)V", "damping", "value", "isHasBottomMore", "setHasBottomMore", "J", "isHasTopMore", "setHasTopMore", "Ls65/o3;", "L", "Ls65/o3;", "getActionCallback", "()Ls65/o3;", "setActionCallback", "(Ls65/o3;)V", "actionCallback", "M", "getReportCallback", "setReportCallback", "reportCallback", "R", "getParentTranslation", "setParentTranslation", "parentTranslation", "Lcom/tencent/mm/view/RefreshLoadMoreLayout$StickTopLoadingLayout;", ExifInterface.LATITUDE_SOUTH, "Lcom/tencent/mm/view/RefreshLoadMoreLayout$StickTopLoadingLayout;", "getStickTopLoadingLayout", "()Lcom/tencent/mm/view/RefreshLoadMoreLayout$StickTopLoadingLayout;", "setStickTopLoadingLayout", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$StickTopLoadingLayout;)V", "stickTopLoadingLayout", ExifInterface.GPS_DIRECTION_TRUE, "isShowLoadMoreLoading", "setShowLoadMoreLoading", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "getEnablePullDownHeader", "setEnablePullDownHeader", "enablePullDownHeader", ExifInterface.LONGITUDE_WEST, "getCanRefresh", "setCanRefresh", "canRefresh", "p0", "getCanLoadMore", "setCanLoadMore", "canLoadMore", "x0", "getEnableRefresh", "setEnableRefresh", "enableRefresh", "y0", "getEnableLoadMore", "setEnableLoadMore", "enableLoadMore", "l1", "getForbidVerticalScroll", "setForbidVerticalScroll", "forbidVerticalScroll", "Lkotlinx/coroutines/q2;", "p1", "Lkotlinx/coroutines/q2;", "getForbidVerticalScrollJob", "()Lkotlinx/coroutines/q2;", "setForbidVerticalScrollJob", "(Lkotlinx/coroutines/q2;)V", "forbidVerticalScrollJob", "q1", "getEmptyView", "setEmptyView", "emptyView", "Ls65/p3;", "test", "Ls65/p3;", "getTest", "()Ls65/p3;", "setTest", "(Ls65/p3;)V", "DEBUG", "getDEBUG", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "s65/q3", "StickTopLoadingLayout", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class RefreshLoadMoreLayout extends HeadFooterLayout implements q1 {

    /* renamed from: r1 */
    public static final /* synthetic */ int f200102r1 = 0;
    public int A;
    public int B;
    public boolean C;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean isRefreshing;
    public final q3 E;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean isLoadingMore;

    /* renamed from: G, reason: from kotlin metadata */
    public int refreshTargetY;

    /* renamed from: H, reason: from kotlin metadata */
    public float damping;

    /* renamed from: I, reason: from kotlin metadata */
    public boolean isHasBottomMore;

    /* renamed from: J, reason: from kotlin metadata */
    public boolean isHasTopMore;
    public Runnable K;

    /* renamed from: L, reason: from kotlin metadata */
    public o3 actionCallback;

    /* renamed from: M, reason: from kotlin metadata */
    public o3 reportCallback;
    public boolean N;
    public final boolean P;
    public boolean Q;

    /* renamed from: R, reason: from kotlin metadata */
    public int parentTranslation;

    /* renamed from: S */
    public StickTopLoadingLayout stickTopLoadingLayout;

    /* renamed from: T */
    public boolean isShowLoadMoreLoading;
    public boolean U;

    /* renamed from: V */
    public boolean enablePullDownHeader;

    /* renamed from: W */
    public boolean canRefresh;

    /* renamed from: l1, reason: from kotlin metadata */
    public boolean forbidVerticalScroll;

    /* renamed from: p0, reason: from kotlin metadata */
    public boolean canLoadMore;

    /* renamed from: p1, reason: from kotlin metadata */
    public q2 forbidVerticalScrollJob;

    /* renamed from: q1, reason: from kotlin metadata */
    public View emptyView;

    /* renamed from: u */
    public boolean f200108u;

    /* renamed from: v */
    public boolean f200109v;

    /* renamed from: w, reason: from kotlin metadata */
    public View refreshHeader;

    /* renamed from: x */
    public View f200111x;

    /* renamed from: x0, reason: from kotlin metadata */
    public boolean enableRefresh;

    /* renamed from: y, reason: from kotlin metadata */
    public int limitTopRequest;

    /* renamed from: y0, reason: from kotlin metadata */
    public boolean enableLoadMore;

    /* renamed from: z, reason: from kotlin metadata */
    public int limitBottomRequest;

    public RefreshLoadMoreLayout(Context context) {
        super(context);
        this.limitTopRequest = -1;
        this.limitBottomRequest = -1;
        this.E = new q3(Looper.getMainLooper());
        this.refreshTargetY = -1;
        this.isHasBottomMore = true;
        this.isHasTopMore = true;
        this.N = true;
        this.P = true;
        this.isShowLoadMoreLoading = true;
        this.canRefresh = true;
        this.canLoadMore = true;
        this.enableRefresh = true;
        this.enableLoadMore = true;
    }

    public static /* synthetic */ boolean F(RefreshLoadMoreLayout refreshLoadMoreLayout, boolean z16, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isAttachRefresh");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if ((i16 & 2) != 0) {
            str = "";
        }
        return refreshLoadMoreLayout.E(z16, str);
    }

    public static /* synthetic */ void I(RefreshLoadMoreLayout refreshLoadMoreLayout, s65.q3 q3Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: noFooterMore");
        }
        if ((i16 & 1) != 0) {
            q3Var = null;
        }
        refreshLoadMoreLayout.H(q3Var);
    }

    public static /* synthetic */ boolean K(RefreshLoadMoreLayout refreshLoadMoreLayout, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAutoToLoadMore");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        return refreshLoadMoreLayout.J(z16);
    }

    public static /* synthetic */ void T(RefreshLoadMoreLayout refreshLoadMoreLayout, int i16, boolean z16, l75.a aVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestRefresh");
        }
        if ((i17 & 1) != 0) {
            i16 = 0;
        }
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        if ((i17 & 4) != 0) {
            aVar = null;
        }
        refreshLoadMoreLayout.S(i16, z16, aVar);
    }

    public static /* synthetic */ void r(RefreshLoadMoreLayout refreshLoadMoreLayout, boolean z16, l lVar, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animToFinishLoadMore");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if ((i16 & 2) != 0) {
            lVar = s3.f352627d;
        }
        if ((i16 & 4) != 0) {
            aVar = t3.f352637d;
        }
        refreshLoadMoreLayout.q(z16, lVar, aVar);
    }

    public static /* synthetic */ void u(RefreshLoadMoreLayout refreshLoadMoreLayout, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animToFinishRefresh");
        }
        if ((i16 & 1) != 0) {
            aVar = w3.f352660d;
        }
        refreshLoadMoreLayout.t(aVar);
    }

    public static /* synthetic */ void w(RefreshLoadMoreLayout refreshLoadMoreLayout, int i16, boolean z16, l75.a aVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animToRefresh");
        }
        if ((i17 & 1) != 0) {
            i16 = 0;
        }
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        if ((i17 & 4) != 0) {
            aVar = null;
        }
        refreshLoadMoreLayout.v(i16, z16, aVar);
    }

    public final void B(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, hh0.a.D);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i16 = 0; i16 < indexCount; i16++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i16);
            if (index == 1) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                if (resourceId != 0) {
                    View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) null);
                    this.refreshHeader = viewInflate;
                    if (viewInflate != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(4);
                        Collections.reverse(arrayList);
                        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewInflate, "com/tencent/mm/view/RefreshLoadMoreLayout", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view = this.refreshHeader;
                    o.e(view, "null cannot be cast to non-null type android.view.View");
                    b(view, false);
                }
            } else if (index == 0) {
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                m2.j("MicroMsg.RLMoreLayout", "check footer res " + resourceId2 + " i " + i16, null);
                if (resourceId2 != 0) {
                    View viewInflate2 = LayoutInflater.from(getContext()).inflate(resourceId2, (ViewGroup) this, false);
                    this.f200111x = viewInflate2;
                    if (viewInflate2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(4);
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewInflate2, arrayList2.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewInflate2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(viewInflate2, "com/tencent/mm/view/RefreshLoadMoreLayout", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view2 = this.f200111x;
                    o.e(view2, "null cannot be cast to non-null type android.view.View");
                    a(view2, false);
                }
            }
        }
        m2.j("MicroMsg.RLMoreLayout", "has static refreshHeader=" + this.refreshHeader + " loadMoreFooter=" + this.f200111x + " hash=" + hashCode(), null);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.tencent.mm.view.HeadFooterLayout, g4.j0
    public boolean C(View child, View target, int i16, int i17) {
        o.g(child, "child");
        o.g(target, "target");
        return this.isSuperNestedScroll ? super.startNestedScroll(i16) : this.isEnableNestedScroll;
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:205:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean D(boolean r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.view.RefreshLoadMoreLayout.D(boolean, java.lang.String):boolean");
    }

    public final boolean E(boolean z16, String invokeSource) {
        o.g(invokeSource, "invokeSource");
        if (this.refreshHeader == null || !this.enableRefresh || !this.canRefresh) {
            return false;
        }
        RecyclerView.LayoutManager layoutManager = getRecyclerView().getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            if (z16) {
                if (getTranslationY() <= (-this.A)) {
                    return false;
                }
            } else if (getTranslationY() < (-this.A) || ((LinearLayoutManager) layoutManager).t() != 0) {
                return false;
            }
            return true;
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return false;
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
        int[] iArr = new int[staggeredGridLayoutManager.f7602d];
        for (int i16 = 0; i16 < staggeredGridLayoutManager.f7602d; i16++) {
            u3 u3Var = staggeredGridLayoutManager.f7603e[i16];
            boolean z17 = u3Var.f7931f.f7609n;
            ArrayList arrayList = u3Var.f7926a;
            iArr[i16] = z17 ? u3Var.h(arrayList.size() - 1, -1, true) : u3Var.h(0, arrayList.size(), true);
        }
        boolean z18 = false;
        for (int i17 : iArr) {
            if (i17 == 0) {
                z18 = true;
            }
        }
        if (z16) {
            if (getTranslationY() <= (-this.A)) {
                return false;
            }
        } else if (getTranslationY() < (-this.A) || !z18) {
            return false;
        }
        return true;
    }

    public boolean G() {
        int translationY;
        int[] iArr = new int[2];
        View view = this.f200111x;
        if (view != null) {
            view.getLocationInWindow(iArr);
            int i16 = iArr[1];
            Rect rect = new Rect();
            translationY = getGlobalVisibleRect(rect) ? rect.bottom - i16 : (int) (getTranslationY() - (-this.A));
        } else {
            translationY = 0;
        }
        return translationY > 0;
    }

    public final void H(s65.q3 q3Var) {
        View viewFindViewById;
        TextView textView;
        f0 f0Var;
        CharSequence charSequence;
        Objects.toString(q3Var);
        setHasBottomMore(false);
        View view = this.f200111x;
        if (view != null && (textView = (TextView) view.findViewById(R.id.ili)) != null) {
            if (q3Var == null || (charSequence = q3Var.f352590c) == null) {
                f0Var = null;
            } else {
                textView.setText(charSequence);
                f0Var = f0.f319900a;
            }
            if (f0Var == null) {
                textView.setText(R.string.gg9);
            }
        }
        View view2 = this.f200111x;
        if (view2 == null || (viewFindViewById = view2.findViewById(R.id.ilg)) == null) {
            return;
        }
        View view3 = this.f200111x;
        TextView textView2 = view3 != null ? (TextView) view3.findViewById(R.id.ili) : null;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout", "noFooterMore", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/view/RefreshLoadMoreLayout", "noFooterMore", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final boolean J(boolean z16) {
        m2.j("MicroMsg.RLMoreLayout", "[onAutoToLoadMore] isSilence=" + z16, null);
        return z16 ? R(2) : R(2);
    }

    public final void L(boolean z16) {
        M(z16, false, null);
    }

    public final void M(boolean z16, boolean z17, l75.a aVar) {
        m2.j("MicroMsg.RLMoreLayout", "[onAutoToRefresh] isSilence=" + z16 + " isHideLoading=" + z17 + ",extInfo=" + aVar, null);
        if (z16) {
            S(2, z17, aVar);
        } else {
            v(2, z17, aVar);
        }
    }

    public final void N(int i16) {
        X(new f4(this, i16));
    }

    public final void O(s65.q3 reason) {
        o.g(reason, "reason");
        X(new h4(reason, this));
    }

    public final void P(int i16) {
        X(new i4(this, i16));
    }

    public final void Q(s65.q3 reason) {
        o.g(reason, "reason");
        X(new e(reason, this));
    }

    public final boolean R(int i16) {
        if (!this.isHasBottomMore) {
            m2.j("MicroMsg.RLMoreLayout", "has't any more", null);
            return false;
        }
        if (this.isLoadingMore) {
            m2.j("MicroMsg.RLMoreLayout", "isLoadingMore...", null);
            return false;
        }
        this.isLoadingMore = true;
        r4 r4Var = new r4(i16, this);
        if (o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            r4Var.invoke();
        } else {
            post(new q4(r4Var));
        }
        return true;
    }

    public final void S(int i16, boolean z16, l75.a aVar) {
        m2.j("MicroMsg.RLMoreLayout", "[onRequestRefresh] isHasTopMore=" + this.isHasTopMore + " isRefreshing=" + this.isRefreshing + " isHideLoading=" + z16 + ", refreshType:" + i16, null);
        if (this.isHasTopMore && !this.isRefreshing) {
            f fVar = new f(this, z16, i16, aVar);
            if (o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
                fVar.invoke();
            } else {
                X(new s4(fVar));
            }
        }
    }

    public final void U(int i16) {
        int i17 = (int) (i16 / 1.5f);
        if (i17 == 0) {
            i17 = i16 > 0 ? 1 : -1;
        }
        this.U = true;
        setTranslationY(getTranslationY() - i17);
        getTranslationY();
        if (getTranslationY() < 0.0f) {
            setTranslationY(0.0f);
        }
    }

    public final void V() {
        m2.j("MicroMsg.RLMoreLayout", "RefreshLoadMoreLayout reset", null);
        this.N = true;
        this.isRefreshing = false;
        this.isLoadingMore = false;
        setHasBottomMore(true);
        this.C = false;
        q2 q2Var = this.forbidVerticalScrollJob;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.forbidVerticalScroll = false;
        setTranslationY(-this.A);
        View view = this.refreshHeader;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/view/RefreshLoadMoreLayout", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f200111x;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/view/RefreshLoadMoreLayout", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.isShowLoadMoreLoading = true;
    }

    public final void W(long j16, di5.a finish) {
        o.g(finish, "finish");
        w4 w4Var = new w4(this, finish);
        this.K = w4Var;
        this.E.postDelayed(w4Var, j16);
    }

    public final void X(final di5.a block) {
        o.g(block, "block");
        if (o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            block.invoke();
        } else {
            this.E.post(new Runnable(block) { // from class: s65.u4

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f352649d;

                {
                    kotlin.jvm.internal.o.g(block, "function");
                    this.f352649d = block;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f352649d.invoke();
                }
            });
        }
    }

    public final o3 getActionCallback() {
        return this.actionCallback;
    }

    public final boolean getCanLoadMore() {
        return this.canLoadMore;
    }

    public final boolean getCanRefresh() {
        return this.canRefresh;
    }

    public final boolean getDEBUG() {
        return false;
    }

    public final float getDamping() {
        return this.damping;
    }

    public final View getEmptyView() {
        return this.emptyView;
    }

    public final boolean getEnableLoadMore() {
        return this.enableLoadMore;
    }

    public final boolean getEnablePullDownHeader() {
        return this.enablePullDownHeader;
    }

    public final boolean getEnableRefresh() {
        return this.enableRefresh;
    }

    public final boolean getForbidVerticalScroll() {
        return this.forbidVerticalScroll;
    }

    public final q2 getForbidVerticalScrollJob() {
        return this.forbidVerticalScrollJob;
    }

    public final int getLimitBottomRequest() {
        return this.limitBottomRequest;
    }

    public final int getLimitTopRequest() {
        return this.limitTopRequest;
    }

    /* renamed from: getLoadMoreFooter, reason: from getter */
    public final View getF200111x() {
        return this.f200111x;
    }

    public final int getParentTranslation() {
        return this.parentTranslation;
    }

    public final View getRefreshHeader() {
        return this.refreshHeader;
    }

    /* renamed from: getRefreshHeaderHeight, reason: from getter */
    public final int getA() {
        return this.A;
    }

    public final int getRefreshTargetY() {
        return this.refreshTargetY;
    }

    public final o3 getReportCallback() {
        return this.reportCallback;
    }

    public final StickTopLoadingLayout getStickTopLoadingLayout() {
        return this.stickTopLoadingLayout;
    }

    public final p3 getTest() {
        return null;
    }

    @Override // com.tencent.mm.view.HeadFooterLayout
    public void h(View target, int i16, int i17, int[] consumed, int i18) {
        o.g(target, "target");
        o.g(consumed, "consumed");
        if (this.U) {
            U(i17);
            consumed[1] = i17;
        }
    }

    @Override // com.tencent.mm.view.HeadFooterLayout
    public void i(RecyclerView recyclerView, HeadFooterLayout parent, int i16, int i17, boolean z16, boolean z17, int[] consumed, int i18, boolean z18) {
        int i19;
        View view;
        View view2;
        Runnable runnable;
        View viewFindViewById;
        View viewFindViewById2;
        o.g(recyclerView, "recyclerView");
        o.g(parent, "parent");
        o.g(consumed, "consumed");
        if (i18 == 0 && (runnable = this.K) != null) {
            this.E.removeCallbacks(runnable);
            View view3 = this.refreshHeader;
            if (view3 != null && (viewFindViewById2 = view3.findViewById(R.id.m6l)) != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout", "onOverScroll", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/HeadFooterLayout;IIZZ[IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/view/RefreshLoadMoreLayout", "onOverScroll", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/HeadFooterLayout;IIZZ[IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view4 = this.refreshHeader;
            if (view4 != null && (viewFindViewById = view4.findViewById(R.id.lr6)) != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout", "onOverScroll", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/HeadFooterLayout;IIZZ[IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/view/RefreshLoadMoreLayout", "onOverScroll", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/HeadFooterLayout;IIZZ[IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view5 = this.refreshHeader;
            if (view5 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(4);
                Collections.reverse(arrayList3);
                ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout", "onOverScroll", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/HeadFooterLayout;IIZZ[IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/view/RefreshLoadMoreLayout", "onOverScroll", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/HeadFooterLayout;IIZZ[IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            this.isHasTopMore = true;
            this.K = null;
        }
        boolean zD = D(false, "onOverScroll");
        boolean zF = f(recyclerView);
        if (this.P && !this.Q && (-this.limitTopRequest) < getTranslationY() && i18 == 0) {
            performHapticFeedback(0, 2);
            this.Q = true;
        }
        if (i18 == 1 && ((zD && !this.isLoadingMore && this.isHasBottomMore) || (zF && !this.isRefreshing))) {
            if (this.enableRefresh && zF && i16 < 0) {
                recyclerView.e1();
                return;
            } else {
                if (this.enableLoadMore && zD && i16 > 0) {
                    recyclerView.e1();
                    return;
                }
                return;
            }
        }
        boolean zF2 = F(this, false, "onOverScroll", 1, null);
        boolean zD2 = D(true, "onOverScroll");
        if (this.enablePullDownHeader && i18 == 0 && z18) {
            if (i16 < 0 || this.U) {
                U(i16);
                consumed[1] = i16;
                HeadFooterLayout.m(this, "[onOverScroll] pullDown", false, 2, null);
                return;
            }
        } else if (this.U) {
            HeadFooterLayout.m(this, "[onOverScroll] isPullDownHeader \uff1a" + this.U, false, 2, null);
            return;
        }
        if (i18 != 0 && zF && this.isRefreshing && i16 < 0) {
            float translationY = getTranslationY();
            int i26 = this.refreshTargetY;
            if (translationY > i26 && i26 != -1) {
                l("[onOverScroll] isFirstItemReachTop  stopScroll", false);
                recyclerView.e1();
                return;
            }
        }
        if ((zF2 && i16 < 0 && this.isHasTopMore) || (zD2 && i16 > 0 && this.isHasBottomMore)) {
            float f16 = i16;
            float f17 = this.damping;
            if (f17 == 0.0f) {
                f17 = 3.0f;
            }
            i19 = (int) (f16 / f17);
        } else {
            i19 = i16;
        }
        if ((z18 && !this.canRefresh && i16 < 0) || (!this.canLoadMore && i16 > 0)) {
            i19 = 0;
        }
        if ((zF2 && i16 < 0) || (zD2 && i16 > 0)) {
            if (zF2 && (view2 = this.refreshHeader) != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout", "onOverScroll", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/HeadFooterLayout;IIZZ[IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/view/RefreshLoadMoreLayout", "onOverScroll", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/HeadFooterLayout;IIZZ[IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (zD2 && this.isShowLoadMoreLoading && (view = this.f200111x) != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view, arrayList5.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout", "onOverScroll", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/HeadFooterLayout;IIZZ[IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/view/RefreshLoadMoreLayout", "onOverScroll", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/HeadFooterLayout;IIZZ[IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        super.i(recyclerView, parent, i16, i19, z16, z17, consumed, i18, z18);
    }

    @Override // com.tencent.mm.view.HeadFooterLayout, android.view.View
    public boolean isNestedScrollingEnabled() {
        return true;
    }

    @Override // com.tencent.mm.view.HeadFooterLayout
    public void k(RecyclerView recyclerView, HeadFooterLayout parent, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(parent, "parent");
        super.k(recyclerView, parent, i16);
        if (this.U) {
            this.U = false;
            recyclerView.e1();
            m2.j("MicroMsg.RLMoreLayout", "animToCollapseHeader", null);
            if (getTranslationY() == 0.0f) {
                return;
            }
            animate().cancel();
            animate().translationY(0.0f).setDuration(240L).setListener(new r3(this)).start();
            return;
        }
        if (i16 != 0) {
            if (F(this, false, "onStopScroll", 1, null)) {
                m2.s("MicroMsg.RLMoreLayout", "[onStopScroll] isAttachRefresh but type=" + i16 + ' ', null);
                return;
            }
            return;
        }
        if (!F(this, false, "onStopScroll", 1, null)) {
            if (D(true, "onStopScroll") && !this.isLoadingMore && this.isHasBottomMore) {
                recyclerView.e1();
                if ((-this.A) - (this.B - this.limitBottomRequest) > getTranslationY()) {
                    R(1);
                    return;
                } else {
                    if ((-this.A) - (this.B - this.limitBottomRequest) < getTranslationY()) {
                        r(this, false, null, null, 7, null);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        boolean z16 = this.isRefreshing;
        if (z16 || !this.isHasTopMore) {
            if (z16) {
                w(this, 1, false, null, 6, null);
                return;
            }
            return;
        }
        recyclerView.e1();
        if ((-this.limitTopRequest) < getTranslationY()) {
            w(this, 1, false, null, 6, null);
        } else if ((-this.limitTopRequest) > getTranslationY()) {
            u(this, null, 1, null);
        }
    }

    @Override // s65.m1
    public void onChanged() {
        c2 adapter = getRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        V();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        if (this.C) {
            return true;
        }
        if (this.forbidVerticalScroll && ev5.getAction() == 2) {
            return true;
        }
        int action = ev5.getAction();
        if (action == 0) {
            this.f200108u = E(false, "onInterceptTouchEvent ACTION_DOWN");
            this.f200109v = D(false, "onInterceptTouchEvent ACTION_DOWN");
            l("[onInterceptTouchEvent] ACTION_DOWN isAttachRefreshAtDown=" + this.f200108u + " isAttachLoadMoreAtDown=" + this.f200109v, false);
        } else if (action == 1 || action == 3) {
            l("[onInterceptTouchEvent] ACTION_UP isAttachRefreshAtDown=" + this.f200108u + " isAttachLoadMoreAtDown=" + this.f200109v, false);
        }
        return super.onInterceptTouchEvent(ev5);
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        c2 adapter;
        if (i17 <= 0 || (adapter = getRecyclerView().getAdapter()) == null) {
            return;
        }
        adapter.notifyItemRangeChanged(i16, i17);
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        if (i17 > 0) {
            c2 adapter = getRecyclerView().getAdapter();
            if (adapter != null) {
                adapter.notifyItemRangeInserted(i16, i17);
            }
            getRecyclerView().post(new l4(this, i17));
        }
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
        c2 adapter;
        if (i18 <= 0 || (adapter = getRecyclerView().getAdapter()) == null) {
            return;
        }
        adapter.notifyItemMoved(i16, i17);
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        c2 adapter;
        if (i17 <= 0 || (adapter = getRecyclerView().getAdapter()) == null) {
            return;
        }
        adapter.notifyItemRangeRemoved(i16, i17);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (z16 && this.N) {
            setTranslationY(-this.A);
            this.N = false;
        }
    }

    @Override // com.tencent.mm.view.HeadFooterLayout, android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int measuredHeight;
        super.onMeasure(i16, i17);
        View view = this.refreshHeader;
        int measuredHeight2 = 0;
        if (view != null) {
            o.d(view);
            measuredHeight = view.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        this.A = measuredHeight;
        View view2 = this.f200111x;
        if (view2 != null) {
            o.d(view2);
            measuredHeight2 = view2.getMeasuredHeight();
        }
        this.B = measuredHeight2;
        if (-1 == this.limitTopRequest) {
            this.limitTopRequest = (int) (this.A * 0.15f);
        }
        if (-1 == this.limitBottomRequest) {
            this.limitBottomRequest = (int) (measuredHeight2 * 0.15f);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float f16, float f17, boolean z16) {
        o.g(target, "target");
        return super.onNestedFling(target, f16, f17, z16);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View target, float f16, float f17) {
        o.g(target, "target");
        return super.onNestedPreFling(target, f16, f17);
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(s65.q3 reason) {
        o.g(reason, "reason");
        O(reason);
    }

    public void onPreFinishLoadMoreSmooth(s65.q3 reason) {
        o.g(reason, "reason");
        X(new p4(reason, this));
    }

    public void onPreFinishRefresh(s65.q3 reason) {
        o.g(reason, "reason");
        Q(reason);
    }

    public void q(boolean z16, l onUpdate, di5.a callback) {
        o.g(onUpdate, "onUpdate");
        o.g(callback, "callback");
        Rect rect = new Rect(0, 0, 0, 0);
        View view = this.f200111x;
        if (view != null) {
            view.getGlobalVisibleRect(rect);
        }
        e0 e0Var = new e0();
        float translationY = getTranslationY() + rect.height();
        e0Var.f292774d = translationY;
        int i16 = this.A;
        if (translationY >= (-i16)) {
            e0Var.f292774d = -i16;
        }
        animate().cancel();
        animate().translationY(e0Var.f292774d).setDuration(z16 ? 240L : 0L).setUpdateListener(new s65.u3(onUpdate, this)).setListener(new v3(this, e0Var, callback)).start();
    }

    public final void setActionCallback(o3 o3Var) {
        this.actionCallback = o3Var;
    }

    public final void setCanLoadMore(boolean z16) {
        this.canLoadMore = z16;
    }

    public final void setCanRefresh(boolean z16) {
        this.canRefresh = z16;
    }

    public final void setDamping(float f16) {
        this.damping = f16;
    }

    public final void setEmptyView(View view) {
        this.emptyView = view;
    }

    public final void setEnableLoadMore(boolean z16) {
        View view;
        this.enableLoadMore = z16;
        if (!z16 && (view = this.f200111x) != null) {
            o.d(view);
            n(view, false);
            this.f200111x = null;
            float translationY = getTranslationY();
            int i16 = this.A;
            if (translationY > i16) {
                setTranslationY(i16);
            }
            m2.j("MicroMsg.RLMoreLayout", "set enableLoadMore false and remove footer hash=" + hashCode() + ", " + getTranslationY() + ", " + this.A, null);
        }
        m2.j("MicroMsg.RLMoreLayout", "set enableLoadMore " + z16 + ", hash=" + hashCode(), null);
    }

    public final void setEnablePullDownHeader(boolean z16) {
        this.enablePullDownHeader = z16;
    }

    public final void setEnableRefresh(boolean z16) {
        View view;
        this.enableRefresh = z16;
        if (!z16 && (view = this.refreshHeader) != null) {
            o.d(view);
            o(view, false);
            this.refreshHeader = null;
            if (getTranslationY() <= 0 - this.A) {
                setTranslationY(getTranslationY() + this.A);
            }
            m2.j("MicroMsg.RLMoreLayout", "set enableRefresh false and remove header, " + getTranslationY() + ", " + this.A + " hash=" + hashCode(), null);
        }
        m2.j("MicroMsg.RLMoreLayout", "set enableRefresh " + z16 + " hash=" + hashCode(), null);
    }

    public final void setForbidVerticalScroll(boolean z16) {
        this.forbidVerticalScroll = z16;
    }

    public final void setForbidVerticalScrollJob(q2 q2Var) {
        this.forbidVerticalScrollJob = q2Var;
    }

    public final void setHasBottomMore(boolean z16) {
        if (z16) {
            if (this.N) {
                z();
            } else {
                r(this, false, null, new d4(this), 3, null);
            }
        }
        this.isHasBottomMore = z16;
    }

    public final void setHasTopMore(boolean z16) {
        this.isHasTopMore = z16;
    }

    public final void setLimitBottomRequest(int i16) {
        this.limitBottomRequest = i16;
    }

    public final void setLimitTopRequest(int i16) {
        this.limitTopRequest = i16;
    }

    public final void setLoadMoreFooter(View footer) {
        o.g(footer, "footer");
        View view = this.f200111x;
        if (view != null) {
            n(view, true);
        }
        a(footer, true);
        this.f200111x = footer;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(footer, arrayList.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout", "setLoadMoreFooter", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        footer.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(footer, "com/tencent/mm/view/RefreshLoadMoreLayout", "setLoadMoreFooter", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void setLoadingMore(boolean z16) {
        this.isLoadingMore = z16;
    }

    public final void setParentTranslation(int i16) {
        this.parentTranslation = i16;
    }

    public final void setRefreshHeader(View view) {
        this.refreshHeader = view;
    }

    public final void setRefreshHeaderView(View header) {
        o.g(header, "header");
        this.N = true;
        View view = this.refreshHeader;
        if (view != null) {
            o(view, true);
        }
        b(header, true);
        setEnableRefresh(true);
        this.refreshHeader = header;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(header, arrayList.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout", "setRefreshHeaderView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        header.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(header, "com/tencent/mm/view/RefreshLoadMoreLayout", "setRefreshHeaderView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void setRefreshTargetY(int i16) {
        this.refreshTargetY = i16;
    }

    public final void setRefreshing(boolean z16) {
        this.isRefreshing = z16;
    }

    public final void setRefreshingState(boolean z16) {
        this.isRefreshing = z16;
    }

    public final void setReportCallback(o3 o3Var) {
        this.reportCallback = o3Var;
    }

    public final void setShowLoadMoreLoading(boolean z16) {
        this.isShowLoadMoreLoading = z16;
    }

    public final void setStickTopLoadingLayout(StickTopLoadingLayout stickTopLoadingLayout) {
        this.stickTopLoadingLayout = stickTopLoadingLayout;
    }

    public final void setTest(p3 p3Var) {
    }

    @Override // com.tencent.mm.view.HeadFooterLayout, android.view.View
    public void setTranslationY(float f16) {
        super.setTranslationY(f16);
        StickTopLoadingLayout stickTopLoadingLayout = this.stickTopLoadingLayout;
        if (stickTopLoadingLayout != null) {
            stickTopLoadingLayout.a(getA() - Math.abs(f16));
        }
    }

    public final void t(di5.a callback) {
        o.g(callback, "callback");
        float f16 = -this.A;
        if (F(this, false, "onInterceptTouchEvent animToFinishRefresh", 1, null)) {
            animate().cancel();
            animate().translationY(f16).setDuration(240L).setUpdateListener(new c(this)).setListener(new x3(this, f16, callback)).start();
        } else {
            callback.invoke();
            this.Q = false;
        }
    }

    public final void v(int i16, boolean z16, l75.a aVar) {
        int i17;
        int i18 = this.refreshTargetY;
        float f16 = i18 == -1 ? 0.0f : (this.stickTopLoadingLayout == null || (i17 = this.A) == 0) ? i18 : -i17;
        S(i16, z16, aVar);
        animate().cancel();
        animate().translationY(f16).setDuration(240L).setListener(new y3(this, f16)).start();
    }

    public final void x() {
        if (this.f200111x != null) {
            float translationY = getTranslationY() - r0.getHeight();
            animate().cancel();
            animate().translationY(translationY).setDuration(240L).setListener(new z3(this)).start();
        }
    }

    public final void y(boolean z16) {
        if (G()) {
            post(new c4(this, z16));
        }
    }

    public final void z() {
        View viewFindViewById;
        TextView textView;
        View view = this.f200111x;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout", "doAfterLoadMoreAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/view/RefreshLoadMoreLayout", "doAfterLoadMoreAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f200111x;
        if (view2 != null && (textView = (TextView) view2.findViewById(R.id.ili)) != null) {
            textView.setText(R.string.vx);
        }
        View view3 = this.f200111x;
        if (view3 == null || (viewFindViewById = view3.findViewById(R.id.ilg)) == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout", "doAfterLoadMoreAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/view/RefreshLoadMoreLayout", "doAfterLoadMoreAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        c2 adapter;
        if (i17 <= 0 || (adapter = getRecyclerView().getAdapter()) == null) {
            return;
        }
        adapter.notifyItemRangeChanged(i16, i17, obj);
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u00106\u001a\u000205\u0012\b\u00108\u001a\u0004\u0018\u000107\u00a2\u0006\u0004\b9\u0010:B#\b\u0016\u0012\u0006\u00106\u001a\u000205\u0012\b\u00108\u001a\u0004\u0018\u000107\u0012\u0006\u0010;\u001a\u00020)\u00a2\u0006\u0004\b9\u0010<R\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010$\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\n\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000eR\"\u0010(\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010\n\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u000eR\"\u00100\u001a\u00020)8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00104\u001a\u00020)8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b1\u0010+\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/\u00a8\u0006="}, d2 = {"Lcom/tencent/mm/view/RefreshLoadMoreLayout$StickTopLoadingLayout;", "Landroid/widget/LinearLayout;", "Lcom/tencent/mm/ui/widget/MMProcessBar;", "d", "Lcom/tencent/mm/ui/widget/MMProcessBar;", "getProgressBar", "()Lcom/tencent/mm/ui/widget/MMProcessBar;", "progressBar", "", "e", "F", "getTopLoadingOffsetLimit", "()F", "setTopLoadingOffsetLimit", "(F)V", "topLoadingOffsetLimit", "Ls65/o3;", "g", "Ls65/o3;", "getActionCallback", "()Ls65/o3;", "setActionCallback", "(Ls65/o3;)V", "actionCallback", "Lkotlin/Function1;", "Loh5/f0;", "h", "Ldi5/l;", "getOnScrollCallback", "()Ldi5/l;", "setOnScrollCallback", "(Ldi5/l;)V", "onScrollCallback", "i", "getOffsetExtra", "setOffsetExtra", "offsetExtra", "m", "getHintHeight", "setHintHeight", "hintHeight", "", "n", "I", "getProgressBarPaddingBottom", "()I", "setProgressBarPaddingBottom", "(I)V", "progressBarPaddingBottom", "o", "getAlphaOffset", "setAlphaOffset", "alphaOffset", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
    public static final class StickTopLoadingLayout extends LinearLayout {

        /* renamed from: d, reason: from kotlin metadata */
        public final MMProcessBar progressBar;

        /* renamed from: e, reason: from kotlin metadata */
        public float topLoadingOffsetLimit;

        /* renamed from: f */
        public boolean f200118f;

        /* renamed from: g, reason: from kotlin metadata */
        public o3 actionCallback;

        /* renamed from: h, reason: from kotlin metadata */
        public l onScrollCallback;

        /* renamed from: i, reason: from kotlin metadata */
        public float offsetExtra;

        /* renamed from: m, reason: from kotlin metadata */
        public float hintHeight;

        /* renamed from: n, reason: from kotlin metadata */
        public int progressBarPaddingBottom;

        /* renamed from: o, reason: from kotlin metadata */
        public int alphaOffset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StickTopLoadingLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            o.g(context, "context");
            MMProcessBar mMProcessBar = new MMProcessBar(getContext());
            this.progressBar = mMProcessBar;
            this.topLoadingOffsetLimit = getContext().getResources().getDimension(R.dimen.dn);
            this.onScrollCallback = b.f200177d;
            setOrientation(1);
            setGravity(1);
            int dimension = (int) getResources().getDimension(R.dimen.cs);
            mMProcessBar.setBackgroundResource(R.drawable.avk);
            addView(mMProcessBar, new LinearLayout.LayoutParams(dimension, dimension));
            b();
            setVisibility(0);
        }

        public final void a(float f16) {
            if (this.f200118f) {
                return;
            }
            float f17 = f16 - this.alphaOffset;
            float f18 = this.topLoadingOffsetLimit;
            float f19 = (f17 >= f18 ? f18 : f17) + this.offsetExtra;
            MMProcessBar mMProcessBar = this.progressBar;
            mMProcessBar.setAlpha(f19 / f18);
            mMProcessBar.setVisibility(0);
            mMProcessBar.b(f17 / 6000.0f);
            if (f16 <= 0.0f) {
                mMProcessBar.setVisibility(4);
                mMProcessBar.e();
            }
            setTranslationY(f19 - this.progressBarPaddingBottom);
            this.onScrollCallback.invoke(Float.valueOf(getTranslationY()));
        }

        public final void b() {
            MMProcessBar mMProcessBar = this.progressBar;
            mMProcessBar.setAlpha(1.0f);
            mMProcessBar.setVisibility(4);
            mMProcessBar.e();
            this.onScrollCallback.invoke(Float.valueOf(this.hintHeight));
            setTranslationY(0.0f);
        }

        public final o3 getActionCallback() {
            return this.actionCallback;
        }

        public final int getAlphaOffset() {
            return this.alphaOffset;
        }

        public final float getHintHeight() {
            return this.hintHeight;
        }

        public final float getOffsetExtra() {
            return this.offsetExtra;
        }

        public final l getOnScrollCallback() {
            return this.onScrollCallback;
        }

        public final MMProcessBar getProgressBar() {
            return this.progressBar;
        }

        public final int getProgressBarPaddingBottom() {
            return this.progressBarPaddingBottom;
        }

        public final float getTopLoadingOffsetLimit() {
            return this.topLoadingOffsetLimit;
        }

        public final void setActionCallback(o3 o3Var) {
            this.actionCallback = o3Var;
        }

        public final void setAlphaOffset(int i16) {
            this.alphaOffset = i16;
        }

        public final void setHintHeight(float f16) {
            this.hintHeight = f16;
        }

        public final void setOffsetExtra(float f16) {
            this.offsetExtra = f16;
        }

        public final void setOnScrollCallback(l lVar) {
            o.g(lVar, "<set-?>");
            this.onScrollCallback = lVar;
        }

        public final void setProgressBarPaddingBottom(int i16) {
            this.progressBarPaddingBottom = i16;
        }

        public final void setTopLoadingOffsetLimit(float f16) {
            this.topLoadingOffsetLimit = f16;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StickTopLoadingLayout(Context context, AttributeSet attributeSet, int i16) {
            super(context, attributeSet, i16);
            o.g(context, "context");
            MMProcessBar mMProcessBar = new MMProcessBar(getContext());
            this.progressBar = mMProcessBar;
            this.topLoadingOffsetLimit = getContext().getResources().getDimension(R.dimen.dn);
            this.onScrollCallback = b.f200177d;
            setOrientation(1);
            setGravity(1);
            int dimension = (int) getResources().getDimension(R.dimen.cs);
            mMProcessBar.setBackgroundResource(R.drawable.avk);
            addView(mMProcessBar, new LinearLayout.LayoutParams(dimension, dimension));
            b();
            setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshLoadMoreLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(attrs, "attrs");
        this.limitTopRequest = -1;
        this.limitBottomRequest = -1;
        this.E = new q3(Looper.getMainLooper());
        this.refreshTargetY = -1;
        this.isHasBottomMore = true;
        this.isHasTopMore = true;
        this.N = true;
        this.P = true;
        this.isShowLoadMoreLoading = true;
        this.canRefresh = true;
        this.canLoadMore = true;
        this.enableRefresh = true;
        this.enableLoadMore = true;
        B(attrs);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshLoadMoreLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(attrs, "attrs");
        this.limitTopRequest = -1;
        this.limitBottomRequest = -1;
        this.E = new q3(Looper.getMainLooper());
        this.refreshTargetY = -1;
        this.isHasBottomMore = true;
        this.isHasTopMore = true;
        this.N = true;
        this.P = true;
        this.isShowLoadMoreLoading = true;
        this.canRefresh = true;
        this.canLoadMore = true;
        this.enableRefresh = true;
        this.enableLoadMore = true;
        B(attrs);
    }
}
