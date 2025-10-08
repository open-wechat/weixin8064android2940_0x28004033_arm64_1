package pw2;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f331285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ iw2.i f331286e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, iw2.i iVar) {
        super(0);
        this.f331285d = jVar;
        this.f331286e = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f331285d;
        LinkedList linkedList = jVar.f331296g;
        iw2.i iVar = this.f331286e;
        int iIndexOf = linkedList.indexOf(iVar);
        if (iIndexOf >= 0) {
            jVar.f331296g.set(iIndexOf, iVar);
            jVar.notifyItemChanged(iIndexOf);
        }
        return oh5.f0.f319900a;
    }
}
