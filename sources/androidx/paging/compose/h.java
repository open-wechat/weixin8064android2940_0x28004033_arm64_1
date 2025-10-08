package androidx.paging.compose;

import di5.l;
import di5.p;
import j1.p4;
import kotlin.jvm.internal.q;
import z4.u0;

/* loaded from: classes12.dex */
public final class h extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f7399d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f7400e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(e eVar, p pVar) {
        super(1);
        this.f7399d = eVar;
        this.f7400e = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Object obj2 = ((u0) ((p4) this.f7399d.f7392b).getValue()).get(iIntValue);
        return obj2 == null ? new PagingPlaceholderKey(iIntValue) : this.f7400e.invoke(Integer.valueOf(iIntValue), obj2);
    }
}
