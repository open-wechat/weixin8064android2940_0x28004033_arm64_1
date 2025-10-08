package androidx.appcompat.widget;

import android.view.View;

/* loaded from: classes12.dex */
public class a implements g4.e2 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f5364a = false;

    /* renamed from: b, reason: collision with root package name */
    public int f5365b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f5366c;

    public a(b bVar) {
        this.f5366c = bVar;
    }

    @Override // g4.e2
    public void a(View view) {
        this.f5364a = true;
    }

    @Override // g4.e2
    public void b(View view) {
        if (this.f5364a) {
            return;
        }
        b bVar = this.f5366c;
        bVar.f5375i = null;
        super/*android.view.View*/.setVisibility(this.f5365b);
    }

    @Override // g4.e2
    public void c(View view) {
        super/*android.view.View*/.setVisibility(0);
        this.f5364a = false;
    }
}
