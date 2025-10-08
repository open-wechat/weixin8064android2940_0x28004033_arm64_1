package b24;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;
import v14.w;

/* loaded from: classes4.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f11339d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f11340e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f11341f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f11342g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(long j16, boolean z16, String str, String str2) {
        super(0);
        this.f11339d = j16;
        this.f11340e = z16;
        this.f11341f = str;
        this.f11342g = str2;
    }

    @Override // di5.a
    public Object invoke() {
        e24.l lVarI = w.f377876t.i();
        long j16 = this.f11339d;
        lVarI.S0(j16);
        o oVar = o.f11344d;
        StringBuilder sb6 = new StringBuilder("new comment in ");
        sb6.append(j16);
        sb6.append(", isUnread:");
        sb6.append(this.f11340e);
        sb6.append(", storyOwner:");
        String str = this.f11341f;
        sb6.append(str);
        sb6.append(", fromUser:");
        sb6.append(this.f11342g);
        m2.j("MicroMsg.ContactSyncFetcher", sb6.toString(), null);
        s14.b bVar = s14.b.f351444b;
        m2.j("MicroMsg.ContactSyncFetcher", "filterStory false", null);
        s.e.a(o.f11346f.get(str));
        return f0.f319900a;
    }
}
