package px1;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AbsListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetSnsTimelineReportParamsEvent;
import com.tencent.mm.autogen.events.SnsSessionChangeEvent;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import dl.sg;
import dl.sw;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import jy1.q;
import lq1.v;
import rd5.t0;
import ux1.o;
import wq4.xv5;
import wq4.yx5;

/* loaded from: classes14.dex */
public final class f {
    public int A;
    public WeakReference B;
    public boolean C;
    public int D;
    public long E;
    public long F;
    public String G;
    public int H;
    public int I;

    /* renamed from: J */
    public int f331643J;
    public int K;
    public WindowManager L;

    /* renamed from: a */
    public int f331644a;

    /* renamed from: b */
    public final int f331645b;

    /* renamed from: c */
    public final int f331646c;

    /* renamed from: d */
    public boolean f331647d;

    /* renamed from: e */
    public final Map f331648e;

    /* renamed from: f */
    public final Map f331649f;

    /* renamed from: g */
    public yx5 f331650g;

    /* renamed from: h */
    public long f331651h;

    /* renamed from: i */
    public Set f331652i;

    /* renamed from: j */
    public final Map f331653j;

    /* renamed from: k */
    public n f331654k;

    /* renamed from: l */
    public m f331655l;

    /* renamed from: m */
    public final qx1.c f331656m;

    /* renamed from: n */
    public final String f331657n;

    /* renamed from: o */
    public final String f331658o;

    /* renamed from: p */
    public int f331659p;

    /* renamed from: q */
    public final String f331660q;

    /* renamed from: r */
    public boolean f331661r;

    /* renamed from: s */
    public String f331662s;

    /* renamed from: t */
    public boolean f331663t;

    /* renamed from: u */
    public boolean f331664u;

    /* renamed from: v */
    public boolean f331665v;

    /* renamed from: w */
    public boolean f331666w;

    /* renamed from: x */
    public WeakReference f331667x;

    /* renamed from: y */
    public int f331668y;

    /* renamed from: z */
    public int f331669z;

    public f(int i16, String str, String str2) {
        this.f331644a = 0;
        this.f331647d = false;
        this.f331649f = new ConcurrentHashMap();
        this.f331651h = 0L;
        this.f331652i = new HashSet();
        this.f331653j = new ConcurrentHashMap();
        this.f331660q = "";
        this.f331661r = false;
        this.f331662s = "";
        this.f331663t = false;
        this.f331664u = false;
        this.f331665v = false;
        this.f331666w = false;
        this.f331667x = null;
        this.f331668y = -1;
        this.f331669z = 0;
        this.A = 0;
        this.B = null;
        this.C = true;
        this.D = -1;
        this.E = 0L;
        this.F = -1L;
        this.G = "";
        this.H = -1;
        this.I = -1;
        this.f331643J = 0;
        this.K = 0;
        this.L = null;
        this.f331656m = qx1.a.a(i16);
        this.f331645b = ViewConfiguration.get(a3.f181960a).getScaledTouchSlop();
        this.f331648e = new ConcurrentHashMap();
        this.f331646c = i16;
        this.f331657n = str;
        this.f331658o = str2;
        this.f331659p = -1;
    }

    public static void f(f fVar) {
        h hVar;
        yx5 yx5Var;
        if (fVar.f331650g == null) {
            return;
        }
        Map map = fVar.f331648e;
        boolean z16 = map != null && ((ConcurrentHashMap) map).isEmpty();
        fVar.e();
        if (z16) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            fVar.j();
            m2.j("HABBYGE-MALI.FeedMonitor", "getSnsFeedParams: cost=%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fVar.f331648e;
        if (!concurrentHashMap.isEmpty()) {
            m2.j("HABBYGE-MALI.FeedMonitor", "_moveMonitoringFeed2ReadyReport", null);
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                if (entry != null && (hVar = (h) entry.getValue()) != null && (yx5Var = fVar.f331650g) != null) {
                    yx5Var.f415605h.add(hVar.f331673a);
                }
            }
            concurrentHashMap.clear();
        }
        yx5 yx5Var2 = fVar.f331650g;
        fVar.f331650g = null;
        ((t0) t0.f344539d).h(new c(fVar, yx5Var2), "_reportTimeline");
    }

