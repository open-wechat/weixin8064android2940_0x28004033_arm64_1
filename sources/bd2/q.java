package bd2;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.view.sidebar.DraggableConstraintLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import d05.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import ph5.c0;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final View f14487a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14488b;

    /* renamed from: c, reason: collision with root package name */
    public no2.l f14489c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f14490d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f14491e;

    /* renamed from: f, reason: collision with root package name */
    public k f14492f;

    /* renamed from: g, reason: collision with root package name */
    public WxRecyclerView f14493g;

    /* renamed from: h, reason: collision with root package name */
    public Context f14494h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f14495i;

    /* renamed from: j, reason: collision with root package name */
    public int f14496j;

    /* renamed from: k, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f14497k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f14498l;

    /* renamed from: m, reason: collision with root package name */
    public final j f14499m;

    public q(View liveContainer) {
        kotlin.jvm.internal.o.g(liveContainer, "liveContainer");
        this.f14487a = liveContainer;
        this.f14488b = "Finder.FinderLiveSideBar";
        this.f14491e = new HashSet();
        this.f14495i = new ArrayList();
        this.f14499m = new j(this);
    }

    public static void e(q qVar, long j16, di5.a aVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            no2.l lVar = qVar.f14489c;
            if (lVar == null) {
                kotlin.jvm.internal.o.o("finderSideBar");
                throw null;
            }
            lVar.f313019g.getClass();
            j16 = 300;
        }
        if ((i16 & 2) != 0) {
            aVar = m.f14483d;
        }
        qVar.d(j16, aVar);
    }

    public final void a(String sceneId) {
        kotlin.jvm.internal.o.g(sceneId, "sceneId");
        m2.j(this.f14488b, "addDragBarrier ".concat(sceneId), null);
        this.f14491e.add(sceneId);
        no2.l lVar = this.f14489c;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("finderSideBar");
            throw null;
        }
        lVar.f313020h.post(new no2.g(lVar));
    }

    public final Context b() {
        Context context = this.f14494h;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.o.o("context");
        throw null;
    }

    public final WxRecyclerView c() {
        WxRecyclerView wxRecyclerView = this.f14493g;
        if (wxRecyclerView != null) {
            return wxRecyclerView;
        }
        kotlin.jvm.internal.o.o("sideBarRv");
        throw null;
    }

    public final void d(long j16, di5.a animationEnd) {
        kotlin.jvm.internal.o.g(animationEnd, "animationEnd");
        m2.j(this.f14488b, "hide", null);
        no2.l lVar = this.f14489c;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("finderSideBar");
            throw null;
        }
        lVar.f313017e.A = 0;
        lVar.f313019g.b(false);
        lVar.d(lVar.f313017e, 0.0f, 1.0f, j16, new no2.e(lVar, animationEnd));
    }

    public final void f(int i16) {
        StringBuilder sb6 = new StringBuilder("select position:");
        sb6.append(i16);
        sb6.append(", sideBarDataList.size:");
        ArrayList arrayList = this.f14495i;
        sb6.append(arrayList.size());
        sb6.append(", curPosition:");
        sb6.append(this.f14496j);
        m2.j(this.f14488b, sb6.toString(), null);
        if (i16 < 0 || i16 >= arrayList.size() || this.f14496j == i16) {
            return;
        }
        this.f14496j = i16;
        int i17 = 0;
        for (Object obj : arrayList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            ((a) obj).f14461e = i17 == i16;
            i17 = i18;
        }
        c2 adapter = c().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        c().post(new o(this));
    }

    public final void g(int i16) {
        View view = this.f14499m.f14478f;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/sidebar/FinderLiveSideBar", "setHideBtnVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/sidebar/FinderLiveSideBar", "setHideBtnVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void h(boolean z16, di5.a aVar) {
        String str = this.f14488b;
        m2.j(str, "show isShowExitBtn=" + z16, null);
        Context contextB = b();
        z zVar = z.f207384a;
        if (!(contextB instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((v) zVar.a((AppCompatActivity) contextB).a(v.class)).f14525i.f14516g = 1;
        if (this.f14495i.size() <= 0) {
            m2.s(str, "sideBar list is empty, cannot show", null);
            return;
        }
        j jVar = this.f14499m;
        jVar.f14473a = z16;
        ImageView imageView = jVar.f14475c;
        if (imageView != null) {
            imageView.setOnClickListener(new p(aVar));
        }
        no2.l lVar = this.f14489c;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("finderSideBar");
            throw null;
        }
        lVar.f313017e.A = 0;
        no2.d dVar = lVar.f313019g;
        dVar.b(true);
        DraggableConstraintLayout draggableConstraintLayout = lVar.f313017e;
        no2.f fVar = new no2.f(lVar);
        dVar.getClass();
        lVar.d(draggableConstraintLayout, 0.0f, 1.0f, 300L, fVar);
    }

    public final void i(boolean z16) {
        StringBuilder sb6 = new StringBuilder("toggleSideBar from:");
        sb6.append(z16);
        sb6.append(", to:");
        sb6.append(z16);
        sb6.append(", barrierSet size:");
        HashSet hashSet = this.f14491e;
        sb6.append(hashSet.size());
        m2.j(this.f14488b, sb6.toString(), null);
        this.f14490d = z16;
        if (z16 && hashSet.isEmpty()) {
            no2.l lVar = this.f14489c;
            if (lVar == null) {
                kotlin.jvm.internal.o.o("finderSideBar");
                throw null;
            }
            lVar.f313020h.post(new no2.h(lVar));
            return;
        }
        no2.l lVar2 = this.f14489c;
        if (lVar2 == null) {
            kotlin.jvm.internal.o.o("finderSideBar");
            throw null;
        }
        lVar2.f313020h.post(new no2.g(lVar2));
    }

    public final void j() {
        m2.j(this.f14488b, "unmount", null);
        this.f14495i.clear();
        this.f14496j = 0;
        this.f14491e.clear();
        c2 adapter = c().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        no2.l lVar = this.f14489c;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("finderSideBar");
            throw null;
        }
        lVar.f313018f.setVisibility(8);
        i(false);
    }
}
