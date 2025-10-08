package xo2;

import androidx.activity.result.ActivityResult;

/* loaded from: classes7.dex */
public final class d implements androidx.activity.result.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f425719a;

    public d(di5.a aVar) {
        this.f425719a = aVar;
    }

    @Override // androidx.activity.result.b
    public void a(Object obj) {
        if (((ActivityResult) obj).f4894d == -1) {
            this.f425719a.invoke();
        }
    }
}
