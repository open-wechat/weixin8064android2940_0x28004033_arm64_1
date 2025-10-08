package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f122647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q3 f122648e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pj0.r f122649f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ fm2.i f122650g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(LinkedList linkedList, q3 q3Var, pj0.r rVar, fm2.i iVar) {
        super(0);
        this.f122647d = linkedList;
        this.f122648e = q3Var;
        this.f122649f = rVar;
        this.f122650g = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList level2Comments = this.f122647d;
        kotlin.jvm.internal.o.f(level2Comments, "$level2Comments");
        ArrayList arrayList = new ArrayList();
        Iterator it = level2Comments.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            q3 q3Var = this.f122648e;
            fm2.i iVar = this.f122650g;
            if (!zHasNext) {
                q3.f(q3Var, arrayList, iVar, true);
                this.f122649f.b(pj0.u.f327774f);
                return oh5.f0.f319900a;
            }
            FinderCommentInfo finderCommentInfo = (FinderCommentInfo) it.next();
            dm2.c cVar = dm2.c.f214997a;
            kotlin.jvm.internal.o.d(finderCommentInfo);
            if (q3Var.f122595h == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            arrayList.add(cVar.b(finderCommentInfo, r2.f222085f, iVar.getItemId()));
        }
    }
}
