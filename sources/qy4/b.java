package qy4;

import android.os.Bundle;
import com.tencent.mm.plugin.messenger.foundation.u1;
import fz4.n;
import hy4.m;
import hy4.p;
import java.util.List;
import kotlin.jvm.internal.o;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class b implements n {

    /* renamed from: a, reason: collision with root package name */
    public final j f340931a;

    /* renamed from: b, reason: collision with root package name */
    public final m f340932b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f340933c;

    /* renamed from: d, reason: collision with root package name */
    public final p f340934d;

    /* renamed from: e, reason: collision with root package name */
    public final String f340935e;

    public b(nx4.c chattingContext, j coreDataSource, m action, Bundle bundle, p pVar) {
        o.g(chattingContext, "chattingContext");
        o.g(coreDataSource, "coreDataSource");
        o.g(action, "action");
        this.f340931a = coreDataSource;
        this.f340932b = action;
        this.f340933c = bundle;
        this.f340934d = pVar;
        this.f340935e = chattingContext.v();
    }

    @Override // fz4.n
    public int a() {
        return ((u1) ((i3) j1.s(i3.class))).Ka().V8(this.f340935e);
    }

    @Override // fz4.n
    public void b(hy4.n nVar) {
        if (nVar != null) {
            nVar.next();
        }
    }

    @Override // fz4.n
    public void c(List list, fz4.m success) {
        o.g(list, "list");
        o.g(success, "success");
        k.a("fillItem", new a(this, list));
        ((hy4.e) success).a();
    }

    @Override // fz4.n
    public void close() {
    }

    @Override // fz4.n
    public long d() {
        return this.f340931a.a();
    }
}
