package c75;

import android.view.View;

/* loaded from: classes2.dex */
public final class b0 extends w {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f20321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20322e;

    public b0(View view, int i16) {
        this.f20321d = view;
        this.f20322e = i16;
    }

    @Override // c75.w
    public int a() {
        return 0;
    }

    @Override // c75.w
    public View b() {
        return this.f20321d;
    }

    @Override // c75.w
    public boolean c() {
        return true;
    }

    public boolean equals(Object obj) {
        return (obj instanceof w) && getItemId() == ((w) obj).getItemId();
    }

    @Override // c75.c
    public long getItemId() {
        return this.f20321d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return this.f20322e;
    }
}
