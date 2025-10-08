package fu4;

import android.app.Activity;
import oh5.f0;
import yt4.g0;
import yt4.h0;

/* loaded from: classes8.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f233658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f233659e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f233660f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f233661g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f233662h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f233663i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Activity activity, h0 h0Var, g0 g0Var, di5.l lVar, di5.l lVar2, String str) {
        super(0);
        this.f233658d = activity;
        this.f233659e = h0Var;
        this.f233660f = g0Var;
        this.f233661g = lVar;
        this.f233662h = lVar2;
        this.f233663i = str;
    }

    @Override // di5.a
    public Object invoke() {
        t tVar = t.f233727a;
        t.f233728b.remove(this.f233658d + '_' + this.f233659e.f439632d);
        tVar.h(this.f233658d, this.f233659e, this.f233660f, this.f233661g, this.f233662h, this.f233663i);
        return f0.f319900a;
    }
}
