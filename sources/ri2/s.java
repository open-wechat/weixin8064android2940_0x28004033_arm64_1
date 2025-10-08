package ri2;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.Window;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.sdk.platformtools.m2;
import g4.a1;
import g4.o1;
import io2.x;
import j42.w;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import xm2.ha;
import xm2.o9;
import y00.o0;

/* loaded from: classes14.dex */
public final class s extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final String f346367d;

    /* renamed from: e, reason: collision with root package name */
    public i f346368e;

    /* renamed from: f, reason: collision with root package name */
    public int f346369f;

    /* renamed from: g, reason: collision with root package name */
    public final Handler f346370g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f346371h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f346372i;

    /* renamed from: m, reason: collision with root package name */
    public long f346373m;

    /* renamed from: n, reason: collision with root package name */
    public int f346374n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f346375o;

    /* JADX WARN: Removed duplicated region for block: B:46:0x00aa A[PHI: r5
  0x00aa: PHI (r5v8 float) = (r5v4 float), (r5v5 float), (r5v6 float), (r5v7 float), (r5v9 float) binds: [B:45:0x00a8, B:42:0x00a0, B:37:0x008f, B:32:0x007e, B:27:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ac A[PHI: r5
  0x00ac: PHI (r5v1 float) = (r5v0 float), (r5v4 float), (r5v5 float), (r5v6 float), (r5v7 float), (r5v9 float) binds: [B:20:0x004c, B:45:0x00a8, B:42:0x00a0, B:37:0x008f, B:32:0x007e, B:27:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public s(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ri2.s.<init>(java.lang.String):void");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) throws JSONException {
        String str;
        String str2;
        Object[] objArr;
        boolean z16;
        String strG;
        FeedData feedData;
        FeedData feedData2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/performance/FinderFpsScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        boolean z17 = this.f346375o;
        boolean z18 = this.f346372i;
        if (!z17 && !z18) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/performance/FinderFpsScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
            return;
        }
        if (z18 && !this.f346371h) {
            this.f346371h = true;
            Context context = recyclerView.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Window window = ((Activity) context).getWindow();
            kotlin.jvm.internal.o.f(window, "getWindow(...)");
            int iA = 1000 / k.a(window);
            Object layoutManager = recyclerView.getLayoutManager();
            x xVar = layoutManager instanceof x ? (x) layoutManager : null;
            if (xVar != null) {
                xVar.h(new q(iA, this));
            }
            WeakHashMap weakHashMap = o1.f235921a;
            if (a1.b(recyclerView)) {
                recyclerView.addOnAttachStateChangeListener(new p(recyclerView, this));
            } else {
                JSONObject jSONObject = new JSONObject();
                if (this.f346374n > 0) {
                    jSONObject.put("avgScrollCostMs", fi5.d.c((this.f346373m * 1.0f) / r8));
                    o.f346360a.a(this.f346367d, jSONObject);
                }
                o.f346360a.b(j.f346353b);
            }
        }
        Context context2 = recyclerView.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
        Window window2 = ((Activity) context2).getWindow();
        if (i16 == 0) {
            str = "(Landroidx/recyclerview/widget/RecyclerView;I)V";
            str2 = "onScrollStateChanged";
            objArr = null;
            if (recyclerView.getScrollState() == 0) {
                recyclerView.post(new r(this));
            }
        } else if ((i16 == 1 || i16 == 2) && this.f346369f == 0) {
            i iVar = this.f346368e;
            if (iVar != null) {
                iVar.a();
            }
            ConcurrentHashMap concurrentHashMap = u.f346377a;
            u.f346378b--;
            u.f346380d--;
            String str3 = this.f346367d;
            kotlin.jvm.internal.o.d(window2);
            Handler handler = this.f346370g;
            Object tag = recyclerView.getTag(R.id.swn);
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            str = "(Landroidx/recyclerview/widget/RecyclerView;I)V";
            str2 = "onScrollStateChanged";
            objArr = null;
            i iVar2 = new i(str3, recyclerView, window2, handler, bool != null ? bool.booleanValue() : false, this.f346372i);
            Context context3 = recyclerView.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            h hVar = iVar2.f346348i;
            long j16 = hVar.f346331h;
            long feedId = 0;
            if (hVar.f346330g <= 0) {
                hVar.f346330g = System.nanoTime();
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                iVar2.f346349j = hVar.f346330g;
                iVar2.f346351l = true;
                o9 o9VarF3 = ((FinderVideoRecycler) ((ia0) d05.u.f207372a.e(f5.class).c(ia0.class))).F3(context3);
                if (o9VarF3 != null) {
                    ha f118002p = o9VarF3.getF118002p();
                    if (f118002p != null && (feedData2 = f118002p.f424940f) != null) {
                        feedId = feedData2.getFeedId();
                    }
                    hVar.f346338o = feedId;
                    ha f118002p2 = o9VarF3.getF118002p();
                    if (f118002p2 == null || (feedData = f118002p2.f424940f) == null || (strG = w.g(feedData, 0, 1, null)) == null) {
                        strG = "";
                    }
                    hVar.f346339p = strG;
                }
                iVar2.f346342c.addOnFrameMetricsAvailableListener(iVar2, iVar2.f346343d);
            }
            this.f346368e = iVar2;
            if (z18) {
                ((v00.u) ((o0) n0.c(o0.class))).f377694e = System.currentTimeMillis();
            }
        } else {
            str = "(Landroidx/recyclerview/widget/RecyclerView;I)V";
            str2 = "onScrollStateChanged";
            objArr = null;
        }
        StringBuilder sb6 = new StringBuilder("onScrollStateChanged newState:");
        sb6.append(i16);
        sb6.append(" lastState:");
        sb6.append(this.f346369f);
        sb6.append(" dropFrameCount:");
        ConcurrentHashMap concurrentHashMap2 = u.f346377a;
        sb6.append(u.f346378b);
        sb6.append(" dropFramesIncreaseCount:");
        sb6.append(u.f346379c);
        sb6.append(" dropFramesIncreaseCountInRuntime:");
        sb6.append(u.f346380d);
        m2.j("PerformanceDelegator", sb6.toString(), objArr);
        this.f346369f = i16;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/performance/FinderFpsScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", str2, str);
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        int i18;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/performance/FinderFpsScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        int i19 = this.f346369f;
        if (i19 == 1 || i19 == 2) {
            int i26 = 100;
            if (u.f346378b > 0) {
                while (true) {
                    int i27 = i26 - 1;
                    if (i26 <= 0) {
                        break;
                    }
                    try {
                        Thread.sleep(1L);
                    } catch (Throwable unused) {
                    }
                    i26 = i27;
                }
            } else if (u.f346379c > 0 && (i18 = u.f346380d) >= 0) {
                int iMax = (int) (100 * (1 - ((Math.max(i18, 0) * 1.0f) / u.f346379c)));
                while (true) {
                    int i28 = iMax - 1;
                    if (iMax <= 0) {
                        break;
                    }
                    try {
                        Thread.sleep(1L);
                    } catch (Throwable unused2) {
                    }
                    iMax = i28;
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/performance/FinderFpsScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
