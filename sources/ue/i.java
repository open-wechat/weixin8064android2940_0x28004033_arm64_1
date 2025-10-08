package ue;

import android.content.Intent;

/* loaded from: classes8.dex */
public class i implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f372537a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f372538b;

    public i(h hVar, l lVar) {
        this.f372538b = hVar;
        this.f372537a = lVar;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        this.f372538b.f372524c.remove(this);
        return this.f372537a.a(i16, i17, intent);
    }
}
