package im2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import rg0.j1;

/* loaded from: classes2.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f271059d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(long j16) {
        super(0);
        this.f271059d = j16;
    }

    @Override // di5.a
    public Object invoke() {
        if (j1.a()) {
            Iterator it = e0.f270960e.iterator();
            while (it.hasNext()) {
                u0 u0Var = (u0) it.next();
                StringBuilder sb6 = new StringBuilder("notifyPostFakeOk ");
                long j16 = this.f271059d;
                sb6.append(j16);
                m2.j("LogPost.FinderPostManager", sb6.toString(), null);
                u0Var.onPostFakeOk(j16);
            }
        } else {
            m2.e("LogPost.FinderPostManager", "is invalid to notifyPostFakeOk", null);
        }
        return oh5.f0.f319900a;
    }
}
