package lt2;

import ah0.v;
import android.graphics.Matrix;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.jvm.internal.o;
import y10.o0;

/* loaded from: classes10.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final a f300411d;

    /* renamed from: e, reason: collision with root package name */
    public final p f300412e;

    /* renamed from: f, reason: collision with root package name */
    public String f300413f;

    /* renamed from: g, reason: collision with root package name */
    public int f300414g;

    /* renamed from: h, reason: collision with root package name */
    public Matrix f300415h;

    /* renamed from: i, reason: collision with root package name */
    public Rect f300416i;

    /* renamed from: m, reason: collision with root package name */
    public Rect f300417m;

    /* renamed from: n, reason: collision with root package name */
    public Rect f300418n;

    /* renamed from: o, reason: collision with root package name */
    public o0 f300419o;

    public e(h hVar, a generate, int i16, p callback) {
        o.g(generate, "generate");
        o.g(callback, "callback");
        this.f300411d = generate;
        this.f300412e = callback;
        this.f300419o = new o0(0);
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar;
        long jCurrentTimeMillis;
        a aVar;
        String str;
        try {
            try {
                jCurrentTimeMillis = System.currentTimeMillis();
                aVar = this.f300411d;
                str = this.f300413f;
            } catch (Error e16) {
                this.f300419o.f428723a = -1;
                m2.n("MediaTailor", e16, "", new Object[0]);
                this.f300419o.getClass();
                dVar = new d(this);
            } catch (Exception e17) {
                this.f300419o.f428723a = -1;
                m2.n("MediaTailor", e17, "", new Object[0]);
                this.f300419o.getClass();
                dVar = new d(this);
            }
            if (str == null) {
                o.o("input");
                throw null;
            }
            int i16 = this.f300414g;
            Matrix matrix = this.f300415h;
            if (matrix == null) {
                o.o("matrix");
                throw null;
            }
            Rect rect = this.f300416i;
            if (rect == null) {
                o.o("clipRect");
                throw null;
            }
            Rect rect2 = this.f300418n;
            if (rect2 == null) {
                o.o("contentRect");
                throw null;
            }
            Rect rect3 = this.f300417m;
            if (rect3 == null) {
                o.o("viewRect");
                throw null;
            }
            this.f300419o = (o0) aVar.a(str, i16, matrix, rect, rect2, rect3);
            m2.j("MediaTailor", "generate image cost: " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            this.f300419o.getClass();
            dVar = new d(this);
            v.V(dVar);
        } catch (Throwable th6) {
            this.f300419o.getClass();
            v.V(new d(this));
            throw th6;
        }
    }
}
