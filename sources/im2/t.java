package im2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import rg0.j1;

/* loaded from: classes2.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f271051d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f271052e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(long j16, boolean z16) {
        super(0);
        this.f271051d = j16;
        this.f271052e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        if (j1.a()) {
            Iterator it = e0.f270961f.iterator();
            while (it.hasNext()) {
                t0 t0Var = (t0) it.next();
                StringBuilder sb6 = new StringBuilder("notifyPostError ");
                long j16 = this.f271051d;
                sb6.append(j16);
                sb6.append(" isOk ");
                boolean z16 = this.f271052e;
                sb6.append(z16);
                m2.j("LogPost.FinderPostManager", sb6.toString(), null);
                t0Var.a(j16, z16);
            }
        } else {
            m2.e("LogPost.FinderPostManager", "is invalid to notifyPostError", null);
        }
        return oh5.f0.f319900a;
    }
}
