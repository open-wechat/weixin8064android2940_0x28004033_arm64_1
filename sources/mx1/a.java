package mx1;

import iw1.j0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class a implements ie0.d {
    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        if (o.b(str, "com/tencent/mm/ui/chatting/ChattingUIFragment") && str2 != null) {
            switch (str2.hashCode()) {
                case -1799985168:
                    if (str2.equals("onEnterBegin") && o.b(str3, "()V") && !b.f307471b) {
                        synchronized (b.f307470a) {
                            Iterator it = ((ArrayList) b.f307474e).iterator();
                            while (it.hasNext()) {
                                c cVar = (c) ((m) it.next());
                                cVar.getClass();
                                d.a(cVar.f307477a, 1, System.currentTimeMillis());
                            }
                        }
                        b.f307472c = true;
                        return;
                    }
                    return;
                case -1427566836:
                    if (str2.equals("onExitBegin") && o.b(str3, "()V") && !b.f307471b) {
                        synchronized (b.f307470a) {
                            Iterator it5 = ((ArrayList) b.f307474e).iterator();
                            while (it5.hasNext()) {
                                c cVar2 = (c) ((m) it5.next());
                                cVar2.getClass();
                                d.a(cVar2.f307477a, 4, System.currentTimeMillis());
                            }
                        }
                        b.f307473d = true;
                        return;
                    }
                    return;
                case -112389456:
                    if (str2.equals("doAttach") && o.b(str3, "(Landroid/content/Context;)V")) {
                        b.f307471b = true;
                        return;
                    }
                    return;
                case 20863998:
                    if (str2.equals("onExitEnd") && o.b(str3, "()V")) {
                        b.f307471b = false;
                        Iterator it6 = b.f307475f.iterator();
                        while (it6.hasNext()) {
                            ((j0) it6.next()).N(obj);
                        }
                        return;
                    }
                    return;
                case 360443032:
                    if (str2.equals("doResume") && o.b(str3, "()V") && !b.f307471b) {
                        if (b.f307472c) {
                            b.f307472c = false;
                            return;
                        }
                        synchronized (b.f307470a) {
                            Iterator it7 = ((ArrayList) b.f307474e).iterator();
                            while (it7.hasNext()) {
                                c cVar3 = (c) ((m) it7.next());
                                cVar3.getClass();
                                d.a(cVar3.f307477a, 2, System.currentTimeMillis());
                            }
                        }
                        return;
                    }
                    return;
                case 1810778155:
                    if (str2.equals("doPause") && o.b(str3, "()V") && !b.f307471b) {
                        if (b.f307473d) {
                            b.f307473d = false;
                            return;
                        }
                        synchronized (b.f307470a) {
                            Iterator it8 = ((ArrayList) b.f307474e).iterator();
                            while (it8.hasNext()) {
                                c cVar4 = (c) ((m) it8.next());
                                cVar4.getClass();
                                d.a(cVar4.f307477a, 3, System.currentTimeMillis());
                            }
                        }
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }
}
