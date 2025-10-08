package n91;

import android.graphics.Bitmap;
import w11.i;
import w11.j;

/* loaded from: classes8.dex */
public class c implements l21.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f309448a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f309449b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f309450c;

    public c(d dVar, j jVar, i iVar, String str) {
        this.f309448a = jVar;
        this.f309449b = iVar;
        this.f309450c = str;
    }

    @Override // l21.b
    public void a(Bitmap bitmap) {
        j jVar = this.f309448a;
        if (jVar == null || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        jVar.a(this.f309449b, this.f309450c, bitmap);
    }
}
