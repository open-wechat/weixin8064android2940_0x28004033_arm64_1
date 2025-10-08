package f10;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.g7;
import com.tencent.mm.storage.o3;
import ht4.y0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import r53.i3;
import rg0.j1;
import xr2.l0;

/* loaded from: classes7.dex */
public class l implements g7 {
    @Override // com.tencent.mm.storage.g7
    public void g(int i16, y0 y0Var, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z16;
        if (j1.a()) {
            l0 l0Var = (l0) n0.c(l0.class);
            l0Var.getClass();
            if (obj instanceof String) {
                if (i16 == 5 || i16 == 4) {
                    StringBuilder sb6 = new StringBuilder();
                    String str = (String) obj;
                    sb6.append(str);
                    sb6.append("@wxcontact");
                    String string = sb6.toString();
                    o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
                    boolean z17 = x8.f182599a;
                    if (str == null) {
                        str = "";
                    }
                    d3 d3VarM = o3VarFa.m(str);
                    if (d3VarM == null) {
                        return;
                    }
                    if (!d3VarM.u2() || d3VarM.r2()) {
                        zr2.a aVar = zr2.a.f447209d;
                        String forcePushId = d3VarM.h1() + "@wxcontact";
                        aVar.getClass();
                        o.g(forcePushId, "forcePushId");
                        m2.j("MicroMsg.ForceNotifyStorage", "isHasSetForceNotify(" + forcePushId + ')', null);
                        ConcurrentHashMap concurrentHashMap = zr2.a.f447211f;
                        if (concurrentHashMap.isEmpty()) {
                            Cursor cursorK = zr2.a.f447210e.k("ForceNotifyData", new String[]{"*"}, "ForcePushId=?", new String[]{forcePushId}, null, null, null, 2);
                            try {
                                o.d(cursorK);
                                if (cursorK.moveToFirst()) {
                                    yr2.j jVar = new yr2.j();
                                    jVar.convertFrom(cursorK);
                                    m2.j("MicroMsg.ForceNotifyStorage", "[isHasSetForceNotify] id:%s %s", forcePushId, jVar);
                                    ai5.b.a(cursorK, null);
                                } else {
                                    ai5.b.a(cursorK, null);
                                }
                            } catch (Throwable th6) {
                                try {
                                    throw th6;
                                } catch (Throwable th7) {
                                    ai5.b.a(cursorK, th6);
                                    throw th7;
                                }
                            }
                        } else {
                            z16 = ((yr2.j) concurrentHashMap.get(forcePushId)) != null;
                        }
                        m2.j("MicroMsg.ForceNotifyService", "[onNotifyChange] Delete contact[%s]  %s", obj, Boolean.valueOf(z16));
                        if (z16) {
                            if (d3VarM.r2()) {
                                l0Var.aa(string, 9);
                            } else {
                                l0Var.aa(string, 7);
                            }
                        }
                    }
                }
            }
        }
    }
}
