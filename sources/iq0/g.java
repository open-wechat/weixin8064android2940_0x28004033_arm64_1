package iq0;

import com.tencent.maas.material.MJMaterialInfo;

/* loaded from: classes5.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f271950d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str) {
        super(1);
        this.f271950d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMaterialInfo it = (MJMaterialInfo) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it.f29674b, this.f271950d));
    }
}
