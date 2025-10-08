package pi1;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Stack;
import kotlin.jvm.internal.o;
import oi1.g;
import wq4.fz2;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f327459a;

    /* renamed from: b, reason: collision with root package name */
    public final Stack f327460b;

    public a(int i16, String baseActivityName) {
        o.g(baseActivityName, "baseActivityName");
        this.f327459a = baseActivityName;
        this.f327460b = new Stack();
    }

    public final fz2 a() {
        Stack stack = this.f327460b;
        if (stack.isEmpty()) {
            return null;
        }
        return (fz2) stack.peek();
    }

    public final fz2 b(long j16, Intent intent) {
        Stack stack = this.f327460b;
        if (stack.isEmpty()) {
            return null;
        }
        fz2 fz2Var = (fz2) stack.peek();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(fz2Var.f399513e);
        sb6.append(" out stack, size = ");
        sb6.append(stack.size() - 1);
        m2.j("MicroMsg.ActivityStackManager", sb6.toString(), null);
        g.f319950a.q(fz2Var, j16, intent);
        return (fz2) stack.pop();
    }

    public final void c(fz2 fz2Var, long j16, Intent intent) {
        fz2Var.f399523r = this.f327459a;
        Stack stack = this.f327460b;
        stack.push(fz2Var);
        m2.j("MicroMsg.ActivityStackManager", fz2Var.f399513e + "  in stack, size = " + stack.size(), null);
        g gVar = g.f319950a;
        m2.j("MicroMsg.PageLifecycleMonitor", "inStack [" + fz2Var.f399513e + "] " + Integer.valueOf(fz2Var.f399517i), null);
        Iterator it = g.f319956g.iterator();
        while (it.hasNext()) {
            ((ni1.a) it.next()).g(fz2Var, intent, j16);
        }
    }
}
