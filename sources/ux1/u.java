package ux1;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class u implements ie0.d {
    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        if (kotlin.jvm.internal.o.b(str2, "onRefreshBegin") && kotlin.jvm.internal.o.b(str3, "(I)V")) {
            synchronized (y.f376797a) {
                Iterator it = ((ArrayList) y.f376800d).iterator();
                while (it.hasNext()) {
                    ((s) it.next()).c();
                }
            }
            return;
        }
        if (kotlin.jvm.internal.o.b(str2, "onLoadMoreBegin") && kotlin.jvm.internal.o.b(str3, "()V")) {
            synchronized (y.f376797a) {
                Iterator it5 = ((ArrayList) y.f376800d).iterator();
                while (it5.hasNext()) {
                    ((s) it5.next()).d();
                }
            }
        }
    }
}
