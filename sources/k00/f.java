package k00;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.ub;
import di5.l;
import dz0.a7;
import dz0.w6;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import m00.k0;
import oh5.n;
import pp2.f5;
import q12.j;
import wq4.bx0;
import wq4.l14;
import wq4.wh4;

@cv4.b
/* loaded from: classes9.dex */
public final class f extends w implements l00.e {
    public void Ba(String finderUsername, String source) {
        o.g(finderUsername, "finderUsername");
        o.g(source, "source");
        k12.b.f285577e.l0(finderUsername, source);
    }

    public String Ca() {
        return k12.b.f285577e.A();
    }

    public void Fa(String finderUsername, long j16, int i16) {
        o.g(finderUsername, "finderUsername");
        k12.b bVar = k12.b.f285577e;
        q12.c cVar = new q12.c(finderUsername);
        l14 l14Var = cVar.field_myFinderTabShowWordingExt;
        if (l14Var == null) {
            l14Var = new l14();
        }
        if (i16 == 0) {
            l14Var.set(0, Long.valueOf(j16));
        } else if (i16 == 1) {
            l14Var.set(1, Long.valueOf(j16));
        }
        cVar.field_myFinderTabShowWordingExt = l14Var;
        bVar.P2(cVar, j.D);
    }

    public void aa(l call) {
        o.g(call, "call");
        k12.b.f285577e.p3().f332222i.add(new e(call));
    }

    public String da(String username, String str) {
        o.g(username, "username");
        int i16 = 0;
        q12.b bVarT = k12.a.T(k12.b.f285577e, username, false, 2, null);
        int i17 = bVarT != null ? !bVarT.F0() ? 1 : 0 : 0;
        if (bVarT != null && bVarT.F0()) {
            i16 = 1;
        }
        m2.j("FinderAccountAccessService", "username=" + username + " isOwner=" + i17 + " isClub=" + i16 + " url=" + str, null);
        StringBuilder sb6 = new StringBuilder("isOwner=");
        sb6.append(i17);
        String string = sb6.toString();
        StringBuilder sb7 = new StringBuilder("isClub=");
        sb7.append(i16);
        String strA = ub.a(str, string, sb7.toString());
        o.f(strA, "safelyUrlConcatParam(...)");
        return strA;
    }

    public int fa(String finderUsername) {
        int i16;
        o.g(finderUsername, "finderUsername");
        ((a7) ((k0) n0.c(k0.class))).getClass();
        int iIntValue = ((Number) ((o32.g) ((n) a20.Z0).getValue()).p()).intValue();
        if (iIntValue != -1) {
            return iIntValue;
        }
        boolean zDg = ((w6) ((f5) n0.c(f5.class))).Dg();
        m2.j("FinderAccountAccessService", "showPostEntry :" + zDg + " finderUsername:" + finderUsername, null);
        if (zDg) {
            q12.b bVarR0 = k12.b.f285577e.r0(finderUsername, true);
            if (bVarR0 != null) {
                if ((bVarR0.D0().getInteger(1) & 2) != 0) {
                    i16 = 5;
                } else {
                    int i17 = bVarR0.field_spamStatus;
                    if (i17 == 1) {
                        i16 = 4;
                    } else {
                        i16 = (i17 != 2 ? 0 : 1) != 0 ? 6 : 3;
                    }
                }
                i = i16;
            } else {
                i = 2;
            }
        }
        m2.j("FinderAccountAccessService", "resultState = " + i, null);
        return i;
    }

    public ArrayList ga() {
        ArrayList arrayList = new ArrayList();
        LinkedList<com.tencent.mm.protobuf.g> list = k12.b.f285577e.u1().d().getList(25);
        o.f(list, "getExpt_buffers(...)");
        for (com.tencent.mm.protobuf.g gVar : list) {
            if (gVar != null && gVar.f181696a.length > 0) {
                bx0 bx0Var = new bx0();
                bx0Var.parseFrom(gVar.g());
                arrayList.add(bx0Var);
            }
        }
        return arrayList;
    }

    public wh4 ma(String finderUsername, int i16) {
        Object next;
        o.g(finderUsername, "finderUsername");
        StringBuilder sb6 = new StringBuilder("[getMyFinderTabShowWording] finderUsername:");
        sb6.append(finderUsername);
        sb6.append(" position:");
        sb6.append(i16);
        sb6.append(" size:");
        k12.b bVar = k12.b.f285577e;
        LinkedList list = bVar.u1().d().getList(28);
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        m2.j("FinderAccountAccessService", sb6.toString(), null);
        LinkedList list2 = bVar.u1().d().getList(28);
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (o.b(((wh4) next).getString(0), finderUsername)) {
                    break;
                }
            }
            wh4 wh4Var = (wh4) next;
            if (wh4Var != null) {
                q12.b bVarT = k12.a.T(k12.b.f285577e, finderUsername, false, 2, null);
                l14 l14Var = bVarT != null ? bVarT.field_myFinderTabShowWordingExt : null;
                long j16 = 0;
                if (i16 != 0) {
                    if (i16 == 1 && l14Var != null) {
                        j16 = l14Var.getLong(1);
                    }
                } else if (l14Var != null) {
                    j16 = l14Var.getLong(0);
                }
                if (ya(wh4Var.getLong(2) * 1000) && !ya(j16)) {
                    return wh4Var;
                }
            }
        }
        return null;
    }

    public String sa(Context context) {
        return k12.b.f285577e.D2(context);
    }

    public final boolean ya(long j16) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        long timeInMillis = j16 - new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5)).getTimeInMillis();
        return timeInMillis >= 0 && timeInMillis < 86400000;
    }
}
