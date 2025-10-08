package wn5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rn5.s;

/* loaded from: classes14.dex */
public final class o implements s {

    /* renamed from: d, reason: collision with root package name */
    public List f394051d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f394052e;

    public o(s... sVarArr) {
        this.f394051d = new LinkedList(Arrays.asList(sVarArr));
    }

    public void a(s sVar) {
        if (sVar.b()) {
            return;
        }
        if (!this.f394052e) {
            synchronized (this) {
                if (!this.f394052e) {
                    List linkedList = this.f394051d;
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        this.f394051d = linkedList;
                    }
                    linkedList.add(sVar);
                    return;
                }
            }
        }
        sVar.c();
    }

    @Override // rn5.s
    public boolean b() {
        return this.f394052e;
    }

    @Override // rn5.s
    public void c() {
        if (this.f394052e) {
            return;
        }
        synchronized (this) {
            if (this.f394052e) {
                return;
            }
            this.f394052e = true;
            List list = this.f394051d;
            ArrayList arrayList = null;
            this.f394051d = null;
            if (list == null) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((s) it.next()).c();
                } catch (Throwable th6) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th6);
                }
            }
            sn5.f.a(arrayList);
        }
    }

    public o(s sVar) {
        LinkedList linkedList = new LinkedList();
        this.f394051d = linkedList;
        linkedList.add(sVar);
    }
}
