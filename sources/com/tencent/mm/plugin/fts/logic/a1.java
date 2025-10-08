package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import gl.n8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class a1 extends fs2.c {

    /* renamed from: n */
    public int f129250n;

    /* renamed from: o */
    public final /* synthetic */ m1 f129251o;

    public a1(m1 m1Var) {
        this.f129251o = m1Var;
    }

    @Override // fs2.c
    public String getName() {
        return "BuildKefuContactIndexTask";
    }

    @Override // fs2.c
    public boolean i() {
        ls2.e eVar;
        ls2.e eVar2;
        Cursor cursorO = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchKefuContactLogic", "BuildKefuContactIndexTask execute", null);
        ls2.e eVar3 = this.f129251o.f129355f;
        if (eVar3 != null) {
            String str = String.format("SELECT DISTINCT aux_index FROM %s;", Arrays.copyOf(new Object[]{eVar3.q()}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            cursorO = ((com.tencent.mm.plugin.fts.o) eVar3.f223637f).o(str, null);
        }
        HashSet hashSet = new HashSet();
        boolean z16 = false;
        if (cursorO != null) {
            while (true) {
                CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
                if (!cursorWrapper.moveToNext()) {
                    break;
                }
                hashSet.add(cursorWrapper.getString(0));
            }
            ((com.tencent.mm.plugin.fts.e) cursorO).close();
        }
        List listK = n8.C.i().a().k(rg0.j1.u().f345459f, n8.class);
        lt4.d0 d0VarI = gl.b2.G1.i();
        d0VarI.f300465d = gl.b2.I1.p("'%@app'");
        List listK2 = d0VarI.a().k(rg0.j1.u().f345459f, com.tencent.mm.storage.d3.class);
        ls2.e eVar4 = this.f129251o.f129355f;
        if (!(eVar4 != null && ((com.tencent.mm.plugin.fts.o) eVar4.f223637f).m()) && (eVar2 = this.f129251o.f129355f) != null) {
            eVar2.h();
        }
        m1 m1Var = this.f129251o;
        Iterator it = ((ArrayList) listK).iterator();
        while (it.hasNext()) {
            n8 n8Var = (n8) it.next();
            if (hashSet.add(n8Var.field_username)) {
                m1.k(m1Var, n8Var, 0);
                this.f129250n++;
            }
        }
        m1 m1Var2 = this.f129251o;
        Iterator it5 = ((ArrayList) listK2).iterator();
        while (it5.hasNext()) {
            com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) it5.next();
            if (hashSet.add(d3Var.h1())) {
                m1.j(m1Var2, d3Var);
                this.f129250n++;
            }
        }
        ls2.e eVar5 = this.f129251o.f129355f;
        if (eVar5 != null && ((com.tencent.mm.plugin.fts.o) eVar5.f223637f).m()) {
            z16 = true;
        }
        if (z16 && (eVar = this.f129251o.f129355f) != null) {
            eVar.j();
        }
        return true;
    }

    @Override // fs2.c
    public String j() {
        return "add kefu contact index count: " + this.f129250n;
    }
}
