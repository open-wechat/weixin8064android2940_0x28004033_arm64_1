package q6;

import android.net.Uri;
import kotlin.jvm.internal.o;
import pl5.j0;
import pl5.k0;

/* loaded from: classes12.dex */
public final class k extends j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(pl5.m callFactory) {
        super(callFactory);
        o.g(callFactory, "callFactory");
    }

    @Override // q6.j, q6.g
    public boolean a(Object obj) {
        Uri data = (Uri) obj;
        o.g(data, "data");
        return o.b(data.getScheme(), "http") || o.b(data.getScheme(), "https");
    }

    @Override // q6.g
    public String c(Object obj) {
        Uri data = (Uri) obj;
        o.g(data, "data");
        String string = data.toString();
        o.f(string, "data.toString()");
        return string;
    }

    @Override // q6.j
    public k0 e(Object obj) throws NumberFormatException {
        Uri uri = (Uri) obj;
        o.g(uri, "<this>");
        String string = uri.toString();
        j0 j0Var = new j0();
        j0Var.b(null, string);
        return j0Var.a();
    }
}
