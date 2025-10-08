package m11;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.launching.n6;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class g extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ i f301954d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar) {
        super(1);
        this.f301954d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n6 it = (n6) obj;
        o.g(it, "it");
        i iVar = this.f301954d;
        iVar.a(4, "onSuccess");
        q11.c cVar = iVar.f301956a;
        ((q11.d) h9.Ma(q11.d.class)).delete(cVar, new String[0]);
        p11.b bVar = (p11.b) h9.Ma(p11.b.class);
        String str = cVar.field_appId;
        int i16 = cVar.field_version;
        int i17 = cVar.field_packageType;
        String str2 = cVar.field_packageKey;
        int i18 = cVar.field_reportId;
        bVar.getClass();
        p11.c cVar2 = new p11.c();
        cVar2.field_appId = str;
        cVar2.field_version = i16;
        cVar2.field_packageType = i17;
        cVar2.field_packageKey = str2;
        cVar2.field_reportId = i18;
        boolean z16 = bVar.get(cVar2, new String[0]);
        cVar2.field_source = 1;
        cVar2.field_hitCount = 0;
        m2.j("MicroMsg.AppBrand.PredownloadGetCodeStatStorage", "setSource(" + bVar.x0(cVar2) + "), applied:" + (z16 ? bVar.update(cVar2, new String[0]) : bVar.insert(cVar2)) + " update:" + z16, null);
        i.b(iVar, true);
        iVar.f301957b.invoke(Boolean.TRUE);
        return f0.f319900a;
    }
}
