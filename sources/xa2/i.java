package xa2;

import android.content.Context;
import ba2.q1;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb2.e f421858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f421859e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n92.c f421860f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(tb2.e eVar, Context context, n92.c cVar) {
        super(0);
        this.f421858d = eVar;
        this.f421859e = context;
        this.f421860f = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new q1(this.f421858d, this.f421859e, new h(this.f421860f));
    }
}
