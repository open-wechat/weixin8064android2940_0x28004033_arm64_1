package t1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class f extends e {

    /* renamed from: m, reason: collision with root package name */
    public final e f360136m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f360137n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i16, s invalid, di5.l lVar, di5.l lVar2, e parent) {
        super(i16, invalid, lVar, lVar2);
        kotlin.jvm.internal.o.g(invalid, "invalid");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f360136m = parent;
        parent.j(this);
    }

    @Override // t1.e, t1.m
    public void c() {
        if (this.f360161c) {
            return;
        }
        super.c();
        if (this.f360137n) {
            return;
        }
        this.f360137n = true;
        this.f360136m.k(this);
    }

    @Override // t1.e
    public p t() {
        e eVar = this.f360136m;
        if (eVar.f360132l || eVar.f360161c) {
            return new n(this);
        }
        Set set = this.f360128h;
        int i16 = this.f360160b;
        Map mapC = set != null ? z.c(eVar, this, eVar.e()) : null;
        Object obj = z.f360214b;
        synchronized (obj) {
            z.d(this);
            if (set == null || set.size() == 0) {
                a();
            } else {
                p pVarV = v(this.f360136m.d(), mapC, this.f360136m.e());
                if (!kotlin.jvm.internal.o.b(pVarV, o.f360168a)) {
                    return pVarV;
                }
                Set setU = this.f360136m.u();
                if (setU == null) {
                    setU = new HashSet();
                    this.f360136m.x(setU);
                }
                setU.addAll(set);
            }
            if (this.f360136m.d() < i16) {
                this.f360136m.s();
            }
            e eVar2 = this.f360136m;
            eVar2.q(eVar2.e().e(i16).d(this.f360129i));
            this.f360136m.w(i16);
            e eVar3 = this.f360136m;
            int i17 = this.f360162d;
            this.f360162d = -1;
            if (i17 >= 0) {
                eVar3.f360130j = ph5.v.x(eVar3.f360130j, i17);
            } else {
                eVar3.getClass();
            }
            e eVar4 = this.f360136m;
            s snapshots = this.f360129i;
            eVar4.getClass();
            kotlin.jvm.internal.o.g(snapshots, "snapshots");
            synchronized (obj) {
                eVar4.f360129i = eVar4.f360129i.h(snapshots);
                e eVar5 = this.f360136m;
                int[] handles = this.f360130j;
                eVar5.getClass();
                kotlin.jvm.internal.o.g(handles, "handles");
                if (!(handles.length == 0)) {
                    int[] iArr = eVar5.f360130j;
                    if (iArr.length == 0) {
                        eVar5.f360130j = handles;
                    } else {
                        int length = iArr.length;
                        int length2 = handles.length;
                        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
                        System.arraycopy(handles, 0, iArrCopyOf, length, length2);
                        kotlin.jvm.internal.o.d(iArrCopyOf);
                        eVar5.f360130j = iArrCopyOf;
                    }
                }
            }
            this.f360132l = true;
            if (!this.f360137n) {
                this.f360137n = true;
                this.f360136m.k(this);
            }
            return o.f360168a;
        }
    }
}