    public final void a(ViewGroup viewGroup, int i16, int i17) {
        if (this.f331654k == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        n nVar = this.f331654k;
        if (nVar.f331702c <= 0) {
            nVar.f331702c = jCurrentTimeMillis;
        }
        if ((this.E <= ((long) (this.K / 2))) || this.f331644a == 0) {
            b(viewGroup, i16, i17, jCurrentTimeMillis);
            return;
        }
        if (this.f331646c == 0 && this.f331659p != -1) {
            b(viewGroup, i16, i17, jCurrentTimeMillis);
            return;
        }
        long j16 = nVar.f331700a;
        if (j16 > 0) {
            yx5 yx5Var = this.f331650g;
            if (yx5Var != null) {
                yx5Var.f415603f += jCurrentTimeMillis - j16;
            }
            nVar.f331700a = 0L;
            g(viewGroup, i16, i17, jCurrentTimeMillis, false);
        }
        n nVar2 = this.f331654k;
        if (nVar2.f331701b <= 0) {
            nVar2.f331701b = jCurrentTimeMillis;
        }
    }

    public final void b(ViewGroup viewGroup, int i16, int i17, long j16) {
        n nVar = this.f331654k;
        if (nVar.f331700a <= 0) {
            nVar.f331700a = j16;
            m mVar = this.f331655l;
            if (mVar != null) {
                mVar.f331699a = j16;
                if (this.f331646c != 0 || this.f331665v || !this.f331666w) {
                    g(viewGroup, i16, i17, j16, true);
                }
            }
        } else {
            g(viewGroup, i16, i17, j16, true);
        }
        n nVar2 = this.f331654k;
        long j17 = nVar2.f331701b;
        if (j17 > 0) {
            yx5 yx5Var = this.f331650g;
            if (yx5Var != null) {
                yx5Var.f415604g += j16 - j17;
            }
            nVar2.f331701b = 0L;
        }
    }

    public final h65.b c(View view, int i16) {
        qx1.c cVar = this.f331656m;
        String strE = cVar.e(view, i16);
        if (TextUtils.isEmpty(strE)) {
            return null;
        }
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        PInt pInt3 = new PInt();
        cVar.b(view, pInt3);
        cVar.g(view, pInt, pInt2, i16);
        int i17 = this.f331646c;
        int iMax = (i17 != 0 || this.C) ? Math.max(view.getMeasuredHeight(), view.getHeight()) : view.getHeight();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        h65.b bVarC = h65.j.c(Integer.valueOf(Math.min(iArr[1], (int) view.getY())), Integer.valueOf(iMax));
        int iIntValue = ((Integer) bVarC.a(0)).intValue();
        int iIntValue2 = ((Integer) bVarC.a(1)).intValue();
        h hVar = new h();
        xv5 xv5Var = new xv5();
        hVar.f331673a = xv5Var;
        xv5Var.f414667d = strE;
        xv5Var.f414684x = pInt.value;
        xv5Var.f414683w = pInt2.value;
        String strA = cVar.a(view, i16);
        xv5 xv5Var2 = hVar.f331673a;
        if (strA == null) {
            strA = "";
        }
        xv5Var2.f414685y = strA;
        hVar.f331682j = strA;
        String strF = cVar.f(view, i16);
        xv5 xv5Var3 = hVar.f331673a;
        xv5Var3.A = strF != null ? strF : "";
        xv5Var3.f414686z = cVar.c(view, i16);
        xv5 xv5Var4 = hVar.f331673a;
        xv5Var4.f414668e = iIntValue;
        xv5Var4.f414669f = iIntValue2;
        int i18 = this.K;
        xv5Var4.f414670g = i18;
        xv5Var4.f414671h = i18 - this.f331643J;
        xv5Var4.f414672i = this.I;
        int i19 = this.H;
        if (i19 <= 0) {
            i19 = 144;
        }
        xv5Var4.f414673m = i19;
        xv5Var4.f414674n = this.f331644a;
        xv5Var4.f414675o = this.A;
        Object tag = view.getTag(R.id.n8a);
        int iIntValue3 = tag instanceof Integer ? ((Integer) tag).intValue() + 1 : 0;
        xv5 xv5Var5 = hVar.f331673a;
        xv5Var5.B = iIntValue3;
        xv5Var5.C = pInt3.value;
        hVar.f331674b = i16;
        return h65.j.c(hVar, Boolean.valueOf(hVar.a(i17)));
    }

    public final void d(ViewGroup viewGroup, int i16, int i17) {
        View childAt;
        String strE;
        xv5 xv5Var;
        boolean z16 = true;
        if (this.f331644a == 0) {
            this.E = 0L;
        } else {
            if (viewGroup instanceof AbsListView) {
                childAt = viewGroup.getChildAt(i17 - 1);
                if (childAt == null) {
                    childAt = viewGroup.getChildAt(((AbsListView) viewGroup).getLastVisiblePosition());
                }
            } else if (viewGroup instanceof RecyclerView) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ((RecyclerView) viewGroup).getLayoutManager();
                if (linearLayoutManager != null) {
                    View viewFindViewByPosition = linearLayoutManager.findViewByPosition(linearLayoutManager.y());
                    if (viewFindViewByPosition == null) {
                        childAt = viewGroup.getChildAt(linearLayoutManager.y());
                        if (childAt == null) {
                            childAt = viewGroup.getChildAt(i17 - 1);
                        }
                    } else {
                        childAt = viewFindViewByPosition;
                    }
                } else {
                    childAt = viewGroup.getChildAt(i17 - 1);
                }
            } else {
                childAt = null;
            }
            if (childAt != null) {
                if (this.C) {
                    strE = (String) ((ConcurrentHashMap) this.f331653j).get(Integer.valueOf(childAt.hashCode()));
                    if (strE == null && (xv5Var = i(childAt).f331673a) != null) {
                        strE = xv5Var.f414667d;
                    }
                } else {
                    strE = this.f331656m.e(childAt, i17 - 1);
                }
                if (strE != null) {
                    if (strE.equals(this.G)) {
                        int[] iArr = new int[2];
                        childAt.getLocationOnScreen(iArr);
                        int i18 = iArr[1];
                        int iAbs = Math.abs(i18 - this.D);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j16 = jCurrentTimeMillis - this.F;
                        if (j16 <= 0 || iAbs <= this.f331645b) {
                            z16 = false;
                        } else {
                            this.E = (iAbs * 1000) / j16;
                            this.D = i18;
                            this.F = jCurrentTimeMillis;
                        }
                    } else {
                        int[] iArr2 = new int[2];
                        childAt.getLocationOnScreen(iArr2);
                        this.D = iArr2[1];
                        this.F = System.currentTimeMillis();
                        this.G = strE;
                    }
                }
            }
        }
        if (z16) {
            a(viewGroup, i16, i17);
        }
    }

