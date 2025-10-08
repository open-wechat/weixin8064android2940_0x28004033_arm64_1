package el3;

import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.flow.l;
import kotlinx.coroutines.flow.q2;
import us4.i;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class d extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final ad5 f221996d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f221997e;

    public d(ad5 initItem) {
        o.g(initItem, "initItem");
        this.f221996d = initItem;
        this.f221997e = new LinkedList();
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public j a(i scope, qb3.c request) {
        o.g(scope, "scope");
        o.g(request, "request");
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        qb3.d dVar = new qb3.d(request);
        dVar.f335204c.addAll(this.f221997e);
        i.d(scope, null, new c(h2VarB, dVar, null), 1, null);
        return l.a(h2VarB);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f1  */
    @Override // qb3.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate() {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: el3.d.onCreate():void");
    }
}
