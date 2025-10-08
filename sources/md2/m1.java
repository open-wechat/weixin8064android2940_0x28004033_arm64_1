package md2;

import java.util.ArrayList;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m1 implements xu0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f304117a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f304118b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f304119c;

    public m1(Continuation continuation, String str, String str2) {
        this.f304117a = continuation;
        this.f304118b = str;
        this.f304119c = str2;
    }

    @Override // xu0.d
    public final void a(boolean z16, Object[] objArr) {
        Continuation continuation = this.f304117a;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveUtil", "[genSecurityData] downloadImage error:" + this.f304118b, null);
            continuation.resumeWith(Result.m311constructorimpl(null));
            return;
        }
        xc3.r rVar = xc3.r.INSTANCE;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f304119c);
        ArrayList arrayListPb = rVar.Pb(arrayList);
        kotlin.jvm.internal.o.f(arrayListPb, "getSecSdkImageInfoBuffers(...)");
        continuation.resumeWith(Result.m311constructorimpl(ph5.n0.X(arrayListPb)));
    }
}
