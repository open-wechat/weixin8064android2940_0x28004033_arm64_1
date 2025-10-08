package o9;

import android.view.View;

/* loaded from: classes6.dex */
public class h extends c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f317358a;

    public h(i iVar) {
        this.f317358a = iVar;
    }

    @Override // o9.c
    public void a(View view, float f16) {
    }

    @Override // o9.c
    public void b(View view, int i16) {
        if (i16 == 5) {
            this.f317358a.cancel();
        }
    }
}
