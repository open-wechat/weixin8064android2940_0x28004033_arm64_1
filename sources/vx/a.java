package vx;

import di5.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.d0;

/* loaded from: classes10.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f387049d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(l lVar) {
        super(1);
        this.f387049d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List allAddress = (List) obj;
        o.g(allAddress, "allAddress");
        ArrayList arrayList = new ArrayList(d0.q(allAddress, 10));
        Iterator it = allAddress.iterator();
        while (it.hasNext()) {
            arrayList.add(g.a((q01.b) it.next()));
        }
        this.f387049d.invoke(Result.m310boximpl(Result.m311constructorimpl(arrayList)));
        return f0.f319900a;
    }
}
