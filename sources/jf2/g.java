package jf2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import c75.x;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.protocal.protobuf.FinderContact;
import fk2.f3;
import sf2.e3;
import wk5.i0;
import wq4.y72;

/* loaded from: classes2.dex */
public final class g implements x {

    /* renamed from: d */
    public final /* synthetic */ i f279625d;

    public g(i iVar) {
        this.f279625d = iVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        String username;
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        DataBuffer<T> dataListJustForAdapter = this.f279625d.f279627d.getDataListJustForAdapter();
        if (i16 >= 0 && i16 < dataListJustForAdapter.size()) {
            Object obj = dataListJustForAdapter.get(i16);
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderMemberCardData");
            e3 e3Var = (e3) obj;
            Intent intent = new Intent();
            e3Var.f355329d.f414975h = null;
            e3Var.f355330e = null;
            adapter.notifyItemChanged(i16);
            intent.putExtra("key_member_inlet_source", 8);
            j0 j0Var = (j0) n0.c(j0.class);
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            y72 y72Var = e3Var.f355329d;
            FinderContact finderContact = y72Var.f414971d;
            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            j0Var.Sf(context, intent, username, 0, 0);
            lf0.g gVar = new lf0.g();
            FinderContact finderContact2 = y72Var.f414971d;
            gVar.h("finderusername", finderContact2 != null ? finderContact2.getUsername() : null);
            gVar.h("tabtype", "\u4f1a\u5458\u4e13\u533a");
            bv4.m mVarC = n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            f3 f3Var = (f3) mVarC;
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            f3.Mc(f3Var, context, 16L, 1L, false, 0, 0, i0.r(string, ",", ";", false), 56, null);
        }
    }
}
