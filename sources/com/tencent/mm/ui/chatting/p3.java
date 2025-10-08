package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.util.Pair;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class p3 implements com.tencent.mm.sdk.platformtools.k6 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f189829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f189830e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f189831f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f189832g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f189833h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Runnable f189834i;

    public p3(s3 s3Var, Context context, String str, boolean z16, boolean z17, Runnable runnable) {
        this.f189829d = s3Var;
        this.f189830e = context;
        this.f189831f = str;
        this.f189832g = z16;
        this.f189833h = z17;
        this.f189834i = runnable;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() throws IllegalAccessException, InstantiationException, IOException, IllegalArgumentException, InvocationTargetException {
        List list;
        s3 s3Var = this.f189829d;
        if (s3Var == null || (list = s3Var.f190124a) == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            t3.h(this.f189830e, this.f189831f, (com.tencent.mm.storage.i8) it.next(), s3Var.f190125b, this.f189832g);
        }
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        pp2.o oVar;
        int i16;
        pp2.i iVar;
        s3 s3Var = this.f189829d;
        List list = s3Var.f190124a;
        if (list != null) {
            long size = list.size();
            long size2 = s3Var.f190124a.size() - j3.c(s3Var.f190124a);
            s3 s3Var2 = t3.f190173a;
            ah0.v.J(null, new wy4.l(5L, size, size2, s3Var2.f190130g, s3Var2.f190131h, s3Var2.f190132i));
        }
        List<com.tencent.mm.storage.i8> list2 = s3Var.f190124a;
        if (list2 != null) {
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = new LinkedList();
            for (com.tencent.mm.storage.i8 i8Var : list2) {
                if (i8Var.n2()) {
                    String strJ = i8Var.j();
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    rn0.q qVarU = rn0.q.u(strJ);
                    if (qVarU != null && (((i16 = qVarU.f347435i) == 51 || i16 == 129) && (iVar = (pp2.i) qVarU.x(pp2.i.class)) != null)) {
                        linkedList.add(new Pair(iVar.f329481b.getString(0), iVar.f329481b.getString(8)));
                    }
                    if (qVarU != null && qVarU.f347435i == 71 && (oVar = (pp2.o) qVarU.x(pp2.o.class)) != null) {
                        linkedList2.add(new Pair(oVar.f329520b.getString(0), oVar.f329520b.getString(7)));
                    }
                }
            }
            if (!com.tencent.mm.sdk.platformtools.x8.L0(linkedList)) {
                ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Ra(linkedList, false);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.L0(linkedList2)) {
                ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Ra(linkedList2, true);
            }
        }
        if (this.f189833h) {
            Runnable runnable = this.f189834i;
            if (runnable != null) {
                runnable.run();
            }
            WeakReference weakReference = s3Var.f190126c;
            if (weakReference != null && weakReference.get() != null) {
                ((rn0.i1) s3Var.f190126c.get()).z6(rn0.h1.trans);
            }
            s3Var.f190124a = null;
            s3Var.f190125b = false;
            s3Var.f190126c = null;
            s3Var.f190127d = null;
            s3Var.f190128e = null;
            s3Var.f190129f = null;
            t3.a();
        }
        return true;
    }
}
