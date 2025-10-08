package h95;

import android.os.Handler;
import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f260199d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar) {
        super(0);
        this.f260199d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new Handler(this.f260199d.A().getLooper());
    }
}
