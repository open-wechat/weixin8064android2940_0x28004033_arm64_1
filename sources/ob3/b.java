package ob3;

import android.database.DataSetObserver;

/* loaded from: classes9.dex */
public final class b extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ j f317660a;

    public b(j jVar) {
        this.f317660a = jVar;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        super.onChanged();
        j jVar = this.f317660a;
        jVar.I3().post(new h(jVar));
    }
}
