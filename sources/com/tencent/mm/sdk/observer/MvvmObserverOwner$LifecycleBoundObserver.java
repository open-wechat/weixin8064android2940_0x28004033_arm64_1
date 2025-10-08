package com.tencent.mm.sdk.observer;

import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.n;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import at4.a;
import at4.e;
import at4.f;
import at4.g;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.f0;
import rd5.t0;
import rd5.u0;
import zs4.b;

@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0096\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0017\u00a8\u0006\u000b"}, d2 = {"com/tencent/mm/sdk/observer/MvvmObserverOwner$LifecycleBoundObserver", "Landroidx/lifecycle/x;", "Loh5/f0;", "onLifecycleDestroy", "Landroidx/lifecycle/y;", "owner", "observer", "", "threadTag", "<init>", "(Lat4/g;Landroidx/lifecycle/y;Lat4/a;Ljava/lang/String;)V", "wechat-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class MvvmObserverOwner$LifecycleBoundObserver implements x {

    /* renamed from: d, reason: collision with root package name */
    public final y f181915d;

    /* renamed from: e, reason: collision with root package name */
    public final a f181916e;

    /* renamed from: f, reason: collision with root package name */
    public final String f181917f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f181918g;

    public MvvmObserverOwner$LifecycleBoundObserver(g gVar, y owner, a observer, String str) {
        o.g(owner, "owner");
        o.g(observer, "observer");
        this.f181918g = gVar;
        this.f181915d = owner;
        this.f181916e = observer;
        this.f181917f = str;
    }

    public final void a(List eventList) {
        Object objK;
        o.g(eventList, "eventList");
        if (b()) {
            String str = this.f181917f;
            if (str != null) {
                g gVar = this.f181918g;
                if (o.b(str, g.MainThread)) {
                    b.g(new e(this, eventList));
                    objK = f0.f319900a;
                } else {
                    u0 u0Var = t0.f344539d;
                    f fVar = new f(this, eventList, gVar);
                    t0 t0Var = (t0) u0Var;
                    t0Var.getClass();
                    objK = t0Var.k(fVar, 0L, str);
                }
            } else {
                objK = null;
            }
            if (objK == null) {
                Iterator it = eventList.iterator();
                while (it.hasNext()) {
                    this.f181916e.onChanged(it.next());
                }
            }
        }
    }

    public final boolean b() {
        return this.f181915d.getLifecycle().b() != n.DESTROYED;
    }

    public int hashCode() {
        return this.f181916e.hashCode();
    }

    @l0(m.ON_DESTROY)
    public void onLifecycleDestroy() {
        g gVar = this.f181918g;
        gVar.getLogTag();
        this.f181915d.hashCode();
        a aVar = this.f181916e;
        aVar.hashCode();
        gVar.removeObserver(aVar);
    }

    public /* synthetic */ MvvmObserverOwner$LifecycleBoundObserver(g gVar, y yVar, a aVar, String str, int i16, i iVar) {
        this(gVar, yVar, aVar, (i16 & 4) != 0 ? null : str);
    }
}
