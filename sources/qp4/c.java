package qp4;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.h7;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import nt0.b2;
import r53.i3;

/* loaded from: classes7.dex */
public class c implements ht4.x0 {

    /* renamed from: e */
    public static final v55.d1 f338799e = new a();

    /* renamed from: f */
    public static final Set f338800f = new HashSet();

    /* renamed from: g */
    public static final Set f338801g = new HashSet();

    /* renamed from: h */
    public static volatile boolean f338802h = false;

    /* renamed from: i */
    public static volatile boolean f338803i;

    /* renamed from: d */
    public volatile boolean f338804d = false;

    public c(a aVar) {
        c();
    }

    public static List a() {
        ArrayList arrayList;
        Cursor cursorD0 = null;
        m2.j("MicroMsg.ContactBlackListHelper", "getBlackListContacts", null);
        ((c) f338799e.b()).c();
        Set set = f338800f;
        synchronized (set) {
            m2.j("MicroMsg.ContactBlackListHelper", "getBlackListContacts cacheReady = %b", Boolean.valueOf(f338802h));
            if (((HashSet) set).isEmpty() && !f338802h) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    rg0.j1.i();
                    cursorD0 = ((u1) ((i3) rg0.j1.s(i3.class))).fa().d0("@black.android", "", null, false);
                    cursorD0.moveToFirst();
                    while (!cursorD0.isAfterLast()) {
                        ((HashSet) f338800f).add(cursorD0.getString(0));
                        cursorD0.moveToNext();
                    }
                    f338802h = true;
                    cursorD0.close();
                    m2.j("MicroMsg.ContactBlackListHelper", "[select black list] cost:%d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                } catch (Throwable th6) {
                    if (cursorD0 != null) {
                        cursorD0.close();
                    }
                    m2.j("MicroMsg.ContactBlackListHelper", "[select black list] cost:%d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    throw th6;
                }
            }
            Set set2 = f338800f;
            m2.j("MicroMsg.ContactBlackListHelper", "[get black list] %s", set2);
            arrayList = new ArrayList(set2);
        }
        return arrayList;
    }

    public static List b() {
        ArrayList arrayList;
        m2.j("MicroMsg.ContactBlackListHelper", "getSnsBlackListContacts", null);
        ((c) f338799e.b()).c();
        Set set = f338801g;
        synchronized (set) {
            m2.j("MicroMsg.ContactBlackListHelper", "getSnsBlackListContacts snsCacheReady = %b", Boolean.FALSE);
            if (((HashSet) set).isEmpty()) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    set.addAll(b2.x());
                    f338802h = true;
                    m2.j("MicroMsg.ContactBlackListHelper", "[select sns black list] cost:%d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                } catch (Throwable th6) {
                    m2.e("MicroMsg.ContactBlackListHelper", "getSnsBlackListContacts failed, message = %s", th6.getMessage());
                }
                Set set2 = f338801g;
                m2.j("MicroMsg.ContactBlackListHelper", "[get black list] %s", set2);
                arrayList = new ArrayList(set2);
            } else {
                Set set22 = f338801g;
                m2.j("MicroMsg.ContactBlackListHelper", "[get black list] %s", set22);
                arrayList = new ArrayList(set22);
            }
        }
        return arrayList;
    }

    public final void c() {
        if (a3.q() && rg0.j1.b().m() && !this.f338804d) {
            synchronized (this) {
                if (this.f338804d) {
                    return;
                }
                ((u1) ((i3) rg0.j1.s(i3.class))).fa().a(this);
                this.f338804d = true;
            }
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (obj instanceof String) {
            String str = (String) obj;
            m2.j("MicroMsg.ContactBlackListHelper", "onNotifyChange %s", str);
            if (!(y0Var instanceof h7) || f338803i || x8.K0(str)) {
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).h(new b(this, str), "Thread-ContactBlackListHelper-onNotifyChange");
        }
    }
}
