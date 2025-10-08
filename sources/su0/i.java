package su0;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.y7;

/* loaded from: classes7.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f358994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f358995e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f358996f;

    public i(g gVar, String str, boolean z16) {
        this.f358996f = gVar;
        this.f358994d = str;
        this.f358995e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList;
        if (((HashMap) this.f358996f.f358983c).containsKey(this.f358994d)) {
            synchronized (this) {
                linkedList = (LinkedList) ((HashMap) this.f358996f.f358983c).get(this.f358994d);
                ((HashMap) this.f358996f.f358983c).remove(this.f358994d);
            }
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    ((y7) it.next()).a(this.f358994d, this.f358995e);
                }
            }
        }
    }
}