    public final void e() {
        ViewGroup viewGroup;
        if (this.f331654k == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        n nVar = this.f331654k;
        long j16 = nVar.f331700a;
        if (j16 > 0) {
            yx5 yx5Var = this.f331650g;
            if (yx5Var != null) {
                yx5Var.f415603f += jCurrentTimeMillis - j16;
            }
            nVar.f331700a = 0L;
            WeakReference weakReference = this.f331667x;
            if (weakReference != null && (viewGroup = (ViewGroup) weakReference.get()) != null) {
                g(viewGroup, this.f331668y, this.f331669z, jCurrentTimeMillis, false);
            }
        }
        long j17 = this.f331654k.f331701b;
        if (j17 > 0) {
            yx5 yx5Var2 = this.f331650g;
            if (yx5Var2 != null) {
                yx5Var2.f415604g += jCurrentTimeMillis - j17;
            } else {
                m2.e("HABBYGE-MALI.FeedMonitor", "_stopComputeTimelineSliceTime mSnsTimeline is NULL 2", null);
            }
            this.f331654k.f331701b = 0L;
        }
        n nVar2 = this.f331654k;
        long j18 = nVar2.f331702c;
        if (j18 > 0) {
            yx5 yx5Var3 = this.f331650g;
            if (yx5Var3 != null && this.f331646c != 0) {
                yx5Var3.f415602e += jCurrentTimeMillis - j18;
            }
            nVar2.f331702c = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(android.view.ViewGroup r20, int r21, int r22, long r23, boolean r25) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: px1.f.g(android.view.ViewGroup, int, int, long, boolean):void");
    }

    public final h65.b h(ViewGroup viewGroup, int i16, int i17, boolean z16) {
        LinearLayoutManager linearLayoutManager;
        int i18;
        View childAt;
        h65.b bVarC;
        String str;
        HashMap map = new HashMap();
        RecyclerView recyclerView = viewGroup instanceof RecyclerView ? (RecyclerView) viewGroup : null;
        int i19 = 0;
        boolean z17 = false;
        for (int i26 = i17 - 1; i26 >= 0; i26--) {
            if (recyclerView == null) {
                childAt = viewGroup.getChildAt(i26);
                i18 = i26;
            } else {
                WeakReference weakReference = this.B;
                if (weakReference == null || (linearLayoutManager = (LinearLayoutManager) weakReference.get()) == null) {
                    linearLayoutManager = (LinearLayoutManager) ((RecyclerView) viewGroup).getLayoutManager();
                    if (linearLayoutManager == null) {
                        z17 = true;
                    } else {
                        this.B = new WeakReference(linearLayoutManager);
                    }
                }
                int i27 = i16 + i26;
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(i27);
                if (viewFindViewByPosition == null && (viewFindViewByPosition = viewGroup.getChildAt(i26)) == null) {
                    viewFindViewByPosition = viewGroup.getChildAt(i27);
                }
                i18 = i27;
                childAt = viewFindViewByPosition;
                z17 = true;
            }
            if (childAt != null) {
                if (z16) {
                    Boolean boolValueOf = Boolean.valueOf(z17);
                    h hVarI = i(childAt);
                    if (!boolValueOf.booleanValue()) {
                        int height = childAt.getHeight();
                        int[] iArr = new int[2];
                        childAt.getLocationOnScreen(iArr);
                        int iMin = Math.min(iArr[1], (int) childAt.getY());
                        xv5 xv5Var = hVarI.f331673a;
                        xv5Var.f414668e = iMin;
                        xv5Var.f414669f = height;
                    } else if (hVarI.f331673a != null) {
                        int[] iArr2 = new int[2];
                        childAt.getLocationOnScreen(iArr2);
                        hVarI.f331673a.f414668e = iArr2[1];
                    }
                    xv5 xv5Var2 = hVarI.f331673a;
                    if (xv5Var2 != null && (str = xv5Var2.f414667d) != null && !str.isEmpty()) {
                        ((ConcurrentHashMap) this.f331653j).put(Integer.valueOf(childAt.hashCode()), hVarI.f331673a.f414667d);
                    }
                    bVarC = h65.j.c(hVarI, Boolean.valueOf(hVarI.a(this.f331646c)));
                } else {
                    bVarC = c(childAt, i18);
                }
                if (bVarC != null) {
                    boolean zBooleanValue = ((Boolean) bVarC.a(1)).booleanValue();
                    map.put((h) bVarC.a(0), Boolean.valueOf(zBooleanValue));
                    if (zBooleanValue) {
                        i19++;
                    }
                }
            }
        }
        return h65.j.c(map, Integer.valueOf(i19));
    }

    public final h i(View view) {
        h hVar = new h();
        hVar.f331673a = new xv5();
        if (view == null) {
            return hVar;
        }
        Map mapIa = ((kq1.a) ((v) n0.c(v.class))).Ia(view);
        try {
            if (mapIa instanceof Map) {
                String str = (String) mapIa.get("sns_feed_id");
                if (TextUtils.isEmpty(str)) {
                    return hVar;
                }
                xv5 xv5Var = hVar.f331673a;
                xv5Var.f414667d = str;
                xv5Var.f414685y = mapIa.containsKey("sns_feed_username") ? (String) mapIa.get("sns_feed_username") : "";
                hVar.f331682j = mapIa.containsKey("sns_feed_share_name") ? (String) mapIa.get("sns_feed_share_name") : "";
                hVar.f331673a.A = mapIa.containsKey("sns_nick_name") ? (String) mapIa.get("sns_nick_name") : "";
                hVar.f331673a.f414686z = (mapIa.containsKey("sns_feed_is_ad") ? ((Integer) mapIa.get("sns_feed_is_ad")).intValue() : 0) == 1;
                hVar.f331673a.f414671h = mapIa.containsKey("sns_feed_virtual_key_height") ? ((Integer) mapIa.get("sns_feed_virtual_key_height")).intValue() : 0;
                hVar.f331673a.f414672i = mapIa.containsKey("sns_feed_status_bar_height") ? ((Integer) mapIa.get("sns_feed_status_bar_height")).intValue() : this.I;
                hVar.f331673a.f414673m = mapIa.containsKey("sns_feed_action_bar_height") ? ((Integer) mapIa.get("sns_feed_action_bar_height")).intValue() : this.H;
                hVar.f331674b = mapIa.containsKey("sns_feed_position") ? ((Integer) mapIa.get("sns_feed_position")).intValue() : 0;
                hVar.f331673a.f414684x = mapIa.containsKey("sns_feed_like_count") ? ((Integer) mapIa.get("sns_feed_like_count")).intValue() : 0;
                hVar.f331673a.f414683w = mapIa.containsKey("sns_feed_comment_count") ? ((Integer) mapIa.get("sns_feed_comment_count")).intValue() : 0;
                hVar.f331673a.f414670g = mapIa.containsKey("sns_feed_screen_height") ? ((Integer) mapIa.get("sns_feed_screen_height")).intValue() : this.K;
                hVar.f331673a.f414669f = Math.max(view.getMeasuredHeight(), view.getHeight());
                xv5 xv5Var2 = hVar.f331673a;
                xv5Var2.f414674n = this.f331644a;
                xv5Var2.f414675o = this.A;
                xv5Var2.B = hVar.f331674b + 1;
                xv5Var2.C = mapIa.containsKey("sns_feed_type") ? ((Integer) mapIa.get("sns_feed_type")).intValue() : 0;
                hVar.f331673a.D = mapIa.containsKey("sns_is_live") ? ((Integer) mapIa.get("sns_is_live")).intValue() : 0;
                hVar.f331673a.f414666J = mapIa.containsKey("sns_is_ws") ? ((Integer) mapIa.get("sns_is_ws")).intValue() : 0;
                hVar.f331673a.K = mapIa.containsKey("sns_is_ws_block") ? ((Integer) mapIa.get("sns_is_ws_block")).intValue() : 0;
                hVar.f331673a.L = ((Integer) mapIa.get("sns_feed_tail_type")).intValue();
                hVar.f331673a.M = mapIa.containsKey("sns_emo_cmt_cnt") ? ((Integer) mapIa.get("sns_emo_cmt_cnt")).intValue() : 0;
                hVar.f331673a.N = mapIa.containsKey("sns_img_cmt_cnt") ? ((Integer) mapIa.get("sns_img_cmt_cnt")).intValue() : 0;
            }
            return hVar;
        } catch (Exception unused) {
            m2.e("HABBYGE-MALI.FeedMonitor", "new snsUI get amoeba sdk  params err", null);
            return hVar;
        }
    }

    public final void j() {
        if (this.f331646c != 0 || this.f331650g == null) {
            return;
        }
        GetSnsTimelineReportParamsEvent getSnsTimelineReportParamsEvent = new GetSnsTimelineReportParamsEvent();
        Map map = this.f331648e;
        if (map != null) {
            boolean z16 = this.f331647d;
            sg sgVar = getSnsTimelineReportParamsEvent.f51763g;
            sgVar.f214089a = z16;
            sgVar.f214091c = this.f331660q;
            sgVar.f214092d = new LinkedList(((ConcurrentHashMap) map).keySet());
            sgVar.f214090b = this.f331650g.f415601d;
        }
        getSnsTimelineReportParamsEvent.e();
    }

    public final void k(Activity activity) {
        Display defaultDisplay;
        try {
            if (this.L == null) {
                this.L = (WindowManager) a3.f181960a.getSystemService("window");
            }
            defaultDisplay = this.L.getDefaultDisplay();
        } catch (Exception unused) {
            if (activity == null) {
                return;
            } else {
                defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            }
        }
        Point point = new Point();
        defaultDisplay.getSize(point);
        Point point2 = new Point();
        defaultDisplay.getRealSize(point2);
        this.f331643J = point.y;
        this.K = point2.y;
    }

    public final void l(Activity activity) throws Resources.NotFoundException {
        if (this.I <= 0 && activity != null) {
            Resources resources = activity.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", Platform.ANDROID));
            this.I = dimensionPixelSize;
            if (dimensionPixelSize <= 0) {
                this.I = resources.getDimensionPixelSize(R.dimen.wp);
            }
        }
    }

    public final void m(String str, String str2) {
        yx5 yx5Var = new yx5();
        this.f331650g = yx5Var;
        yx5Var.f415602e = 0L;
        yx5Var.f415607m = this.f331657n;
        yx5Var.f415608n = this.f331658o;
        if (str == null) {
            str = "";
        }
        yx5Var.f415601d = str;
        yx5Var.f415606i = str2;
        o.f376772o = str;
        m2.j("HABBYGE-MALI.FeedMonitor", "initTimelineParams: %s, %s", str, str2);
        yx5 yx5Var2 = this.f331650g;
        yx5Var2.f415603f = 0L;
        yx5Var2.f415604g = 0L;
        ((ConcurrentHashMap) this.f331648e).clear();
        this.f331654k = new n();
        this.f331655l = new m();
        if (this.f331646c == 0) {
            String str3 = this.f331660q;
            if ("com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3".equals(str3) || "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI".equals(str3)) {
                this.f331647d = true;
                this.f331650g.f415611q = q.a().f284681h;
                this.f331650g.f415601d = "1230_" + System.currentTimeMillis();
            } else {
                this.f331650g.f415601d = q.a().f284681h;
                if ("com.tencent.mm.plugin.sns.ui.SnsTimeLineUI".equals(str3)) {
                    this.C = false;
                }
                this.f331650g.f415613s = this.f331662s;
                this.f331662s = "";
            }
            String str4 = this.f331650g.f415601d;
            String str5 = str4 != null ? str4 : "";
            if (str5.isEmpty()) {
                return;
            }
            SnsSessionChangeEvent snsSessionChangeEvent = new SnsSessionChangeEvent();
            sw swVar = snsSessionChangeEvent.f52178g;
            swVar.f214129b = str5;
            swVar.f214128a = str3;
            snsSessionChangeEvent.e();
        }
    }

    public void n(int i16, Activity activity) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (i16 != 0) {
            if (i16 == 1) {
                int iA = kx1.a.a();
                m2.j("HABBYGE-MALI.FeedMonitor", "stopMonitor, activityMethod: %s", Integer.valueOf(iA));
                if (iA == 0) {
                    e();
                    return;
                }
                if (iA == 1) {
                    r();
                    return;
                } else {
                    if (iA != 8) {
                        return;
                    }
                    e();
                    this.f331651h = System.currentTimeMillis();
                    return;
                }
            }
            if (i16 == 2) {
                x3.h(new e(this));
                return;
            }
            if (i16 == 3) {
                r();
                return;
            }
            if (i16 != 4) {
                if (i16 != 5) {
                    return;
                }
                this.f331664u = false;
                r();
                return;
            }
            this.f331644a = 0;
            l(activity);
            k(activity);
            m(ay1.c.g().d(), by1.j.c());
            this.f331663t = true;
            this.f331664u = true;
            WeakReference weakReference = this.f331667x;
            if (weakReference == null || (viewGroup3 = (ViewGroup) weakReference.get()) == null) {
                return;
            }
            d(viewGroup3, Math.max(this.f331668y, 0), Math.max(this.f331669z, 1));
            return;
        }
        this.f331644a = 0;
        l(activity);
        k(activity);
        int iA2 = kx1.a.a();
        m2.j("HABBYGE-MALI.FeedMonitor", "startMonitor activityMethod: %d", Integer.valueOf(iA2));
        if (iA2 == 0) {
            m(ay1.c.g().d(), by1.j.c());
            this.f331663t = true;
            this.f331661r = true;
            return;
        }
        if (iA2 == 1) {
            this.f331663t = true;
            if (!this.f331661r) {
                this.f331661r = true;
                m(ay1.c.g().d(), by1.j.c());
            }
            WeakReference weakReference2 = this.f331667x;
            if (weakReference2 == null || (viewGroup = (ViewGroup) weakReference2.get()) == null) {
                return;
            }
            d(viewGroup, this.f331668y, this.f331669z);
            return;
        }
        if (iA2 != 7) {
            return;
        }
        if (System.currentTimeMillis() - this.f331651h > 30000) {
            m2.j("HABBYGE-MALI.FeedMonitor", "_handleActivityMethod.BACK_2_FRONT: New Session", null);
            this.f331665v = true;
            String strD = ay1.c.g().d();
            String strC = by1.j.c();
            j();
            x3.h(new b(this, this.f331661r, strD, strC));
            return;
        }
        this.f331663t = true;
        WeakReference weakReference3 = this.f331667x;
        if (weakReference3 == null || (viewGroup2 = (ViewGroup) weakReference3.get()) == null) {
            return;
        }
        d(viewGroup2, this.f331668y, this.f331669z);
    }

    public void o(boolean z16) {
        ViewGroup viewGroup;
        WeakReference weakReference = this.f331667x;
        if (weakReference == null || (viewGroup = (ViewGroup) weakReference.get()) == null) {
            return;
        }
        a(viewGroup, z16 ? 0 : this.f331668y, viewGroup.getChildCount());
        this.f331666w = true;
    }

    public void p(Activity activity, ViewGroup viewGroup, int i16, int i17, int i18) {
        androidx.appcompat.app.b supportActionBar;
        if (viewGroup instanceof RecyclerView) {
            this.f331656m.setRecyclerView((RecyclerView) viewGroup);
        }
        WeakReference weakReference = this.f331667x;
        if (weakReference == null || weakReference.get() == null) {
            this.f331667x = new WeakReference(viewGroup);
        }
        this.f331668y = i16;
        this.f331669z = i17;
        int i19 = this.f331644a;
        if (i19 == 1) {
            try {
                if (Math.abs(i18) > this.f331645b) {
                    if (i18 > 0) {
                        this.A = -1;
                    } else if (i18 < 0) {
                        this.A = 1;
                    }
                }
            } catch (Exception e16) {
                m2.n("HABBYGE-MALI.FeedMonitor", e16, "scrollingState, crash: %s", e16.getMessage());
            }
        } else if (i19 == 0 && this.H <= 0 && activity != null) {
            try {
                if ((activity instanceof AppCompatActivity) && (supportActionBar = ((AppCompatActivity) activity).getSupportActionBar()) != null) {
                    this.H = supportActionBar.j().getHeight();
                }
            } catch (Exception e17) {
                m2.n("HABBYGE-MALI.FeedMonitor", e17, "initBarHeight", new Object[0]);
            }
        }
        d(viewGroup, i16, i17);
        this.f331666w = true;
    }

    public void q(ViewGroup viewGroup, int i16) {
        this.f331644a = i16;
        WeakReference weakReference = this.f331667x;
        if (weakReference == null || weakReference.get() == null) {
            this.f331667x = new WeakReference(viewGroup);
        }
        if (viewGroup instanceof RecyclerView) {
            this.f331656m.setRecyclerView((RecyclerView) viewGroup);
        }
        if (i16 == 0) {
            this.A = 0;
        }
        if (this.f331646c == 0 && i16 != 2) {
            this.f331659p = -1;
        }
        if (this.f331664u) {
            this.f331664u = false;
            g(viewGroup, Math.max(this.f331668y, 0), Math.max(this.f331669z, 1), System.currentTimeMillis(), true);
        }
    }

    public final void r() {
        Map map = this.f331648e;
        if (map != null && !((ConcurrentHashMap) map).isEmpty()) {
            j();
        }
        x3.h(new a(this));
    }

    public f(int i16, String str, String str2, String str3) {
        this.f331644a = 0;
        this.f331647d = false;
        this.f331649f = new ConcurrentHashMap();
        this.f331651h = 0L;
        this.f331652i = new HashSet();
        this.f331653j = new ConcurrentHashMap();
        this.f331660q = "";
        this.f331661r = false;
        this.f331662s = "";
        this.f331663t = false;
        this.f331664u = false;
        this.f331665v = false;
        this.f331666w = false;
        this.f331667x = null;
        this.f331668y = -1;
        this.f331669z = 0;
        this.A = 0;
        this.B = null;
        this.C = true;
        this.D = -1;
        this.E = 0L;
        this.F = -1L;
        this.G = "";
        this.H = -1;
        this.I = -1;
        this.f331643J = 0;
        this.K = 0;
        this.L = null;
        this.f331656m = qx1.a.a(i16);
        this.f331645b = ViewConfiguration.get(a3.f181960a).getScaledTouchSlop();
        this.f331648e = new ConcurrentHashMap();
        this.f331646c = i16;
        this.f331657n = str;
        this.f331658o = str2;
        this.f331659p = -1;
        this.f331660q = str3;
    }
}
