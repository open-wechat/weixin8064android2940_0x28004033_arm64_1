package x32;

import android.os.Handler;
import kotlin.jvm.internal.q;

/* loaded from: classes11.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b f419798d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(0);
        this.f419798d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new Handler(this.f419798d.f419799e.getLooper());
    }
}
