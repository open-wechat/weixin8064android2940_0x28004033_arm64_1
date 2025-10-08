package v35;

import bv4.n0;
import com.tencent.mm.ui.k9;
import com.tencent.mm.ui.m9;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public final class p extends a {

    /* renamed from: f, reason: collision with root package name */
    public List f378093f;

    /* renamed from: g, reason: collision with root package name */
    public final m9 f378094g = new m9();

    /* renamed from: h, reason: collision with root package name */
    public final k9 f378095h = new m(this);

    @Override // v35.l
    public int h() {
        int i16 = u35.a.f369701g;
        return u35.a.f369707p;
    }

    @Override // v35.l
    public List i(nx4.c context, nx4.p talkerInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talkerInfo, "talkerInfo");
        HashSet hashSet = m9.f195954d;
        LinkedList<yi0.a> linkedListO0 = ((yi0.e) ((n40.k) ((o40.i) n0.c(o40.i.class))).aa()).O0(talkerInfo.f315289a);
        if (linkedListO0.size() <= 0) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (yi0.a aVar : linkedListO0) {
            kotlin.jvm.internal.o.d(aVar);
            linkedList.add(new u35.f(aVar));
        }
        this.f378093f = linkedListO0;
        return linkedList;
    }

    @Override // v35.a
    public void j0() {
    }

    @Override // v35.l
    public t35.c l(int i16, nx4.c ui6, com.tencent.mm.ui.tipsbar.d tipsBarContext) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        return new t35.p(ui6, tipsBarContext, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        this.f378094g.f195955a = this.f186947d.v();
        k9 k9Var = this.f378095h;
        HashSet hashSet = m9.f195954d;
        if (hashSet != null) {
            hashSet.add(k9Var);
        }
        ah0.v.N("LiveTipsBarProcessor", new o(this));
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        k9 k9Var = this.f378095h;
        HashSet hashSet = m9.f195954d;
        if (hashSet != null) {
            hashSet.remove(k9Var);
        }
        ah0.v.N("LiveTipsBarProcessor", new n(this));
    }
}
