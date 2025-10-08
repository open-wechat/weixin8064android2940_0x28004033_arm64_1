package q71;

import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes15.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f333550a;

    /* renamed from: e, reason: collision with root package name */
    public int f333554e;

    /* renamed from: f, reason: collision with root package name */
    public int f333555f;

    /* renamed from: g, reason: collision with root package name */
    public int f333556g;

    /* renamed from: c, reason: collision with root package name */
    public final c[] f333552c = new c[5];

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f333551b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public int f333553d = -1;

    public d(int i16) {
        this.f333550a = i16;
    }

    public final void a(int i16, float f16) {
        c cVar;
        int i17 = this.f333553d;
        ArrayList arrayList = this.f333551b;
        if (i17 != 1) {
            Collections.sort(arrayList, b.f333546d);
            this.f333553d = 1;
        }
        int i18 = this.f333556g;
        c[] cVarArr = this.f333552c;
        if (i18 > 0) {
            int i19 = i18 - 1;
            this.f333556g = i19;
            cVar = cVarArr[i19];
        } else {
            cVar = new c();
        }
        o.d(cVar);
        int i26 = this.f333554e;
        this.f333554e = i26 + 1;
        cVar.f333547a = i26;
        cVar.f333548b = i16;
        cVar.f333549c = f16;
        arrayList.add(cVar);
        this.f333555f += i16;
        while (true) {
            int i27 = this.f333555f;
            int i28 = this.f333550a;
            if (i27 <= i28) {
                return;
            }
            int i29 = i27 - i28;
            Object obj = arrayList.get(0);
            o.f(obj, "get(...)");
            c cVar2 = (c) obj;
            int i36 = cVar2.f333548b;
            if (i36 <= i29) {
                this.f333555f -= i36;
                arrayList.remove(0);
                int i37 = this.f333556g;
                if (i37 < 5) {
                    this.f333556g = i37 + 1;
                    cVarArr[i37] = cVar2;
                }
            } else {
                cVar2.f333548b = i36 - i29;
                this.f333555f -= i29;
            }
        }
    }
}
