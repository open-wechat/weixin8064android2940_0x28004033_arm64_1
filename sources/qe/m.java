package qe;

import android.content.Context;
import java.io.File;

/* loaded from: classes6.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f335824d;

    public m(Context context) {
        this.f335824d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jc1.b bVar;
        jc1.l.i("", "Native", "Finish");
        jc1.l.b("");
        File externalFilesDir = this.f335824d.getExternalFilesDir("");
        kotlin.jvm.internal.o.d(externalFilesDir);
        String filePath = externalFilesDir.getAbsolutePath() + File.separator + "test.trace";
        kotlin.jvm.internal.o.g(filePath, "filePath");
        if (!jc1.l.f279090b || (bVar = (jc1.b) jc1.l.f279091c.get("")) == null) {
            return;
        }
        bVar.e(filePath);
    }
}
