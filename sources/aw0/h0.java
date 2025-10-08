package aw0;

import android.os.AsyncTask;

/* loaded from: classes7.dex */
public class h0 extends AsyncTask {

    /* renamed from: a */
    public int f9763a = 0;

    /* renamed from: b */
    public final /* synthetic */ j0 f9764b;

    public h0(j0 j0Var) {
        this.f9764b = j0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0123  */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object doInBackground(java.lang.Object[] r21) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.h0.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        j0 j0Var = this.f9764b;
        i0 i0Var = j0Var.f9788b;
        if (i0Var != null) {
            i0Var.a(this.f9763a, j0Var.f9792f, j0Var.f9795i, j0Var.f9789c, j0Var.f9790d);
        }
    }
}
