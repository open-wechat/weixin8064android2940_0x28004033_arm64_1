package com.tencent.mm.plugin.finder.live.ui.at;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.finder.ui.at.w;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.f2;
import gl.b2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import lt4.d0;
import lt4.g0;
import lt4.i0;
import nt0.s1;
import nt0.w1;
import ph5.b0;
import ph5.c0;
import rg0.j1;
import xu4.a0;
import zk5.k0;

/* loaded from: classes.dex */
public final class d extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f109350d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f109351e;

    /* renamed from: f, reason: collision with root package name */
    public List f109352f;

    public d(String chatroom) {
        kotlin.jvm.internal.o.g(chatroom, "chatroom");
        this.f109350d = chatroom;
        this.f109351e = oh5.h.a(c.f109349d);
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        int size;
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        k0 k0Var = new k0();
        List list = this.f109352f;
        if (list != null) {
            int size2 = list.size();
            int i16 = request.f335199b;
            if (i16 < size2) {
                int size3 = list.size();
                int i17 = request.f335200c;
                if (size3 > i16 + i17) {
                    dVar.f335203b = true;
                    size = i17 + i16;
                } else {
                    size = list.size();
                }
                ArrayList arrayList = new ArrayList();
                while (i16 < size) {
                    arrayList.add(list.get(i16));
                    i16++;
                }
                for (d3 d3Var : zu4.e.f447591a.f(arrayList)) {
                    if (((int) d3Var.f61774x2) != 0 && !d3.d4(d3Var.h1())) {
                        dVar.f335204c.add(new w(0, d3Var, 3, this.f109350d));
                    }
                }
            }
        }
        k0Var.g(dVar);
        return new kotlinx.coroutines.flow.r(k0Var);
    }

    @Override // qb3.f
    public int getPriority() {
        return -1;
    }

    @Override // qb3.f
    public void onCreate() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Cursor cursorA;
        f2 f2VarA = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a();
        String str = this.f109350d;
        f2VarA.G0(str);
        ((hw.a) ((iw.i) n0.c(iw.i.class))).getClass();
        List listM = s1.m(str);
        if (listM != null) {
            LinkedList linkedList = (LinkedList) listM;
            linkedList.remove(w1.s());
            i0 i0Var = b2.G1;
            lt4.a aVar = b2.I1;
            d0 d0VarG = i0Var.g(b0.c(aVar));
            d0VarG.f300464c = "FinderLiveAtGroupDataSource";
            d0VarG.f300465d = aVar.l(listM);
            d0VarG.f300467f = c0.i(new lt4.d("showHead", true), new zu4.c());
            g0 g0VarA = d0VarG.a();
            ArrayList arrayList = new ArrayList();
            ht4.i0 i0VarL2 = ((ug0.l) ((oh5.n) this.f109351e).getValue()).L2();
            if (i0VarL2 != null && (cursorA = ((a0) i0VarL2).a(g0VarA.f300524a, g0VarA.f300525b, 0)) != null) {
                while (cursorA.moveToNext()) {
                    try {
                        arrayList.add(cursorA.getString(0));
                    } finally {
                    }
                }
                ai5.b.a(cursorA, null);
            }
            linkedList.clear();
            linkedList.addAll(arrayList);
        } else {
            listM = null;
        }
        this.f109352f = listM;
    }
}
