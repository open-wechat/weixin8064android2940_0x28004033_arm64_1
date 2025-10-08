package c75;

import android.view.View;

/* loaded from: classes9.dex */
public final class a0 extends w {

    /* renamed from: d */
    public final /* synthetic */ View f20314d;

    /* renamed from: e */
    public final /* synthetic */ int f20315e;

    public a0(View view, int i16) {
        this.f20314d = view;
        this.f20315e = i16;
    }

    @Override // c75.w
    public int a() {
        return 0;
    }

    @Override // c75.w
    public View b() {
        return this.f20314d;
    }

    public boolean equals(Object obj) {
        return (obj instanceof w) && getItemId() == ((w) obj).getItemId();
    }

    @Override // c75.c
    public long getItemId() {
        return this.f20314d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return this.f20315e;
    }
}
