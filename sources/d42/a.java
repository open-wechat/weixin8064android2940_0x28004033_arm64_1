package d42;

import j42.g0;
import java.util.LinkedList;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.m31;

/* loaded from: classes2.dex */
public final class a extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f208075d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar) {
        super(1);
        this.f208075d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        if (fVar2 != null && fVar2.f66520a == 0 && fVar2.f66521b == 0 && (fVar = fVar2.f66523d) != null) {
            LinkedList list = ((m31) fVar).getList(2);
            kotlin.jvm.internal.o.f(list, "getEpisode_range_list(...)");
            g gVar = this.f208075d;
            gVar.f208089w = g0.a(list, gVar.f208088v);
        }
        return f0.f319900a;
    }
}
