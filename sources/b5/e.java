package b5;

import android.os.AsyncTask;

/* loaded from: classes9.dex */
public class e extends AsyncTask {

    /* renamed from: a */
    public final /* synthetic */ h f12513a;

    /* renamed from: b */
    public final /* synthetic */ f f12514b;

    public e(f fVar, h hVar) {
        this.f12514b = fVar;
        this.f12513a = hVar;
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        try {
            return this.f12514b.b();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        this.f12513a.a((j) obj);
    }
}
