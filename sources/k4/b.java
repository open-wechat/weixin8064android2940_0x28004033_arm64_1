package k4;

import android.database.DataSetObserver;

/* loaded from: classes12.dex */
public class b extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ c f286089a;

    public b(c cVar) {
        this.f286089a = cVar;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        c cVar = this.f286089a;
        cVar.f286090d = true;
        cVar.notifyDataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        c cVar = this.f286089a;
        cVar.f286090d = false;
        cVar.notifyDataSetInvalidated();
    }
}
