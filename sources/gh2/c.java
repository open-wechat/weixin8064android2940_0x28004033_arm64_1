package gh2;

import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protocal.protobuf.FinderObject;
import d05.u;
import dz0.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import sf2.j5;
import wq4.ac2;
import wq4.o22;
import wq4.p22;

/* loaded from: classes9.dex */
public final class c implements j5, vg2.a {

    /* renamed from: d */
    public final p22 f247117d;

    /* renamed from: e */
    public final ArrayList f247118e;

    /* renamed from: f */
    public int f247119f;

    /* renamed from: g */
    public final dh2.b f247120g;

    public c(p22 container) {
        o.g(container, "container");
        this.f247117d = container;
        this.f247118e = new ArrayList();
        this.f247119f = -1;
        c1 c1VarA = u.f207372a.e(w6.class).a(dh2.b.class);
        o.f(c1VarA, "get(...)");
        this.f247120g = (dh2.b) c1VarA;
    }

    @Override // vg2.a
    public g a() {
        return this.f247117d.f407003n;
    }

    @Override // vg2.a
    public void b(int i16) {
        this.f247117d.f407001i = i16;
    }

    @Override // vg2.a
    public int c() {
        return this.f247118e.size();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return ((obj instanceof c) && ((c) obj).f247117d.f406996d == this.f247117d.f406996d) ? 0 : -1;
    }

    public final void e(int i16, b convertData, ac2 ac2Var) {
        o.g(convertData, "convertData");
        this.f247120g.B3(i16, 0, 0, 0, 0, convertData.f247116e, ac2Var != null ? ac2Var.getByteString(6) : null, ac2Var);
    }

    @Override // vg2.a
    public void f(g gVar) {
        this.f247117d.f407003n = gVar;
    }

    @Override // vg2.a
    public List g() {
        ArrayList arrayList = new ArrayList();
        LinkedList card_list = this.f247117d.f407000h;
        o.f(card_list, "card_list");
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
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return -4998;
    }

    @Override // vg2.a
    public int i() {
        return this.f247117d.f406996d;
    }
}
