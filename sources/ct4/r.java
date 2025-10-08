package ct4;

import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public final class r implements androidx.lifecycle.y {

    /* renamed from: o */
    public static final k f205992o = new k(null);

    /* renamed from: d */
    public final Set f205993d;

    /* renamed from: e */
    public final String f205994e;

    /* renamed from: f */
    public s f205995f;

    /* renamed from: g */
    public final boolean f205996g;

    /* renamed from: h */
    public final et4.a f205997h;

    /* renamed from: i */
    public final oh5.g f205998i;

    /* renamed from: m */
    public final HashSet f205999m;

    /* renamed from: n */
    public final ft4.k f206000n;

    public r(Set set, z zVar, String str, s sVar, boolean z16) {
        this.f205993d = set;
        this.f205994e = str;
        this.f205995f = sVar;
        this.f205996g = z16;
        this.f205997h = new et4.a(this);
        oh5.g gVarA = oh5.h.a(new q(this));
        this.f205998i = gVarA;
        this.f205999m = new HashSet();
        this.f206000n = new ft4.k(zVar, this, "MicroMsg.Pipeline.Pipeline", (SequenceLifecycleScope) ((oh5.n) gVarA).getValue());
    }

    public static final void a(r rVar) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        HashSet hashSet;
        m2.j("MicroMsg.Pipeline.Pipeline", "onCreate " + rVar.hashCode(), null);
        rVar.f205997h.d();
        Iterator it = rVar.f205993d.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            hashSet = rVar.f205999m;
            if (!zHasNext) {
                try {
                    break;
                } catch (IllegalArgumentException e16) {
                    m2.n("MicroMsg.Pipeline.Pipeline", e16, "onCreate", new Object[0]);
                    z zVar = new z();
                    zVar.l("ErrCode", -1);
                    rVar.e(-1, zVar);
                    rVar.c();
                    return;
                }
            }
            hashSet.add((t) ((Class) it.next()).getConstructor(r.class).newInstance(rVar));
        }
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            ((t) it5.next()).getClass();
        }
        Iterator it6 = hashSet.iterator();
        while (it6.hasNext()) {
            ((t) it6.next()).c();
        }
        Iterator it7 = hashSet.iterator();
        while (it7.hasNext()) {
            ((t) it7.next()).d();
        }
    }

    public static final void b(r rVar) {
        rVar.getClass();
        try {
            Iterator it = rVar.f205999m.iterator();
            while (it.hasNext()) {
                ((t) it.next()).e();
            }
        } catch (IllegalArgumentException e16) {
            m2.n("MicroMsg.Pipeline.Pipeline", e16, "onDestroy", new Object[0]);
            z zVar = new z();
            zVar.l("ErrCode", -2);
            rVar.e(-1, zVar);
            rVar.c();
        }
        rVar.f205997h.e();
        m2.j("MicroMsg.Pipeline.Pipeline", "onDestroy " + rVar.hashCode(), null);
    }

    public final void c() {
        if (this.f205996g) {
            zs4.b.g(new l(this));
        } else {
            us4.i.d((SequenceLifecycleScope) ((oh5.n) this.f205998i).getValue(), null, new m(this, null), 1, null);
        }
    }

    public final r d() {
        if (this.f205996g) {
            zs4.b.g(new n(this));
        } else {
            us4.i.d((SequenceLifecycleScope) ((oh5.n) this.f205998i).getValue(), null, new o(this, null), 1, null);
        }
        return this;
    }

    public final void e(int i16, z data) {
        kotlin.jvm.internal.o.g(data, "data");
        StringBuilder sb6 = new StringBuilder("onResult ");
        sb6.append(hashCode());
        sb6.append(' ');
        String str = this.f205994e;
        sb6.append(str);
        sb6.append(' ');
        sb6.append(i16);
        m2.j("MicroMsg.Pipeline.Pipeline", sb6.toString(), null);
        s sVar = this.f205995f;
        if (sVar != null) {
            sVar.a(new x(str, i16, data));
        }
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f205997h;
    }

    public /* synthetic */ r(Set set, z zVar, String str, s sVar, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(set, zVar, str, (i16 & 8) != 0 ? null : sVar, (i16 & 16) != 0 ? false : z16);
    }
}
