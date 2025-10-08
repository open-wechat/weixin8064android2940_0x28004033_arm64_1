package j5;

import android.content.Context;
import java.io.File;

/* loaded from: classes11.dex */
public class f implements i5.f {

    /* renamed from: d, reason: collision with root package name */
    public final Context f276861d;

    /* renamed from: e, reason: collision with root package name */
    public final String f276862e;

    /* renamed from: f, reason: collision with root package name */
    public final i5.c f276863f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f276864g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f276865h = new Object();

    /* renamed from: i, reason: collision with root package name */
    public e f276866i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f276867m;

    public f(Context context, String str, i5.c cVar, boolean z16) {
        this.f276861d = context;
        this.f276862e = str;
        this.f276863f = cVar;
        this.f276864g = z16;
    }

    @Override // i5.f
    public i5.b R() {
        return a().b();
    }

    public final e a() {
        e eVar;
        synchronized (this.f276865h) {
            if (this.f276866i == null) {
                c[] cVarArr = new c[1];
                if (this.f276862e == null || !this.f276864g) {
                    this.f276866i = new e(this.f276861d, this.f276862e, cVarArr, this.f276863f);
                } else {
                    this.f276866i = new e(this.f276861d, new File(this.f276861d.getNoBackupFilesDir(), this.f276862e).getAbsolutePath(), cVarArr, this.f276863f);
                }
                this.f276866i.setWriteAheadLoggingEnabled(this.f276867m);
            }
            eVar = this.f276866i;
        }
        return eVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }

    @Override // i5.f
    public void setWriteAheadLoggingEnabled(boolean z16) {
        synchronized (this.f276865h) {
            e eVar = this.f276866i;
            if (eVar != null) {
                eVar.setWriteAheadLoggingEnabled(z16);
            }
            this.f276867m = z16;
        }
    }
}
