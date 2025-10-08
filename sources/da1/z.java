package da1;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class z implements a {

    /* renamed from: a, reason: collision with root package name */
    public final String f209423a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f209424b;

    public z(f0 f0Var) {
        this.f209424b = f0Var;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f0Var.hashCode());
        sb6.append("@");
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        this.f209423a = sb6.toString();
    }

    @Override // da1.a
    public void a(String str, c cVar, b bVar, boolean z16) {
        this.f209424b.k(str, cVar, bVar, z16, this.f209423a);
    }

    @Override // da1.a
    public void commit() {
        p.f209401a.a(this.f209423a);
    }
}
