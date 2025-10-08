package xv2;

import org.json.JSONException;

/* loaded from: classes6.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f427876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f427877e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f427878f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f427879g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f427880h;

    public a(e eVar, int i16, int i17, int i18, boolean z16) {
        this.f427876d = eVar;
        this.f427877e = i16;
        this.f427878f = i17;
        this.f427879g = i18;
        this.f427880h = z16;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        e.c(this.f427876d, this.f427877e, this.f427878f, this.f427879g, this.f427880h);
    }
}
