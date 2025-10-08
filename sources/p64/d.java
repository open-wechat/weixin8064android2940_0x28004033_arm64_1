package p64;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class d {

    /* renamed from: k, reason: collision with root package name */
    public static r3 f325306k;

    /* renamed from: l, reason: collision with root package name */
    public static boolean f325307l;

    /* renamed from: a, reason: collision with root package name */
    public final WxRecyclerAdapter f325312a;

    /* renamed from: b, reason: collision with root package name */
    public final RefreshLoadMoreLayout f325313b;

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f325314c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f325315d;

    /* renamed from: e, reason: collision with root package name */
    public String f325316e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f325317f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f325318g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f325319h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.modelbase.u0 f325320i;

    /* renamed from: j, reason: collision with root package name */
    public static final b f325305j = new b(null);

    /* renamed from: m, reason: collision with root package name */
    public static final ArrayList f325308m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public static final HashMap f325309n = new HashMap();

    /* renamed from: o, reason: collision with root package name */
    public static long f325310o = -1;

    /* renamed from: p, reason: collision with root package name */
    public static long f325311p = -1;

    public d(WxRecyclerAdapter adapter, RefreshLoadMoreLayout refreahLayout, Context context) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(refreahLayout, "refreahLayout");
        this.f325312a = adapter;
        this.f325313b = refreahLayout;
        this.f325314c = new HashSet();
        this.f325315d = new HashMap();
        this.f325318g = true;
        c cVar = new c(context, this);
        this.f325320i = cVar;
        rg0.j1.d().a(4245, cVar);
    }

    public static final void a(d dVar, List list) {
        dVar.getClass();
        ArrayList arrayList = new ArrayList();
        HashMap map = f325309n;
        int size = map.size();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                e64.n1 n1Var = (e64.n1) it.next();
                map.put(Long.valueOf(n1Var.f219255m), n1Var);
                arrayList.add(String.valueOf(n1Var.f219255m));
            }
        }
        StringBuilder sb6 = new StringBuilder("putCacheMap: old=");
        sb6.append(size);
        sb6.append(", histories size=");
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        sb6.append(", keyList=");
        sb6.append(arrayList);
        m2.j("MicroMsg.TextStatus.HistoryItemLoader", sb6.toString(), null);
    }

    public final void b() {
        if (!this.f325318g || this.f325319h) {
            return;
        }
        this.f325319h = true;
        rg0.j1.d().g(new t54.f(this.f325317f, 2L, 0L, 200L, null, 16, null));
    }
}
