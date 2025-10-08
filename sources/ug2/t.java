package ug2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import sf2.j5;
import wq4.o22;
import wq4.p22;

/* loaded from: classes2.dex */
public final class t implements j5, vg2.a, xg2.a {

    /* renamed from: d */
    public final p22 f372874d;

    /* renamed from: e */
    public final ArrayList f372875e;

    public t(p22 container) {
        kotlin.jvm.internal.o.g(container, "container");
        this.f372874d = container;
        this.f372875e = new ArrayList();
    }

    @Override // vg2.a
    public com.tencent.mm.protobuf.g a() {
        return this.f372874d.f407003n;
    }

    @Override // vg2.a
    public void b(int i16) {
        this.f372874d.f407001i = i16;
    }

    @Override // vg2.a
    public int c() {
        return this.f372875e.size();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof t) && ((t) obj).f372874d.f406996d == this.f372874d.f406996d) ? 0 : -1;
    }

    @Override // xg2.a
    public p22 e() {
        return this.f372874d;
    }

    @Override // vg2.a
    public void f(com.tencent.mm.protobuf.g gVar) {
        this.f372874d.f407003n = gVar;
    }

    @Override // vg2.a
    public List g() {
        ArrayList arrayList = new ArrayList();
        LinkedList card_list = this.f372874d.f407000h;
        kotlin.jvm.internal.o.f(card_list, "card_list");
        Iterator it = card_list.iterator();
        while (it.hasNext()) {
            FinderObject finderObject = (FinderObject) ((o22) it.next()).getCustom(2);
            if (finderObject != null) {
                arrayList.add(Long.valueOf(finderObject.getId()));
            }
        }
        return arrayList;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f372874d.f406996d;
    }

    @Override // c75.c
    public int h() {
        return 8;
    }

    @Override // vg2.a
    public int i() {
        return this.f372874d.f406996d;
    }
}
