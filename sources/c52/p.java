package c52;

import android.content.Context;
import oh5.f0;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f19655d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f19656e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f19657f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f19658g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, long j16, String str, boolean z16) {
        super(0);
        this.f19655d = context;
        this.f19656e = j16;
        this.f19657f = str;
        this.f19658g = z16;
    }

    @Override // di5.a
    public Object invoke() {
        q qVar = q.f19659a;
        qVar.c(this.f19655d, this.f19656e, true);
        qVar.b(this.f19655d, this.f19656e, this.f19657f, Boolean.valueOf(this.f19658g), null);
        return f0.f319900a;
    }
}
