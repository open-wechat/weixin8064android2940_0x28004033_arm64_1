package p32;

import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.o61;

/* loaded from: classes6.dex */
public final class b extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ c f324080d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(1);
        this.f324080d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o61 it = (o61) obj;
        o.g(it, "it");
        m2.j("ConfigItem", "[FinderConfigItem] addFinderInitListener", null);
        c cVar = this.f324080d;
        cVar.f324082f = it;
        cVar.a();
        di5.a aVar = cVar.f324078c;
        if (aVar != null) {
            aVar.invoke();
        }
        return f0.f319900a;
    }
}
