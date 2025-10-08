package j52;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.jp1;
import wq4.uz1;
import wq4.wz0;

/* loaded from: classes.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qp2.f f276900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s3 f276901e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f276902f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(qp2.f fVar, s3 s3Var, Context context) {
        super(1);
        this.f276900d = fVar;
        this.f276901e = s3Var;
        this.f276902f = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f result = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(result, "result");
        this.f276900d.b();
        int i16 = result.f66520a;
        if ((i16 == 0 && result.f66521b == 0) || j42.o.b(i16, result.f66521b)) {
            FinderObject finderObject = (FinderObject) ((wz0) result.f66523d).getCustom(2);
            if (finderObject != null) {
                jp1 liveInfo = finderObject.getLiveInfo();
                if (liveInfo != null) {
                    uz1 uz1Var = (uz1) liveInfo.getCustom(44);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "jump to replay feed " + (uz1Var != null ? uz1Var.getLong(12) : 0L), null);
                    kotlinx.coroutines.l.d(us4.m.b(this.f276901e.getActivity()), null, null, new q2(liveInfo, this.f276902f, null), 3, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("FinderLivePersonalCente", "get common detail success, but liveInfo is null", null);
                }
            }
        } else {
            StringBuilder sb6 = new StringBuilder("cgiGetFinderFeedComment errType:");
            sb6.append(result.f66520a);
            sb6.append(", errCode:");
            sb6.append(result.f66521b);
            sb6.append(",errMsg:");
            String str = result.f66522c;
            if (str == null) {
                str = "";
            }
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", sb6.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
