package qe1;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class u implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f336064d;

    public u(v vVar) {
        this.f336064d = vVar;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "Base64IconLoader";
    }

    @Override // java.lang.Runnable
    public void run() {
        v vVar = this.f336064d;
        try {
            Bitmap bitmapC = v.c(vVar, vVar.f336065a);
            z zVar = vVar.f336070f;
            if (zVar != null) {
                zVar.a(bitmapC, vVar);
            }
        } catch (Exception unused) {
            vVar.f336067c.a("Failed to load icon via base64 icon", vVar);
        }
    }
}
