package ne2;

import android.content.Context;
import androidx.lifecycle.y;

/* loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f310767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f310768e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f310769f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, y yVar, p pVar) {
        super(0);
        this.f310767d = context;
        this.f310768e = yVar;
        this.f310769f = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new w(this.f310767d, this.f310768e, new m(this.f310769f));
    }
}
