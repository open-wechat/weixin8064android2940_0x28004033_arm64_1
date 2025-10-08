package kr;

import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f293655d;

    /* renamed from: e */
    public final /* synthetic */ k f293656e;

    public c(k kVar, ArrayList arrayList) {
        this.f293656e = kVar;
        this.f293655d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f293655d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k kVar = this.f293656e;
            if (!zHasNext) {
                arrayList.clear();
                kVar.f293695l.remove(arrayList);
                return;
            }
            kVar.D((h3) it.next());
        }
    }
}
