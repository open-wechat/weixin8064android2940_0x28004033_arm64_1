package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import android.database.CursorWrapper;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class e extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public HashSet f129285n;

    /* renamed from: o, reason: collision with root package name */
    public int f129286o;

    /* renamed from: p, reason: collision with root package name */
    public int f129287p;

    /* renamed from: q, reason: collision with root package name */
    public int f129288q;

    /* renamed from: r, reason: collision with root package name */
    public int f129289r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ k f129290s;

    public e(k kVar) {
        this.f129290s = kVar;
    }

    @Override // fs2.c
    public String getName() {
        return "BuildChatroomMemberIndexTask";
    }

    @Override // fs2.c
    public boolean i() throws IllegalAccessException, InterruptedException, IOException, IllegalArgumentException, InvocationTargetException {
        ls2.a aVar;
        ls2.a aVar2;
        es2.t tVar;
        if (this.f129285n == null) {
            this.f129285n = new HashSet();
            lt4.d0 d0VarG = fs2.a.f233033a.g(ph5.b0.c(fs2.a.f233034b));
            d0VarG.f300464c = "MicroMsg.FTS.FTS5SearchChatroomMemberLogic";
            lt4.g0 g0VarA = d0VarG.a();
            ls2.a aVar3 = this.f129290s.f129342g;
            if (aVar3 != null && (tVar = aVar3.f223637f) != null) {
                Cursor cursorO = ((com.tencent.mm.plugin.fts.o) tVar).o(g0VarA.f300524a, g0VarA.f300525b);
                while (true) {
                    try {
                        CursorWrapper cursorWrapper = (CursorWrapper) cursorO;
                        if (!cursorWrapper.moveToNext()) {
                            break;
                        }
                        HashSet hashSet = this.f129285n;
                        if (hashSet != null) {
                            hashSet.add(cursorWrapper.getString(0));
                        }
                    } finally {
                    }
                }
                ai5.b.a(cursorO, null);
            }
            HashSet hashSet2 = this.f129285n;
            this.f129287p = hashSet2 != null ? hashSet2.size() : 0;
        }
        o("getBuildChatroomSet");
        while (!Thread.interrupted()) {
            lt4.d0 d0VarG2 = gl.v1.M.g(ph5.c0.i(gl.v1.P, gl.v1.Q, gl.v1.S));
            d0VarG2.f300464c = "MicroMsg.FTS.FTS5SearchChatroomMemberLogic";
            d0VarG2.c(50, this.f129286o);
            d0VarG2.f300467f = ph5.b0.c(gl.v1.N.v());
            lt4.g0 g0VarA2 = d0VarG2.a();
            ArrayList arrayList = new ArrayList(50);
            List listK = g0VarA2.k(rg0.j1.u().f345459f, com.tencent.mm.storage.e2.class);
            k kVar = this.f129290s;
            Iterator it = ((ArrayList) listK).iterator();
            while (it.hasNext()) {
                com.tencent.mm.storage.e2 e2Var = (com.tencent.mm.storage.e2) it.next();
                if (!kVar.k(e2Var)) {
                    arrayList.add(e2Var);
                }
            }
            if (arrayList.isEmpty()) {
                o("buildChatroomMemberIndex");
                HashSet hashSet3 = this.f129285n;
                if (hashSet3 != null) {
                    HashSet<String> hashSet4 = hashSet3.isEmpty() ^ true ? hashSet3 : null;
                    if (hashSet4 != null) {
                        k kVar2 = this.f129290s;
                        for (String str : hashSet4) {
                            this.f129289r++;
                            ls2.a aVar4 = kVar2.f129342g;
                            if (aVar4 != null) {
                                aVar4.e0(new int[]{2097168}, str);
                            }
                        }
                    }
                }
                o("deleteUnuseChatroom");
                return true;
            }
            this.f129286o += 50;
            ls2.a aVar5 = this.f129290s.f129342g;
            if (!(aVar5 != null && ((com.tencent.mm.plugin.fts.o) aVar5.f223637f).m()) && (aVar2 = this.f129290s.f129342g) != null) {
                aVar2.h();
            }
            Iterator it5 = arrayList.iterator();
            kotlin.jvm.internal.o.f(it5, "iterator(...)");
            while (it5.hasNext()) {
                Object next = it5.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                com.tencent.mm.storage.e2 e2Var2 = (com.tencent.mm.storage.e2) next;
                HashSet hashSet5 = this.f129285n;
                if (hashSet5 != null && hashSet5.remove(e2Var2.field_chatroomname)) {
                    it5.remove();
                } else {
                    this.f129288q++;
                    k.j(this.f129290s, e2Var2);
                }
            }
            ls2.a aVar6 = this.f129290s.f129342g;
            if ((aVar6 != null && ((com.tencent.mm.plugin.fts.o) aVar6.f223637f).m()) && (aVar = this.f129290s.f129342g) != null) {
                aVar.j();
            }
        }
        throw new InterruptedException();
    }

    @Override // fs2.c
    public String j() {
        String str = String.format("{build: " + this.f129287p + " new: " + this.f129288q + ", remove: " + this.f129289r, Arrays.copyOf(new Object[0], 0));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }
}
