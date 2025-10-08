package ke0;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.y2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import q44.q;
import rg0.j1;
import x20.j;
import x20.k;
import zq.n;
import zq.o;

/* loaded from: classes11.dex */
public class b extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f288770a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, Looper looper) {
        super(looper);
        this.f288770a = aVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        final int i16;
        if (message.what == 0) {
            Object obj = message.obj;
            if (obj instanceof c) {
                c cVar = (c) obj;
                y2 y2Var = cVar.f288772b;
                ArrayList arrayList = null;
                a aVar = this.f288770a;
                final String str = cVar.f288774d;
                final int i17 = cVar.f288773c;
                if (y2Var == null) {
                    ArrayList arrayList2 = aVar.f288767b;
                    Iterator it = arrayList2.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        i16 = cVar.f288771a;
                        if (!zHasNext) {
                            break;
                        }
                        WeakReference weakReference = (WeakReference) it.next();
                        if (weakReference == null || weakReference.get() == null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(weakReference);
                        } else {
                            ((j) weakReference.get()).b(i16, i17, str);
                        }
                    }
                    zq.g.b(k.class, new o(i16, i17, str) { // from class: ke0.a$$a
                        @Override // zq.o
                        public final boolean a(n nVar) {
                            ((q) ((k) nVar)).getClass();
                            j1.u().d().x(y2.USERINFO_TEXT_STATUS_LAST_MARK_READ_TIME_LONG_SYNC, Long.valueOf(System.currentTimeMillis()));
                            m2.j("MicroMsg.TextStatus.PluginTextStatus", "bradge mark read", null);
                            return false;
                        }
                    });
                    if (arrayList != null) {
                        Iterator it5 = arrayList.iterator();
                        while (it5.hasNext()) {
                            arrayList2.remove((WeakReference) it5.next());
                        }
                        arrayList.clear();
                        return;
                    }
                    return;
                }
                ArrayList arrayList3 = aVar.f288767b;
                Iterator it6 = arrayList3.iterator();
                while (it6.hasNext()) {
                    WeakReference weakReference2 = (WeakReference) it6.next();
                    if (weakReference2 == null || weakReference2.get() == null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(weakReference2);
                    } else {
                        ((j) weakReference2.get()).a(y2Var, i17, str);
                    }
                }
                Iterator it7 = ((zq.e) ((zq.c) zq.g.f(k.class)).all()).iterator();
                while (true) {
                    zq.f fVar = (zq.f) it7;
                    if (!fVar.hasNext()) {
                        break;
                    }
                    zq.q qVar = (zq.q) fVar.next();
                    if (zq.g.d(zq.g.f446839c, qVar)) {
                        ((k) ((n) qVar.get())).getClass();
                    }
                }
                if (arrayList != null) {
                    Iterator it8 = arrayList.iterator();
                    while (it8.hasNext()) {
                        arrayList3.remove((WeakReference) it8.next());
                    }
                    arrayList.clear();
                }
            }
        }
    }
}
