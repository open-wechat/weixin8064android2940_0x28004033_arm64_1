package ch;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f23763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f23764e;

    public v(y yVar, List list) {
        this.f23764e = yVar;
        this.f23763d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        y yVar = this.f23764e;
        int size = ((ArrayList) yVar.f23766a.f23760d).size() - 1;
        List list = this.f23763d;
        int size2 = list.size();
        ((ArrayList) yVar.f23766a.f23760d).addAll(list);
        yVar.f23766a.notifyItemRangeChanged(Math.max(size, 0), size2);
    }
}
