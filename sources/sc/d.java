package sc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import ph5.c0;
import ph5.n0;

/* loaded from: classes11.dex */
public final class d {

    /* renamed from: b */
    public static final c f354658b = new c(null);

    /* renamed from: c */
    public static final g f354659c = h.a(b.f354657d);

    /* renamed from: a */
    public final List f354660a = new ArrayList();

    public d(i iVar) {
    }

    public final void a(a data) {
        o.g(data, "data");
        StringBuilder sb6 = new StringBuilder("addLiteApp:");
        String str = data.f354656a;
        sb6.append(str);
        rc.c.c("WxaLiteApp.LiteAppCrashReporter", sb6.toString(), new Object[0]);
        if (str.length() > 0) {
            ((ArrayList) this.f354660a).add(data);
        }
    }

    public final String b() {
        String str;
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder("#LiteAppScene=");
        List list = this.f354660a;
        a aVar = (a) n0.i0(list);
        if (aVar == null || (str = aVar.f354656a) == null) {
            str = "";
        }
        sb7.append(str);
        sb7.append('\n');
        sb6.append(sb7.toString());
        StringBuilder sb8 = new StringBuilder("#LiteAppExtraInfo=");
        StringBuilder sb9 = new StringBuilder();
        Iterator it = ((ArrayList) list).iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            sb9.append("(" + i16 + ':' + ((a) next).f354656a + ')');
            i16 = i17;
        }
        String string = sb9.toString();
        o.f(string, "toString(...)");
        sb8.append(string);
        sb6.append(sb8.toString());
        String string2 = sb6.toString();
        o.f(string2, "toString(...)");
        return string2;
    }

    public final void c(String appId) {
        int iNextIndex;
        o.g(appId, "appId");
        rc.c.c("WxaLiteApp.LiteAppCrashReporter", "removeLiteApp:".concat(appId), new Object[0]);
        List list = this.f354660a;
        ArrayList arrayList = (ArrayList) list;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            } else if (o.b(((a) listIterator.previous()).f354656a, appId)) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex != -1) {
            ((ArrayList) list).remove(iNextIndex);
        }
    }
}
