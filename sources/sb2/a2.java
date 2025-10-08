package sb2;

import android.text.TextUtils;
import java.util.Map;
import qb2.fd;
import wq4.vd1;
import yc2.k4;

/* loaded from: classes3.dex */
public final class a2 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fd f354423a;

    public a2(fd fdVar) {
        this.f354423a = fdVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        int i16;
        Object objB = this.f354423a.B();
        kotlin.jvm.internal.o.e(objB, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveAppMsgSendRedPacketInfo");
        if (TextUtils.isEmpty(((vd1) objB).getString(3))) {
            k4 k4Var = k4.f434067e;
            i16 = 1;
        } else {
            k4 k4Var2 = k4.f434067e;
            i16 = 2;
        }
        return ph5.b1.d(new oh5.l("cur_red_packet_source", Integer.valueOf(i16)));
    }
}
