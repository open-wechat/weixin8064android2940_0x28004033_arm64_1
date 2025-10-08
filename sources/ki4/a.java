package ki4;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes9.dex */
public final class a implements fi4.a {

    /* renamed from: a */
    public final List f290345a;

    /* renamed from: b */
    public final String f290346b;

    /* renamed from: c */
    public int f290347c;

    public a(y session, Context context) {
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(context, "context");
        ArrayList arrayList = new ArrayList();
        this.f290345a = arrayList;
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f290346b = string;
        this.f290347c = 3;
        arrayList.add(new b(this, (i0) ((oh5.n) session.f290473e).getValue(), session));
    }

    @Override // fi4.c
    public void a() {
        Iterator it = ((ArrayList) this.f290345a).iterator();
        while (it.hasNext()) {
            b bVar = (b) ((fi4.b) it.next());
            gi4.k kVar = bVar.f290349b.f229610b;
            hi4.c cVarA = bVar.a(hi4.d.f262000e);
            kVar.getClass();
            cVarA.toString();
            kVar.b(cVarA);
        }
    }

    @Override // fi4.c
    public void c(int i16) {
        this.f290347c = i16;
        int i17 = 0;
        for (Object obj : this.f290345a) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            ((b) ((fi4.b) obj)).f290350c = i18;
            i17 = i18;
        }
    }
}
