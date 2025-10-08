package lq4;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.k1;
import dl.mt;
import dv0.t1;
import dv0.u1;
import dv0.v1;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import nt0.b2;
import vr.r1;

/* loaded from: classes7.dex */
public final class a {
    public a(i iVar) {
    }

    public final void a(String userName, String str, int i16) {
        o.g(userName, "userName");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (d3.E4(userName)) {
            ((a15.a) ((r1) n0.c(r1.class))).getClass();
            HashMap mapA = k1.a(str);
            if (mapA != null) {
                if (v1.a(userName)) {
                    t1 t1VarB = u1.b(userName, null, 2, null);
                    t1VarB.e(str);
                    t1VarB.i(b2.A(userName));
                    t1VarB.f216435f = 1;
                    t1VarB.f216437h = mapA;
                    t1.d(t1VarB, null, 1, null);
                    return;
                }
                t1 t1VarB2 = u1.b(userName, null, 2, null);
                t1VarB2.h(userName);
                t1VarB2.e(str);
                t1VarB2.i(b2.A(userName));
                t1VarB2.f216435f = 1;
                t1VarB2.f216437h = mapA;
                t1VarB2.f216438i = 5;
                t1VarB2.a().a();
                return;
            }
        }
        SendMsgEvent sendMsgEvent = new SendMsgEvent();
        mt mtVar = sendMsgEvent.f52094g;
        mtVar.f213611a = userName;
        mtVar.f213612b = str;
        mtVar.f213613c = b2.A(userName);
        mtVar.f213614d = i16;
        sendMsgEvent.e();
    }
}
