package rl5;

import bm5.f0;
import bm5.j0;
import bm5.w;
import bm5.x;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.Logger;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class h {

    /* renamed from: a */
    public final i f346879a;

    /* renamed from: b */
    public final boolean[] f346880b;

    /* renamed from: c */
    public boolean f346881c;

    /* renamed from: d */
    public final /* synthetic */ k f346882d;

    public h(k kVar, i iVar) {
        this.f346882d = kVar;
        this.f346879a = iVar;
        this.f346880b = iVar.f346887e ? null : new boolean[kVar.f346902n];
    }

    public void a() {
        synchronized (this.f346882d) {
            if (this.f346881c) {
                throw new IllegalStateException();
            }
            if (this.f346879a.f346888f == this) {
                this.f346882d.b(this, false);
            }
            this.f346881c = true;
        }
    }

    public void b() {
        synchronized (this.f346882d) {
            if (this.f346881c) {
                throw new IllegalStateException();
            }
            if (this.f346879a.f346888f == this) {
                this.f346882d.b(this, true);
            }
            this.f346881c = true;
        }
    }

    public void c() {
        i iVar = this.f346879a;
        if (iVar.f346888f != this) {
            return;
        }
        int i16 = 0;
        while (true) {
            k kVar = this.f346882d;
            if (i16 >= kVar.f346902n) {
                iVar.f346888f = null;
                return;
            }
            try {
                ((wl5.a) kVar.f346895d).a(iVar.f346886d[i16]);
            } catch (IOException unused) {
            }
            i16++;
        }
    }

    public f0 d(int i16) {
        x xVar;
        synchronized (this.f346882d) {
            if (this.f346881c) {
                throw new IllegalStateException();
            }
            i iVar = this.f346879a;
            if (iVar.f346888f != this) {
                return new bm5.h();
            }
            if (!iVar.f346887e) {
                this.f346880b[i16] = true;
            }
            File sink = iVar.f346886d[i16];
            try {
                ((wl5.a) this.f346882d.f346895d).getClass();
                try {
                    Logger logger = w.f17086a;
                    o.g(sink, "$this$sink");
                    xVar = new x(new FileOutputStream(sink, false), new j0());
                } catch (FileNotFoundException unused) {
                    sink.getParentFile().mkdirs();
                    Logger logger2 = w.f17086a;
                    xVar = new x(new FileOutputStream(sink, false), new j0());
                }
                return new g(this, xVar);
            } catch (FileNotFoundException unused2) {
                return new bm5.h();
            }
        }
    }
}
