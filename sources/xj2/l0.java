package xj2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.lang.ref.WeakReference;
import wq4.jp1;
import wq4.uz1;
import wq4.wz0;

/* loaded from: classes3.dex */
public final class l0 implements di5.l {

    /* renamed from: d */
    public final WeakReference f424181d;

    /* renamed from: e */
    public final String f424182e;

    /* renamed from: f */
    public final boolean f424183f;

    /* renamed from: g */
    public final boolean f424184g;

    public l0(WeakReference rHelper, String tag, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(rHelper, "rHelper");
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f424181d = rHelper;
        this.f424182e = tag;
        this.f424183f = z16;
        this.f424184g = z17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        uz1 uz1Var;
        int integer;
        uz1 uz1Var2;
        uz1 uz1Var3;
        com.tencent.mm.modelbase.f result = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(result, "result");
        StringBuilder sb6 = new StringBuilder("checkFinderObject(forRestar:");
        boolean z16 = this.f424183f;
        sb6.append(z16);
        sb6.append(") result ");
        sb6.append(result.f66520a);
        sb6.append(' ');
        sb6.append(result.f66521b);
        sb6.append(",playTransition:");
        boolean z17 = this.f424184g;
        sb6.append(z17);
        sb6.append('!');
        StringBuffer stringBuffer = new StringBuffer(sb6.toString());
        int i16 = result.f66520a;
        WeakReference weakReference = this.f424181d;
        if (i16 == 0 && result.f66521b == 0) {
            FinderObject finderObject = (FinderObject) ((wz0) result.f66523d).getCustom(2);
            if (finderObject != null) {
                StringBuilder sb7 = new StringBuilder("newFeed ");
                sb7.append(finderObject.getNickname());
                sb7.append(" id:");
                sb7.append(finderObject.getId());
                sb7.append(",replay info:[");
                jp1 liveInfo = finderObject.getLiveInfo();
                boolean z18 = false;
                sb7.append((liveInfo == null || (uz1Var3 = (uz1) liveInfo.getCustom(44)) == null) ? null : Integer.valueOf(uz1Var3.getInteger(0)));
                sb7.append(',');
                jp1 liveInfo2 = finderObject.getLiveInfo();
                sb7.append((liveInfo2 == null || (uz1Var2 = (uz1) liveInfo2.getCustom(44)) == null) ? null : Long.valueOf(uz1Var2.getLong(1)));
                sb7.append(']');
                stringBuffer.append(sb7.toString());
                String string = stringBuffer.toString();
                String str = this.f424182e;
                com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
                p0 p0Var = (p0) weakReference.get();
                if (p0Var != null) {
                    zd2.x0 x0Var = (zd2.x0) p0Var.b(zd2.x0.class);
                    if (x0Var != null && finderObject.getId() == x0Var.f444313m) {
                        z18 = true;
                    }
                    if (z18) {
                        xd2.m data = p0Var.f424210a.getData();
                        if (data != null) {
                            data.f422690d = md2.g.b(md2.g.f304041a, finderObject, 0, false, 6, null);
                            qd2.a.f335566a.v(data, finderObject, 2);
                            jp1 liveInfo3 = finderObject.getLiveInfo();
                            if (liveInfo3 != null && (uz1Var = (uz1) liveInfo3.getCustom(44)) != null && (integer = uz1Var.getInteger(2)) > 0) {
                                ((dk2.j) data.f422691e.a(dk2.j.class)).O3(integer, Boolean.TRUE);
                            }
                        }
                        p0.a(p0Var, z16, z17);
                    } else {
                        StringBuilder sb8 = new StringBuilder("resp id different with local objectId:");
                        zd2.x0 x0Var2 = (zd2.x0) p0Var.b(zd2.x0.class);
                        sb8.append(x0Var2 != null ? Long.valueOf(x0Var2.f444313m) : null);
                        sb8.append('!');
                        com.tencent.mm.sdk.platformtools.m2.e(str, sb8.toString(), null);
                    }
                }
            }
        } else {
            p0 p0Var2 = (p0) weakReference.get();
            if (p0Var2 != null) {
                p0.a(p0Var2, z16, z17);
            }
        }
        return oh5.f0.f319900a;
    }
}
