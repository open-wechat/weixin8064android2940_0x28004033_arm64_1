package r62;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import od2.b2;
import oh5.f0;
import ph5.n0;
import qb2.fd;
import qb2.kd;
import sb2.a1;
import sb2.b1;
import sb2.c2;
import sb2.d1;
import sb2.f2;
import sb2.g0;
import sb2.h0;
import sb2.h2;
import sb2.i0;
import sb2.i2;
import sb2.j0;
import sb2.j1;
import sb2.o0;
import sb2.o1;
import sb2.p1;
import sb2.r1;
import sb2.r2;
import sb2.s2;
import sb2.u0;
import sb2.u1;
import sb2.v0;
import sb2.w0;
import sb2.x0;
import sb2.y0;
import sb2.y1;
import sb2.z0;
import sb2.z1;
import wq4.ku1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: b */
    public a f342834b;

    /* renamed from: a */
    public final Map f342833a = Collections.synchronizedMap(new HashMap());

    /* renamed from: c */
    public int[] f342835c = new int[0];

    public final void a(Context context, b2 holder, fd msg, int i16, List payloads) {
        f0 f0Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        h hVar = (h) this.f342833a.get(Integer.valueOf(msg.getType()));
        if (hVar != null) {
            holder.f318002e.setTextColor(a3.f181960a.getResources().getColor(R.color.ab0));
            boolean z16 = msg instanceof kd;
            if (!z16 || payloads.isEmpty()) {
                hVar.c(context, holder, msg, i16);
            } else {
                hVar.o(context, holder, msg, i16, payloads);
            }
            if (z16) {
                ((kd) msg).b(false);
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j("Finder.FinderLiveCommentItemConfig", "invalid type:" + msg.getType(), null);
            View view = holder.itemView;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/msginterceptor/FinderLiveCommentItemConfig", "fillItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/component/msginterceptor/FinderLiveCommentItemConfig", "fillItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final fd b(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        h hVar = (h) this.f342833a.get(Integer.valueOf(msg.getInteger(1)));
        if (hVar != null) {
            return hVar.d(msg);
        }
        return null;
    }

    public final fd c(ku1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        h hVar = (h) this.f342833a.get(Integer.valueOf(msg.getInteger(3)));
        if (hVar != null) {
            return hVar.e(msg);
        }
        return null;
    }

    public final a d() {
        a aVar = this.f342834b;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.o.o("commentItemDependency");
        throw null;
    }

    public final di5.l e(fd msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        h hVar = (h) this.f342833a.get(Integer.valueOf(msg.getType()));
        if (hVar != null) {
            return hVar.b(msg);
        }
        return null;
    }

    public final int[] f() {
        if (this.f342833a.isEmpty()) {
            return new int[0];
        }
        if (this.f342835c.length == this.f342833a.size()) {
            return this.f342835c;
        }
        ArrayList arrayList = new ArrayList();
        Map map = this.f342833a;
        kotlin.jvm.internal.o.d(map);
        synchronized (map) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(((Map.Entry) it.next()).getKey());
            }
        }
        int[] iArrP0 = n0.P0(arrayList);
        this.f342835c = iArrP0;
        return iArrP0;
    }

    public final void g(a dep) {
        kotlin.jvm.internal.o.g(dep, "dep");
        this.f342834b = dep;
        i(new i2(d()));
        i(new sb2.a(d()));
        i(new sb2.r(d()));
        i(new sb2.p(d()));
        i(new sb2.o(d()));
        i(new sb2.q(d()));
        i(new sb2.f0(d()));
        i(new j0(d()));
        i(new y0(d()));
        i(new b1(d()));
        i(new d1(d()));
        i(new j1(d()));
        i(new p1(d()));
        i(new u1(d()));
        i(new c2(d()));
        i(new y1(d(), false));
        i(new z1(d()));
        i(new r2(d()));
        i(new o1(d()));
        i(new sb2.k(d()));
        i(new a1(d()));
        i(new x0(d()));
        i(new h0(d()));
        i(new s2(d()));
        i(new v0(d()));
        i(new u0(d()));
        i(new o0(d()));
        i(new r1(d()));
        i(new sb2.m(d()));
        i(new h2(d()));
        i(new f2(d()));
        i(new sb2.b(d()));
        i(new w0(d()));
        i(new z0(d()));
        i(new i0(d()));
        i(new g0(d()));
    }

    public final void h() {
        Map map = this.f342833a;
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((h) ((Map.Entry) it.next()).getValue()).n();
        }
        map.clear();
    }

    public final void i(h hVar) {
        Integer numValueOf = Integer.valueOf(hVar.m());
        Map map = this.f342833a;
        if (map.containsKey(numValueOf)) {
            return;
        }
        kotlin.jvm.internal.o.d(map);
        map.put(Integer.valueOf(hVar.m()), hVar);
    }
}
