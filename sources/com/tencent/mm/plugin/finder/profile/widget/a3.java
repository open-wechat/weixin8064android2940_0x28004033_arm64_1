package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import dz0.qa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;
import wq4.kt1;
import wq4.ms0;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class a3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public boolean f117616d;

    /* renamed from: e, reason: collision with root package name */
    public int f117617e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v2 f117618f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n3 f117619g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b4 f117620h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(v2 v2Var, n3 n3Var, b4 b4Var, Continuation continuation) {
        super(2, continuation);
        this.f117618f = v2Var;
        this.f117619g = n3Var;
        this.f117620h = b4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a3(this.f117618f, this.f117619g, this.f117620h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean z16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f117617e;
        v2 v2Var = this.f117618f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z17 = v2Var.f117910a.getBoolean(15);
            this.f117616d = z17;
            this.f117617e = 1;
            n3 n3Var = this.f117619g;
            n3Var.getClass();
            th5.n nVar = new th5.n(uh5.f.b(this));
            s00.o0 o0Var = (s00.o0) bv4.n0.c(s00.o0.class);
            ms0 ms0Var = new ms0();
            kt1 kt1Var = new kt1();
            rv1 rv1Var = v2Var.f117910a;
            kt1Var.set(0, rv1Var.getString(4));
            kt1Var.set(3, Integer.valueOf(rv1Var.getBoolean(15) ? 2 : 1));
            ms0Var.set(0, 10);
            ms0Var.set(1, com.tencent.mm.protobuf.g.b(kt1Var.toByteArray()));
            ma5.g gVarJ = ((com.tencent.mm.feature.finder.live.a) o0Var).aa(0L, 0L, 7, ms0Var).j();
            gVarJ.K(new x2(nVar));
            Context context = n3Var.f117776f;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) context);
            if (nVar.a() == aVar) {
                return aVar;
            }
            z16 = z17;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z16 = this.f117616d;
            ResultKt.throwOnFailure(obj);
        }
        String string = v2Var.f117910a.getString(4);
        if (string == null) {
            string = "";
        }
        boolean z18 = !z16;
        b4 b4Var = this.f117620h;
        List list = b4Var.f117641n;
        if (z18) {
            int i17 = ((v2) ph5.n0.V(list)).f117910a.getBoolean(15) ? R.string.nex : R.string.f47259nf5;
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            u7.h(context2, context2.getString(i17));
        } else {
            Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            u7.m(context3, context3.getString(R.string.new_res_0x7f101bee));
        }
        b4Var.f117648u = true;
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() > 1) {
            ph5.g0.t(arrayList, new a4());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            rv1 rv1Var2 = ((v2) it.next()).f117910a;
            rv1Var2.set(15, Boolean.valueOf(kotlin.jvm.internal.o.b(rv1Var2.getString(4), string) && z18));
            if (rv1Var2.getBoolean(15)) {
                arrayList2.add(0, new v2(b4Var, rv1Var2));
            } else {
                arrayList2.add(new v2(b4Var, rv1Var2));
            }
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        b4Var.e();
        LinkedList linkedList = new LinkedList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            linkedList.add(((v2) it5.next()).f117910a);
        }
        ((f12.a1) ((qa) bv4.n0.c(qa.class))).getClass();
        List list2 = com.tencent.mm.plugin.finder.feed.model.j1.f102219d;
        list2.clear();
        list2.addAll(linkedList);
        return oh5.f0.f319900a;
    }
}
