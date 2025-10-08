package p32;

import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.o61;

/* loaded from: classes6.dex */
public final class j extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ k f324091d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(1);
        this.f324091d = kVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o61 it = (o61) obj;
        o.g(it, "it");
        m2.j("ConfigItem", "[ServerExptConfig] addFinderInitListener", null);
        k kVar = this.f324091d;
        kVar.a();
        di5.a aVar = kVar.f324078c;
        if (aVar != null) {
            aVar.invoke();
        }
        return f0.f319900a;
    }
}
