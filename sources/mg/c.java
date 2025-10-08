package mg;

import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.magicbrush.a f304852d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(com.tencent.magicbrush.a aVar) {
        super(0);
        this.f304852d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.magicbrush.a aVar = this.f304852d;
        return Boolean.valueOf(aVar.c() > 0 && aVar.b() > 0);
    }
}
