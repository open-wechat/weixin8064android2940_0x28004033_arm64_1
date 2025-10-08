package rn0;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public final class g extends h {

    /* renamed from: b, reason: collision with root package name */
    public int f347274b;

    /* renamed from: c, reason: collision with root package name */
    public String f347275c = "";

    @Override // rn0.h
    public h a() {
        g gVar = new g();
        gVar.f347274b = this.f347274b;
        gVar.f347275c = this.f347275c;
        return gVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        int i18 = this.f347274b;
        sb6.append("<mpsharetrace>");
        sb6.append("<hasfinderelement>");
        sb6.append(i18);
        sb6.append("</hasfinderelement>");
        sb6.append("<lastgmsgid>");
        sb6.append(x8.p(this.f347275c));
        sb6.append("</lastgmsgid>");
        sb6.append("</mpsharetrace>");
    }

    @Override // rn0.h
    public void d(Map values, q qVar) {
        kotlin.jvm.internal.o.g(values, "values");
        this.f347274b = x8.O((String) values.get(".msg.appmsg.mpsharetrace.hasfinderelement"), 0);
        String str = (String) values.get(".msg.appmsg.mpsharetrace.lastgmsgid");
        if (str == null) {
            str = "";
        }
        this.f347275c = str;
    }
}
