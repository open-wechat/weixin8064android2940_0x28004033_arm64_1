package q4;

import android.view.View;
import g4.o1;
import g4.y0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class e extends j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f332904a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f332905b;

    public e(j jVar, j jVar2) {
        this.f332904a = jVar;
        this.f332905b = jVar2;
    }

    @Override // q4.j
    public int a(View view, int i16, int i17) {
        WeakHashMap weakHashMap = o1.f235921a;
        return (!(y0.d(view) == 1) ? this.f332904a : this.f332905b).a(view, i16, i17);
    }

    @Override // q4.j
    public String c() {
        return "SWITCHING[L:" + this.f332904a.c() + ", R:" + this.f332905b.c() + "]";
    }

    @Override // q4.j
    public int d(View view, int i16) {
        WeakHashMap weakHashMap = o1.f235921a;
        return (!(y0.d(view) == 1) ? this.f332904a : this.f332905b).d(view, i16);
    }
}
