package b32;

import android.content.Context;
import android.content.Intent;
import android.view.View;

/* loaded from: classes2.dex */
public final class t0 implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11642a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11643b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11644c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f11645d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f11646e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f11647f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f11648g;

    public t0(int i16, int i17, int i18, Context context, Intent intent, View view, boolean z16) {
        this.f11642a = i16;
        this.f11643b = i17;
        this.f11644c = i18;
        this.f11645d = context;
        this.f11646e = intent;
        this.f11647f = view;
        this.f11648g = z16;
    }

    @Override // i90.t0
    public void a() {
    }

    @Override // i90.t0
    public void onSuccess() {
        a1.f11528a.S(this.f11642a, this.f11643b, this.f11644c, this.f11645d, this.f11646e, this.f11647f, this.f11648g);
    }
}
