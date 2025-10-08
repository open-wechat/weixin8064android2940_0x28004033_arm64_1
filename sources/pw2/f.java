package pw2;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f331270d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ iw2.i f331271e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(j jVar, iw2.i iVar) {
        super(0);
        this.f331270d = jVar;
        this.f331271e = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f331270d;
        LinkedList linkedList = jVar.f331296g;
        iw2.i iVar = this.f331271e;
        int iIndexOf = linkedList.indexOf(iVar);
        LinkedList linkedList2 = jVar.f331296g;
        if (iIndexOf >= 0) {
            linkedList2.remove(iIndexOf);
            jVar.notifyItemRemoved(iIndexOf);
        }
        linkedList2.add(0, iVar);
        jVar.notifyItemInserted(0);
        return oh5.f0.f319900a;
    }
}
