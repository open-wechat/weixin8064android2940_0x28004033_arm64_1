package xy0;

import com.tencent.mm.ui.kk;
import java.text.ParseException;

/* loaded from: classes14.dex */
public class f implements wy0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f428317a;

    public f(g gVar) {
        this.f428317a = gVar;
    }

    public void a() throws ParseException {
        g gVar = this.f428317a;
        try {
            gVar.f428309g.f387156c.a(n.C.parse(gVar.f428318p.d()));
        } catch (ParseException e16) {
            kk.d(gVar.f428320r, e16, "", new Object[0]);
        }
    }
}
