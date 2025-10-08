package pw2;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f331289d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f331290e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, List list) {
        super(0);
        this.f331289d = jVar;
        this.f331290e = list;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f331289d;
        int itemCount = jVar.getItemCount();
        LinkedList linkedList = jVar.f331296g;
        List list = this.f331290e;
        linkedList.addAll(list);
        jVar.notifyItemRangeInserted(itemCount, list.size());
        return oh5.f0.f319900a;
    }
}
