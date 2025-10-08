package ed3;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.g9;
import com.tencent.mm.storage.h9;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nl.w;
import nt0.f8;
import r53.i3;
import r53.j4;
import s53.j0;
import wq4.b4;
import yy0.j1;

/* loaded from: classes7.dex */
public class m implements j4 {

    /* renamed from: d, reason: collision with root package name */
    public static final List f220529d = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f220530a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f220531b;

    /* renamed from: c, reason: collision with root package name */
    public final List f220532c;

    public m(boolean z16) {
        this.f220530a = false;
        this.f220531b = false;
        this.f220532c = new LinkedList();
        this.f220530a = z16;
        this.f220531b = false;
        this.f220532c = new LinkedList();
    }

    @Override // r53.j4
    public void a(i8 i8Var, b4 b4Var) {
        String strSubstring;
        w.e("newMsgSync");
        if (this.f220530a) {
            m2.j("MicroMsg.SyncMessageNotifier", "mDummy is true, do nothing and return.", null);
            w.f("dummy");
            return;
        }
        List list = f220529d;
        synchronized (list) {
            if (((ArrayList) list).isEmpty()) {
                m2.j("MicroMsg.SyncMessageNotifier", "no notifiers, ignore", null);
                w.f("noNotifier");
                return;
            }
            if (i8Var.J0() != 0 || i8Var.S0() == 4) {
                m2.j("MicroMsg.SyncMessageNotifier", "not new msg, ignore", null);
                w.f("notNewMsg");
                return;
            }
            String strG = j1.g(b4Var.f395284e);
            j0 j0VarNa = ((u1) ((i3) rg0.j1.s(i3.class))).Na();
            int iIndexOf = strG.indexOf("@");
            if (iIndexOf >= 0) {
                strG.substring(0, iIndexOf);
                strSubstring = strG.substring(iIndexOf);
            } else {
                strSubstring = "";
            }
            if (strSubstring == null) {
                strSubstring = "";
            }
            g9 g9VarE0 = ((h9) j0VarNa).e0(strSubstring);
            if (g9VarE0 != null) {
                if (!((g9VarE0.f183414d & 2) != 0)) {
                    w.f("roleMute");
                    return;
                }
            }
            if (this.f220531b) {
                ((LinkedList) this.f220532c).add(i8Var);
                return;
            }
            this.f220531b = true;
            ArrayList arrayList = new ArrayList();
            synchronized (list) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    arrayList.add((f8) it.next());
                }
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                f8 f8Var = (f8) it5.next();
                new q3(f8Var.getLooper()).post(new l(this, b4Var, f8Var, i8Var));
            }
        }
    }

    @Override // r53.j4
    public void b() {
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(this.f220532c);
        ((LinkedList) this.f220532c).clear();
        if (linkedList.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List list = f220529d;
        synchronized (list) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                arrayList.add((f8) it.next());
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            f8 f8Var = (f8) it5.next();
            new q3(f8Var.getLooper()).post(new k(this, f8Var, linkedList));
        }
    }
}
