package c12;

import android.content.Context;
import android.content.res.Resources;
import b12.y;
import bv4.n0;
import com.tencent.mm.autogen.events.FavInitConfirmDialogContentEvent;
import com.tencent.mm.plugin.fav.o;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.w9;
import java.util.LinkedList;
import vz1.d2;
import vz1.g4;
import vz1.o1;
import wq4.al0;
import wq4.tl0;
import wq4.zk0;
import xp4.h1;

/* loaded from: classes7.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws Resources.NotFoundException {
        Object obj;
        w9 w9Var = ((FavInitConfirmDialogContentEvent) iEvent).f51586g;
        Object obj2 = w9Var.f214455f;
        if (obj2 != null && (obj2 instanceof h1) && (obj = w9Var.f214456g) != null && (obj instanceof Context)) {
            d2 d2VarV = ((o) ((g4) n0.c(g4.class))).Ta().v(w9Var.f214452c);
            String str = w9Var.f214453d;
            if (!x8.K0(str) && ((d2VarV != null && d2VarV.field_type == 18) || d2VarV.field_type == 14)) {
                try {
                    LinkedList linkedList = d2VarV.field_favProto.f410838f;
                    int i16 = d2VarV.field_type == 18 ? 1 : 0;
                    while (true) {
                        if (i16 >= linkedList.size()) {
                            break;
                        }
                        zk0 zk0Var = (zk0) linkedList.get(i16);
                        if (str.startsWith(zk0Var.T)) {
                            d2 d2VarClone = d2VarV.clone();
                            d2VarClone.field_type = w9Var.f214454e;
                            d2VarClone.f387299u1 = true;
                            d2VarClone.f387300v1 = d2VarV;
                            d2VarClone.f387301w1 = d2VarV.field_localId + "_" + zk0Var.T;
                            tl0 tl0VarA = xz1.c.a(d2VarV.field_favProto);
                            d2VarClone.field_favProto = tl0VarA;
                            tl0VarA.f410838f = new LinkedList();
                            d2VarClone.field_favProto.f410838f.add(zk0Var);
                            d2VarClone.field_favProto.p(zk0Var.f416077d);
                            al0 al0Var = zk0Var.A1;
                            if (al0Var != null) {
                                int i17 = w9Var.f214454e;
                                if (i17 == 6) {
                                    d2VarClone.field_favProto.i(al0Var.f394861e);
                                } else if (i17 == 5) {
                                    d2VarClone.field_favProto.s(al0Var.f394862f);
                                }
                            }
                            d2VarV = d2VarClone;
                        } else {
                            i16++;
                        }
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.InitConfirmDialogContentListener", "FavInitConfirmDialogContentEvent callback : %s %s", e16.getClass().getSimpleName(), e16.getMessage());
                }
            }
            if (d2VarV == null && !x8.K0(w9Var.f214457h)) {
                d2VarV = o1.A(w9Var.f214457h, 18);
            }
            d2 d2Var = d2VarV;
            h1 h1Var = (h1) w9Var.f214455f;
            Context context = (Context) w9Var.f214456g;
            y.k(h1Var, context, d2Var);
            y.l(h1Var, context, w9Var.f214451b, d2Var, w9Var.f214450a, w9Var.f214458i);
        }
        w9Var.f214452c = 0L;
        w9Var.f214453d = "";
        w9Var.f214455f = null;
        w9Var.f214456g = null;
        return false;
    }
}
