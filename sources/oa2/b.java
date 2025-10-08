package oa2;

import ah0.v;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import wa2.m0;
import wa2.o0;
import xd2.p;

/* loaded from: classes3.dex */
public abstract class b extends b75.c {

    /* renamed from: b */
    public final Context f317501b;

    /* renamed from: c */
    public final m0 f317502c;

    /* renamed from: d */
    public final o0 f317503d;

    /* renamed from: e */
    public final HashMap f317504e;

    /* renamed from: f */
    public final LinkedList f317505f;

    /* renamed from: g */
    public Rect f317506g;

    /* renamed from: h */
    public boolean f317507h;

    public b(Context context, m0 pluginAbility, o0 service) {
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
        this.f317501b = context;
        this.f317502c = pluginAbility;
        this.f317503d = service;
        this.f317504e = new HashMap();
        this.f317505f = new LinkedList();
        this.f317506g = new Rect();
    }

    @Override // b75.c
    public int a() {
        return this.f317505f.size();
    }

    @Override // b75.c
    public View c(int i16, Object obj) {
        l92.a data = (l92.a) obj;
        o.g(data, "data");
        int iK = k(data);
        String strI = i(data);
        String strL = l();
        StringBuilder sb6 = new StringBuilder("getItemView pos: ");
        sb6.append(i16);
        sb6.append(" key: ");
        sb6.append(strI);
        sb6.append(" micType: ");
        sb6.append(iK);
        sb6.append(" viewCache: ");
        HashMap map = this.f317504e;
        sb6.append(map);
        m2.j(strL, sb6.toString(), null);
        View viewH = (View) map.get(strI);
        if (viewH == null) {
            viewH = h(data, iK);
        }
        o.d(viewH);
        map.put(strI, viewH);
        return viewH;
    }

    @Override // b75.c
    public b75.b e(int i16) {
        return ((l92.a) this.f317505f.get(i16)).f296807b;
    }

    @Override // b75.c
    public void g(int i16, View view) {
        o.g(view, "view");
        if (view instanceof wa2.i) {
            ((wa2.i) view).f390133h = this.f317507h;
        }
    }

    public abstract View h(l92.a aVar, int i16);

    public String i(l92.a data) {
        o.g(data, "data");
        return data.b() + '@' + k(data) + '@' + data.f296807b.f296835e;
    }

    @Override // b75.c
    /* renamed from: j */
    public l92.a b(int i16) {
        Object obj = this.f317505f.get(i16);
        o.f(obj, "get(...)");
        return (l92.a) obj;
    }

    public final int k(l92.a aVar) {
        p pVar = aVar.f296806a;
        String str = pVar != null ? pVar.f422719a : null;
        m0 m0Var = this.f317502c;
        if (o.b(str, m0Var.Y().o())) {
            if (m0Var.Y().g().size() > 0) {
                return 6;
            }
            return m0Var.Y().j().size() > 3 ? 7 : 3;
        }
        p pVar2 = aVar.f296806a;
        if (pVar2 != null) {
            if (pVar2 != null && pVar2.f422726h) {
                return 5;
            }
        }
        if (pVar2 != null) {
            l92.h hVar = aVar.f296807b;
            if (!hVar.f296838h) {
                return v.y(hVar.f296839i, 2) ? 1 : 2;
            }
        }
        return (pVar2 == null && aVar.f296807b.f296838h) ? 4 : 0;
    }

    public abstract String l();
}
