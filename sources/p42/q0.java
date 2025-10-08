package p42;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f324328a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f324329b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f324330c;

    /* renamed from: d, reason: collision with root package name */
    public long f324331d;

    public q0(String callTag) {
        boolean z16;
        kotlin.jvm.internal.o.g(callTag, "callTag");
        this.f324328a = callTag;
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        this.f324329b = z17;
        this.f324330c = oh5.h.a(p0.f324324d);
    }

    public static void a(q0 q0Var, String tag, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            tag = "End";
        }
        q0Var.getClass();
        kotlin.jvm.internal.o.g(tag, "tag");
        if (q0Var.f324329b) {
            q0Var.b().add(new oh5.l(tag, Long.valueOf(System.currentTimeMillis())));
            StringBuilder sb6 = new StringBuilder("(");
            sb6.append(Thread.currentThread().getName());
            sb6.append(')');
            LinkedList<oh5.l> linkedListB = q0Var.b();
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedListB, 10));
            for (oh5.l lVar : linkedListB) {
                arrayList.add("step:" + ((String) lVar.f319907d) + " cost:" + (((Number) lVar.f319908e).longValue() - q0Var.f324331d));
            }
            sb6.append(arrayList);
            m2.j(q0Var.f324328a, sb6.toString(), null);
        }
    }

    public static void d(q0 q0Var, String tag, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        q0Var.getClass();
        kotlin.jvm.internal.o.g(tag, "tag");
        if (q0Var.f324329b) {
            q0Var.b().add(new oh5.l(tag, Long.valueOf(System.currentTimeMillis())));
            if (z16) {
                StringBuilder sb6 = new StringBuilder("(");
                sb6.append(Thread.currentThread().getName());
                sb6.append(')');
                LinkedList<oh5.l> linkedListB = q0Var.b();
                ArrayList arrayList = new ArrayList(ph5.d0.q(linkedListB, 10));
                for (oh5.l lVar : linkedListB) {
                    arrayList.add("step:" + ((String) lVar.f319907d) + " cost:" + (((Number) lVar.f319908e).longValue() - q0Var.f324331d));
                }
                sb6.append(arrayList);
                m2.j(q0Var.f324328a, sb6.toString(), null);
            }
        }
    }

    public final LinkedList b() {
        return (LinkedList) ((oh5.n) this.f324330c).getValue();
    }

    public final void c() {
        if (this.f324329b) {
            b().clear();
            this.f324331d = System.currentTimeMillis();
            b().add(new oh5.l("Start", Long.valueOf(this.f324331d)));
        }
    }
}
