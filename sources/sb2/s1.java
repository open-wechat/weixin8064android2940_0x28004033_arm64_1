package sb2;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import qb2.fd;
import wq4.hz1;
import wq4.qd1;
import yc2.k4;

/* loaded from: classes3.dex */
public final class s1 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ u1 f354583a;

    /* renamed from: b */
    public final /* synthetic */ fd f354584b;

    public s1(u1 u1Var, fd fdVar) {
        this.f354583a = u1Var;
        this.f354584b = fdVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        hz1 hz1Var;
        int i16;
        Object next;
        List listB = this.f354583a.f342825a.b();
        if (listB != null) {
            Iterator it = listB.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String string = ((hz1) next).getString(0);
                Object objB = this.f354584b.B();
                kotlin.jvm.internal.o.e(objB, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveAppMsgRecvRedPacketInfo");
                if (x8.D0(string, ((qd1) objB).getString(0))) {
                    break;
                }
            }
            hz1Var = (hz1) next;
        } else {
            hz1Var = null;
        }
        if (TextUtils.isEmpty(hz1Var != null ? hz1Var.getString(4) : null)) {
            k4 k4Var = k4.f434067e;
            i16 = 1;
        } else {
            k4 k4Var2 = k4.f434067e;
            i16 = 2;
        }
        return ph5.b1.d(new oh5.l("cur_red_packet_source", Integer.valueOf(i16)));
    }
}
