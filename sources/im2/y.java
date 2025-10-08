package im2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import rg0.j1;

/* loaded from: classes2.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f271060d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f271061e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(long j16, long j17) {
        super(0);
        this.f271060d = j16;
        this.f271061e = j17;
    }

    @Override // di5.a
    public Object invoke() {
        if (j1.a()) {
            Iterator it = e0.f270960e.iterator();
            while (it.hasNext()) {
                u0 u0Var = (u0) it.next();
                StringBuilder sb6 = new StringBuilder("notifyPostOk ");
                long j16 = this.f271060d;
                sb6.append(j16);
                sb6.append(" svrId ");
                long j17 = this.f271061e;
                sb6.append(j17);
                m2.j("LogPost.FinderPostManager", sb6.toString(), null);
                u0Var.onPostOk(j16, j17);
            }
        } else {
            m2.e("LogPost.FinderPostManager", "is invalid to notifyPostOk", null);
        }
        return oh5.f0.f319900a;
    }
}
