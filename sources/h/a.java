package h;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public volatile int f257182a = -1;

    /* renamed from: b, reason: collision with root package name */
    public final List f257183b = Collections.synchronizedList(new ArrayList());

    public void a(Context context) {
        boolean z16;
        if (context == null) {
            z16 = true;
        } else {
            try {
                int iP = c.a.p(context);
                if (this.f257182a == -1) {
                    this.f257182a = iP;
                } else if (this.f257182a != iP) {
                    this.f257182a = iP;
                    z16 = true;
                }
                z16 = false;
            } catch (Exception e16) {
                g.b.a(3, e16, "mayChangeNetwork exception occur", new Object[0]);
                return;
            }
        }
        if (z16) {
            g.b.b("changeNetwork call", new Object[0]);
            synchronized (this.f257183b) {
                try {
                    Iterator it = this.f257183b.iterator();
                    while (it.hasNext()) {
                        ((s.h) ((b) it.next())).a();
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
        }
    }
}
