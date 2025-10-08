package v24;

import android.database.Cursor;
import yv0.w;

/* loaded from: classes7.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f377927d;

    public e(n nVar) {
        this.f377927d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Cursor all = w.aa().getAll();
        n nVar = this.f377927d;
        nVar.s(all);
        nVar.notifyDataSetChanged();
    }
}
