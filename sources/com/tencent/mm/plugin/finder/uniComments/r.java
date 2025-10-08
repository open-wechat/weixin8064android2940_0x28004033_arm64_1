package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f122613d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f122614e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pj0.r f122615f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ fm2.d f122616g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(LinkedList linkedList, o0 o0Var, pj0.r rVar, fm2.d dVar) {
        super(0);
        this.f122613d = linkedList;
        this.f122614e = o0Var;
        this.f122615f = rVar;
        this.f122616g = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList level2Comments = this.f122613d;
        kotlin.jvm.internal.o.f(level2Comments, "$level2Comments");
        ArrayList arrayList = new ArrayList();
        Iterator it = level2Comments.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            o0 o0Var = this.f122614e;
            fm2.d dVar = this.f122616g;
            if (!zHasNext) {
                o0.b(o0Var, arrayList, dVar, true);
                this.f122615f.b(pj0.u.f327774f);
                return oh5.f0.f319900a;
            }
            FinderCommentInfo finderCommentInfo = (FinderCommentInfo) it.next();
            dm2.b bVar = dm2.b.f214996a;
            kotlin.jvm.internal.o.d(finderCommentInfo);
            if (o0Var.f122552m == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            arrayList.add(bVar.b(finderCommentInfo, r2.f222078f, dVar.getItemId()));
        }
    }
}
