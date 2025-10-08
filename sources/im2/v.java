package im2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import rg0.j1;

/* loaded from: classes2.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f271056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f271057e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(long j16, boolean z16) {
        super(0);
        this.f271056d = j16;
        this.f271057e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        if (j1.a()) {
            Iterator it = e0.f270960e.iterator();
            while (it.hasNext()) {
                ((u0) it.next()).onPostNotify(this.f271056d, this.f271057e);
            }
        } else {
            m2.e("LogPost.FinderPostManager", "is invalid to notifyEventPost", null);
        }
        return oh5.f0.f319900a;
    }
}
