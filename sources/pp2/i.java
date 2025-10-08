package pp2;

import java.util.Map;
import wq4.um2;

/* loaded from: classes4.dex */
public final class i extends rn0.h {

    /* renamed from: b */
    public um2 f329481b = new um2();

    @Override // rn0.h
    public rn0.h a() {
        i iVar = new i();
        iVar.f329481b = this.f329481b;
        return iVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        sb6.append(h4.f(this.f329481b));
    }

    @Override // rn0.h
    public void d(Map values, rn0.q content) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(content, "content");
        this.f329481b = h4.k(".msg.appmsg", values);
    }

    public final String f() {
        String string;
        String string2 = this.f329481b.getString(16);
        if ((string2 == null || string2.length() == 0) || kotlin.jvm.internal.o.b("null", this.f329481b.getString(16))) {
            string = this.f329481b.getString(3);
            if (string == null) {
                return "";
            }
        } else {
            string = this.f329481b.getString(16);
            if (string == null) {
                return "";
            }
        }
        return string;
    }

    public final String g() {
        String string;
        String string2 = this.f329481b.getString(15);
        if ((string2 == null || string2.length() == 0) || kotlin.jvm.internal.o.b("null", this.f329481b.getString(15))) {
            string = this.f329481b.getString(2);
            if (string == null) {
                return "";
            }
        } else {
            string = this.f329481b.getString(15);
            if (string == null) {
                return "";
            }
        }
        return string;
    }

    public final um2 h() {
        return this.f329481b;
    }
}
