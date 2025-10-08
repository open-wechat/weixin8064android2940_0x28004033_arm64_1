package im2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import rg0.j1;

/* loaded from: classes2.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f271053d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f271054e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f271055f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(long j16, long j17, boolean z16) {
        super(0);
        this.f271053d = j16;
        this.f271054e = j17;
        this.f271055f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        if (j1.a()) {
            Iterator it = e0.f270961f.iterator();
            while (it.hasNext()) {
                t0 t0Var = (t0) it.next();
                StringBuilder sb6 = new StringBuilder("notifyPostOk ");
                long j16 = this.f271053d;
                sb6.append(j16);
                sb6.append(" svrId ");
                long j17 = this.f271054e;
                sb6.append(j17);
                sb6.append(" isOk ");
                sb6.append(this.f271055f);
                m2.j("LogPost.FinderPostManager", sb6.toString(), null);
                t0Var.onPostOk(j16, j17);
            }
        } else {
            m2.e("LogPost.FinderPostManager", "is invalid to notifyPostError", null);
        }
        return oh5.f0.f319900a;
    }
}
