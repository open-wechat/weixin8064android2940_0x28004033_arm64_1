package x92;

import android.content.Context;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f421580d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f421581e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, h hVar) {
        super(0);
        this.f421580d = context;
        this.f421581e = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new y92.h(this.f421580d, new a(this.f421581e));
    }
}
