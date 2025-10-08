package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import wq4.al2;

/* loaded from: classes2.dex */
public final class ru implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tu f98789d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ su f98790e;

    public ru(tu tuVar, su suVar) {
        this.f98789d = tuVar;
        this.f98790e = suVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tu tuVar = this.f98789d;
        View view = tuVar.f98949v;
        if (view != null) {
            boolean zN = tu.n(tuVar, view);
            su suVar = this.f98790e;
            boolean z16 = suVar.f98858d;
            ut utVar = tuVar.f98950w;
            if (!z16 && zN) {
                suVar.f98858d = true;
                utVar.f99036c = System.currentTimeMillis();
                return;
            }
            if (!z16 || zN) {
                return;
            }
            suVar.f98858d = false;
            com.tencent.mm.plugin.finder.feed.kr krVar = utVar.f99034a;
            if (krVar != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - utVar.f99036c;
                int iIndexOf = tuVar.f98935e.C.getDataListJustForAdapter().indexOf(krVar);
                fk2.l4 l4Var = fk2.l4.f230460a;
                String string = krVar.f101352d.getString(1);
                if (string == null) {
                    string = "";
                }
                String str = string;
                al2 al2Var = tuVar.f98938h;
                if (al2Var != null) {
                    l4Var.a(str, krVar, iIndexOf, jCurrentTimeMillis, al2Var);
                } else {
                    kotlin.jvm.internal.o.o("contextObj");
                    throw null;
                }
            }
        }
    }
}
