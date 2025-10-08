package jy1;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import cw3.z;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import wq4.xx5;
import wq4.yx5;

/* loaded from: classes14.dex */
public final class q extends t2 implements u0 {

    /* renamed from: r */
    public static volatile q f284676r;

    /* renamed from: d */
    public String f284677d;

    /* renamed from: f */
    public WeakReference f284679f;

    /* renamed from: o */
    public final Field f284685o;

    /* renamed from: e */
    public final Map f284678e = Collections.synchronizedMap(new LinkedHashMap());

    /* renamed from: h */
    public String f284681h = "";

    /* renamed from: i */
    public int f284682i = 0;

    /* renamed from: m */
    public final px1.k f284683m = new o(this);

    /* renamed from: n */
    public final f f284684n = new p(this);

    /* renamed from: p */
    public int f284686p = 0;

    /* renamed from: q */
    public int f284687q = 0;

    /* renamed from: g */
    public final m f284680g = new m();

    public q() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mMotionY");
            this.f284685o = declaredField;
            declaredField.setAccessible(true);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.SnsMonitor", e16, "SnsMonitor, crash: %s", e16.getMessage());
        }
    }

    public static q a() {
        if (f284676r == null) {
            synchronized (q.class) {
                if (f284676r == null) {
                    f284676r = new q();
                }
            }
        }
        return f284676r;
    }

    public static boolean c(String str) {
        if ("com.tencent.mm.plugin.sns.ui.SnsTimeLineUI".equals(str) || "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI".equals(str)) {
            return true;
        }
        return "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3".equals(str) || "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI".equals(str);
    }

    public final j b(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Map map = this.f284678e;
        if (!map.containsKey(str)) {
            if ("com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI".equals(str) || "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI".equals(str)) {
                String str2 = "123_" + System.currentTimeMillis();
                this.f284681h = str2;
                m2.j("HABBYGE-MALI.SnsMonitor", "curTimeSessionId %s", str2);
            }
            map.put(str, new j());
        }
        return (j) map.get(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(int r7, java.lang.String r8, android.app.Activity r9) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jy1.q.d(int, java.lang.String, android.app.Activity):void");
    }

    public final void e(ViewGroup viewGroup) {
        try {
            this.f284687q = ((Integer) this.f284685o.get(viewGroup)).intValue() - this.f284686p;
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.SnsMonitor", e16, "SnsMonitor, beginFlingState, crash: %s", e16.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        yx5 yx5Var;
        if (i16 == 0 && i17 == 0 && (((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a instanceof xx5)) {
            xx5 xx5Var = (xx5) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
            j jVarB = b(this.f284677d);
            if (jVarB != null) {
                String session = xx5Var.A + "";
                m2.j("HABBYGE-MALI.SnsMonitor", "SnsMonitor, monitor, session:%s", session);
                boolean zF = n1Var instanceof z ? ((z) n1Var).F() : false;
                kotlin.jvm.internal.o.g(session, "session");
                px1.f fVar = jVarB.f284639d;
                if (fVar == null || (yx5Var = fVar.f331650g) == null) {
                    return;
                }
                String str2 = yx5Var.f415609o;
                if (TextUtils.isEmpty(str2)) {
                    fVar.f331650g.f415609o = session;
                } else {
                    fVar.f331650g.f415609o = str2 + "#" + session;
                }
                WeakReference weakReference = fVar.f331667x;
                if (weakReference != null) {
                    ViewGroup viewGroup = (ViewGroup) weakReference.get();
                    if (!(viewGroup instanceof ListView) || zF) {
                        return;
                    }
                    ListView listView = (ListView) viewGroup;
                    int count = listView.getCount() - 2;
                    m2.j("HABBYGE-MALI.FeedMonitor", "SnsMonitor, monitor, size:%d header:%d", Integer.valueOf(count), Integer.valueOf(listView.getHeaderViewsCount()));
                    String str3 = fVar.f331650g.f415610p;
                    if (TextUtils.isEmpty(str3)) {
                        fVar.f331650g.f415610p = count + "";
                        return;
                    }
                    fVar.f331650g.f415610p = str3 + "#" + count;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/hellhound/ext/sns/SnsMonitor", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/expt/hellhound/ext/sns/SnsMonitor", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/hellhound/ext/sns/SnsMonitor", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/expt/hellhound/ext/sns/SnsMonitor", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
