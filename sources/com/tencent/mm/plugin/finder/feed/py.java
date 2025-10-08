package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.MMActivity;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class py extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ qy f102908d;

    /* renamed from: e */
    public final /* synthetic */ CopyOnWriteArrayList f102909e;

    /* renamed from: f */
    public final /* synthetic */ List f102910f;

    /* renamed from: g */
    public final /* synthetic */ l75.a f102911g;

    /* renamed from: h */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.f f102912h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py(qy qyVar, CopyOnWriteArrayList copyOnWriteArrayList, List list, l75.a aVar, com.tencent.mm.plugin.finder.feed.model.f fVar) {
        super(0);
        this.f102908d = qyVar;
        this.f102909e = copyOnWriteArrayList;
        this.f102910f = list;
        this.f102911g = aVar;
        this.f102912h = fVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        int i16;
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        qy qyVar = this.f102908d;
        f3Var.Fd(qyVar.f103015b.D0(), "StartCgi");
        Iterator it = this.f102909e.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i16 = qyVar.f103017d;
            if (!zHasNext) {
                break;
            }
            ((f73.a) it.next()).b(i16);
        }
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Fd(qyVar.f103015b.D0(), "StartCgi");
        MMActivity context = qyVar.f103014a;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null) {
            al2 al2VarJ3 = jzVar.J3();
            int i17 = jzVar.f126823d;
            com.tencent.mm.plugin.finder.extension.reddot.p9 p9Var = com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a;
            if (i16 == 1) {
                p9Var.h(2, al2VarJ3, i17, false);
            } else if (i16 == 3) {
                p9Var.g(2, al2VarJ3, i17, false);
            } else if (i16 == 4) {
                p9Var.j(2, al2VarJ3, i17, false);
            }
        }
        boolean zBooleanValue = ((Boolean) a20.f118939a.l0().p()).booleanValue();
        qyVar.f103018e.g(this.f102910f, this.f102911g, this.f102912h, zBooleanValue);
        return oh5.f0.f319900a;
    }
}
