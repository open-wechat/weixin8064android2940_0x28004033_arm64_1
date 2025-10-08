package e72;

import android.content.Context;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f219536d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f219537e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, g gVar) {
        super(0);
        this.f219536d = context;
        this.f219537e = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new e(this.f219536d, this.f219537e);
    }
}
