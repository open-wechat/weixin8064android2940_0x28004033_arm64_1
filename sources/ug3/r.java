package ug3;

import android.util.Base64;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.io.IOException;
import java.util.LinkedList;
import nt0.g9;
import r53.i3;
import rg0.j1;
import xg3.n0;
import xg3.o0;
import xg3.p0;

/* loaded from: classes4.dex */
public class r implements Runnable {
    public r(s sVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList;
        if (j1.a()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            o0 o0Var = new p0().f423502a;
            if (o0Var.f423495d.size() > 0) {
                int i16 = 0;
                while (true) {
                    linkedList = o0Var.f423495d;
                    if (i16 >= linkedList.size()) {
                        break;
                    }
                    String str = ((n0) linkedList.get(i16)).f423492d;
                    i8 i8Var = new i8();
                    i8Var.G1("qqmail");
                    i8Var.h1(g9.o("qqmail"));
                    i8Var.p1(0);
                    i8Var.g1(String.format(a3.f181960a.getString(R.string.ihz), str));
                    i8Var.setType(1);
                    i8Var.C1(3);
                    ((u1) ((i3) j1.s(i3.class))).Ka().Ka(i8Var);
                    i16++;
                }
                linkedList.clear();
                try {
                    j1.u().d().w(282625, Base64.encodeToString(o0Var.toByteArray(), 0));
                } catch (IOException e16) {
                    m2.n("MicroMsg.ShareMailInfoMgr", e16, "", new Object[0]);
                    m2.s("MicroMsg.ShareMailInfoMgr", "save to config fail", null);
                }
            }
            m2.j("SubCoreQQMail", "summeranrt onAccountPostReset notifyAllFail take[%d]ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }
}
