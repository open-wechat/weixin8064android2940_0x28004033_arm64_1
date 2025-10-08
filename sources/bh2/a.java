package bh2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import wq4.m50;
import wq4.o22;
import wq4.p22;

/* loaded from: classes9.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f15875d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f15876e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f15877f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ fc5.e f15878g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p22 f15879h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i16, int i17, com.tencent.mm.protobuf.g gVar, fc5.e eVar, p22 p22Var) {
        super(0);
        this.f15875d = i16;
        this.f15876e = i17;
        this.f15877f = gVar;
        this.f15878g = eVar;
        this.f15879h = p22Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f15875d;
        int i17 = this.f15876e;
        com.tencent.mm.protobuf.g gVar = this.f15877f;
        LinkedList linkedList = new LinkedList();
        m50 m50Var = new m50();
        m50Var.set(0, Integer.valueOf(this.f15876e));
        p22 p22Var = this.f15879h;
        m50Var.set(1, p22Var.f407003n);
        ArrayList arrayList = new ArrayList();
        LinkedList card_list = p22Var.f407000h;
        o.f(card_list, "card_list");
        Iterator it = card_list.iterator();
        while (it.hasNext()) {
            FinderObject finderObject = (FinderObject) ((o22) it.next()).getCustom(2);
            if (finderObject != null && finderObject.getId() != 0) {
                arrayList.add(Long.valueOf(finderObject.getId()));
            }
        }
        m50Var.getList(2).addAll(arrayList);
        m50Var.set(3, Integer.valueOf(card_list.size()));
        linkedList.add(m50Var);
        return new zg2.b(new zg2.a(i16, i17, gVar, "", linkedList, 135, 0L, null, null, 0, 0.0f, this.f15878g == fc5.e.f227798e, null, null, null, false, 63424, null), null, null, 6, null);
    }
}
