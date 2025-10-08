package f82;

import android.app.Activity;
import android.view.View;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xh0.v f227292d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f227293e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f227294f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d15.v f227295g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(xh0.v vVar, View view, Activity activity, d15.v vVar2) {
        super(0);
        this.f227292d = vVar;
        this.f227293e = view;
        this.f227294f = activity;
        this.f227295g = vVar2;
    }

    @Override // di5.a
    public Object invoke() {
        this.f227292d.b();
        View view = this.f227293e;
        view.postDelayed(new n(view, this.f227294f, this.f227295g), 200L);
        return oh5.f0.f319900a;
    }
}
