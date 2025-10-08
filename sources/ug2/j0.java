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
public final class j0 implements j5, vg2.a, xg2.a {

    /* renamed from: d, reason: collision with root package name */
    public final p22 f372855d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f372856e;

    /* renamed from: f, reason: collision with root package name */
    public di5.l f372857f;

    public j0(p22 container) {
        kotlin.jvm.internal.o.g(container, "container");
        this.f372855d = container;
        this.f372856e = new ArrayList();
    }

    @Override // vg2.a
    public com.tencent.mm.protobuf.g a() {
        return this.f372855d.f407003n;
    }

    @Override // vg2.a
    public void b(int i16) {
        this.f372855d.f407001i = i16;
    }

    @Override // vg2.a
    public int c() {
        return this.f372856e.size();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof j0) && ((j0) obj).f372855d.f406996d == this.f372855d.f406996d) ? 0 : -1;
    }

    @Override // xg2.a
    public p22 e() {
        return this.f372855d;
    }

    @Override // vg2.a
    public void f(com.tencent.mm.protobuf.g gVar) {
        this.f372855d.f407003n = gVar;
    }

    @Override // vg2.a
    public List g() {
        ArrayList arrayList = new ArrayList();
        LinkedList card_list = this.f372855d.f407000h;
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
        return this.f372855d.f406996d;
    }

    @Override // c75.c
    public int h() {
        return 3;
    }

    @Override // vg2.a
    public int i() {
        return this.f372855d.f406996d;
    }
}
