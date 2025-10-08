package cj2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import g32.s2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import rg0.j1;
import wq4.rk2;
import wq4.sk2;

/* loaded from: classes2.dex */
public final class x {

    /* renamed from: a */
    public final int f24185a;

    /* renamed from: b */
    public s2 f24186b;

    /* renamed from: c */
    public d0 f24187c;

    /* renamed from: d */
    public b0 f24188d;

    /* renamed from: f */
    public long f24190f;

    /* renamed from: g */
    public long f24191g;

    /* renamed from: h */
    public long f24192h;

    /* renamed from: i */
    public com.tencent.mm.protobuf.g f24193i;

    /* renamed from: j */
    public int f24194j;

    /* renamed from: l */
    public final /* synthetic */ i1 f24196l;

    /* renamed from: e */
    public final LinkedList f24189e = new LinkedList();

    /* renamed from: k */
    public final ConcurrentHashMap f24195k = new ConcurrentHashMap();

    public x(i1 i1Var, int i16) {
        this.f24196l = i1Var;
        this.f24185a = i16;
        sk2 sk2VarB = b();
        LinkedList list = sk2VarB.getList(0);
        kotlin.jvm.internal.o.f(list, "getCaches(...)");
        ArrayList<rk2> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((rk2) next).getInteger(0) == this.f24185a) {
                arrayList.add(next);
            }
        }
        for (rk2 rk2Var : arrayList) {
            this.f24195k.put(Integer.valueOf(rk2Var.getInteger(2)), new y(rk2Var.getLong(1)));
        }
        a(sk2VarB, "build");
        c(j1.u().d().r(y2.USERINFO_FINDER_TIMELINE_PRELOAD_FAIL_RETRY_CNT_INT_SYNC, 0));
        m2.j(this.f24196l.f24096c, "init: cache, cgiFailRetryCnt=" + this.f24194j, null);
    }

    public final void a(sk2 sk2Var, String tag) {
        kotlin.jvm.internal.o.g(sk2Var, "<this>");
        kotlin.jvm.internal.o.g(tag, "tag");
        String str = this.f24196l.f24096c;
        StringBuilder sb6 = new StringBuilder("[FinderRefreshPreloadCacheList#print] tag=");
        sb6.append(tag);
        sb6.append(' ');
        LinkedList list = sk2Var.getList(0);
        kotlin.jvm.internal.o.f(list, "getCaches(...)");
        ArrayList<rk2> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((rk2) next).getInteger(0) == this.f24185a) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        for (rk2 rk2Var : arrayList) {
            arrayList2.add(rk2Var.getInteger(0) + ':' + rk2Var.getInteger(2) + "=>" + rk2Var.getLong(1));
        }
        sb6.append(arrayList2);
        m2.j(str, sb6.toString(), null);
    }

    public final sk2 b() {
        sk2 sk2Var = new sk2();
        Object objM = j1.u().d().m(y2.USERINFO_FINDER_TIMELINE_PRELOAD_REFRESH_CACHE_STRING, "");
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
        String str = (String) objM;
        if (str.length() > 0) {
            try {
                sk2Var.parseFrom(x8.h(str));
            } catch (Exception e16) {
                m2.n(this.f24196l.f24096c, e16, "", new Object[0]);
                j1.u().d().x(y2.USERINFO_FINDER_TIMELINE_PRELOAD_REFRESH_CACHE_STRING, null);
            }
        }
        return sk2Var;
    }

    public final void c(int i16) {
        if (this.f24194j != i16) {
            j1.u().d().x(y2.USERINFO_FINDER_TIMELINE_PRELOAD_FAIL_RETRY_CNT_INT_SYNC, Integer.valueOf(i16));
        }
        this.f24194j = i16;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("[");
        sb6.append(this.f24187c);
        sb6.append(", resp=");
        s2 s2Var = this.f24186b;
        sb6.append(s2Var != null ? Integer.valueOf(s2Var.hashCode()) : null);
        sb6.append(", lastTime=");
        sb6.append(this.f24190f);
        sb6.append(", lastRedDotPreloadTime=");
        sb6.append(this.f24191g);
        sb6.append(", overCount=");
        sb6.append(this.f24192h);
        sb6.append(", recycledList=");
        LinkedList linkedList = this.f24189e;
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(ah0.v.t(((FinderObject) it.next()).getId()));
        }
        sb6.append(arrayList);
        sb6.append(']');
        return sb6.toString();
    }
}
