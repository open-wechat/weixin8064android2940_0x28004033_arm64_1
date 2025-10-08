package v52;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.jp1;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class k3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f378541a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f378542b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f378543c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f378544d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b5 f378545e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b5 f378546f;

    public k3(long j16, kotlin.jvm.internal.c0 c0Var, String str, String str2, b5 b5Var, b5 b5Var2) {
        this.f378541a = j16;
        this.f378542b = c0Var;
        this.f378543c = str;
        this.f378544d = str2;
        this.f378545e = b5Var;
        this.f378546f = b5Var2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
        if (finderObject == null) {
            return null;
        }
        long j16 = this.f378541a;
        p3.f378611b.put(Long.valueOf(j16), new oh5.l(Long.valueOf(System.currentTimeMillis()), finderObject));
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0 && fVar.f66521b == 0) {
            if (this.f378542b.f292771d) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1837L, 2L, 1L);
            }
            StringBuilder sb6 = new StringBuilder("jumpLiveUI liveId: ");
            jp1 liveInfo = finderObject.getLiveInfo();
            if (liveInfo != null) {
                j16 = liveInfo.getLong(0);
            }
            sb6.append(j16);
            sb6.append(", username:");
            String username = finderObject.getUsername();
            String str = "";
            String str2 = this.f378543c;
            if (username == null) {
                username = str2 == null ? "" : str2;
            }
            sb6.append(username);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtilApi", sb6.toString(), null);
            String str3 = this.f378544d;
            if (!(str3.length() > 0)) {
                str3 = null;
            }
            if (str3 != null) {
                String username2 = finderObject.getUsername();
                if (username2 != null) {
                    str = username2;
                } else if (str2 != null) {
                    str = str2;
                }
                ux1.o.f376758a.f(str3, str);
            }
            b5 b5Var = this.f378545e;
            if (b5Var == null) {
                return null;
            }
            b5Var.a(null);
        } else {
            b5 b5Var2 = this.f378546f;
            if (b5Var2 == null) {
                return null;
            }
            b5Var2.a(Integer.valueOf(fVar.f66521b));
        }
        return f0Var;
    }
}
