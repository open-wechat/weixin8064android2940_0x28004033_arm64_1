package jf2;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import fk2.f3;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import s65.m0;
import sf2.e3;
import wk5.i0;
import wq4.y72;

/* loaded from: classes2.dex */
public final class m extends m0 {

    /* renamed from: a */
    public final HashSet f279638a = new HashSet();

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        e3 e3Var;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        HashSet hashSet = new HashSet();
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            h3 h3Var = (h3) it.next();
            s0 s0Var = h3Var instanceof s0 ? (s0) h3Var : null;
            if (s0Var != null && (e3Var = (e3) s0Var.f20435i) != null) {
                y72 y72Var = e3Var.f355329d;
                FinderContact finderContact = y72Var.f414971d;
                String username = finderContact != null ? finderContact.getUsername() : null;
                if (!(username == null || username.length() == 0) && !hashSet.contains(username)) {
                    hashSet.add(username);
                    lf0.g gVar = new lf0.g();
                    FinderContact finderContact2 = y72Var.f414971d;
                    gVar.h("finderusername", finderContact2 != null ? finderContact2.getUsername() : null);
                    gVar.h("tabtype", "\u4f1a\u5458\u4e13\u533a");
                    bv4.m mVarC = n0.c(f3.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    Context context = s0Var.f20431e;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    String string = gVar.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    f3.Mc((f3) mVarC, context, 16L, 2L, false, 0, 0, i0.r(string, ",", ";", false), 56, null);
                }
            }
        }
        HashSet hashSet2 = this.f279638a;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
    }
}
