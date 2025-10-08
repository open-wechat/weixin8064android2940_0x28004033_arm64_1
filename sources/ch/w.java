package ch;

import java.util.ArrayList;

/* loaded from: classes11.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y f23765d;

    public w(y yVar) {
        this.f23765d = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        y yVar = this.f23765d;
        int size = ((ArrayList) yVar.f23766a.f23760d).size();
        ((ArrayList) yVar.f23766a.f23760d).clear();
        yVar.f23766a.notifyItemRangeRemoved(0, size);
    }
}
