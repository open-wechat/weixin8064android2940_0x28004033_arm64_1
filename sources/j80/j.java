package j80;

import java.util.LinkedList;
import rg0.j1;

/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f278497d;

    public j(LinkedList linkedList) {
        this.f278497d = linkedList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(this.f278497d);
        j1.d().g(new pv0.a(a.f278490a, linkedList));
    }
}
