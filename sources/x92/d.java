package x92;

import android.content.Context;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f421583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f421584e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, h hVar) {
        super(0);
        this.f421583d = context;
        this.f421584e = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f421584e;
        return new p92.e(this.f421583d, hVar.f421589h.m(), new c(hVar));
    }
}
