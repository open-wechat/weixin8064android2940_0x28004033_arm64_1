package qd1;

import android.view.View;

/* loaded from: classes6.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f335545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f335546e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f335547f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f335548g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f335549h;

    public h(View view, int i16, int i17, int i18, int i19) {
        this.f335545d = view;
        this.f335546e = i16;
        this.f335547f = i17;
        this.f335548g = i18;
        this.f335549h = i19;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = m.f335553l;
        ((f) m.f335554m.getValue()).dh(this.f335545d, this.f335546e, this.f335547f, this.f335548g, this.f335549h);
    }
}
