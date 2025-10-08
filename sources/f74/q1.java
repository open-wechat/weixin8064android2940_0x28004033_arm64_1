package f74;

import com.tencent.pigeon.ting.TingFinderContactInfo;
import kotlin.Result;

/* loaded from: classes9.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f226923d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(di5.l lVar) {
        super(1);
        this.f226923d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TingFinderContactInfo tingFinderContactInfo;
        gf5.n nVar = (gf5.n) obj;
        if (nVar != null) {
            boolean[] zArr = nVar.f242561h;
            tingFinderContactInfo = new TingFinderContactInfo(zArr[1] ? nVar.f242557d : "", zArr[2] ? nVar.f242558e : "", zArr[3] ? nVar.f242559f : "", Boolean.valueOf(nVar.f242560g));
        } else {
            tingFinderContactInfo = null;
        }
        this.f226923d.invoke(Result.m310boximpl(Result.m311constructorimpl(tingFinderContactInfo)));
        return oh5.f0.f319900a;
    }
}
