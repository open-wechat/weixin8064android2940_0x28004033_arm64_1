package m62;

import com.tencent.mm.autogen.events.FinderLiveTipsBarEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.dc;
import gl.m4;
import java.util.Iterator;
import java.util.Vector;
import nt0.kc;
import wq4.s12;

/* loaded from: classes7.dex */
public final class u extends com.tencent.mm.sdk.event.n {
    public u() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        String str;
        dd2.v vVarB;
        FinderLiveTipsBarEvent event = (FinderLiveTipsBarEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        dc dcVar = event.f51645g;
        if (dcVar != null && (str = dcVar.f212594b) != null) {
            x xVar = x.f302881a;
            m4 m4Var = null;
            m2.j("Finder.FinderLiveTipsBarDataEventReceiver", "tipsBarEventListener recv type:" + dcVar.f212593a + ", chatRoomId:" + str, null);
            int i16 = dcVar.f212593a;
            if (i16 == 1) {
                s12 s12Var = dcVar.f212595c;
                if (s12Var == null) {
                    m2.j("Finder.FinderLiveTipsBarDataEventReceiver", "tipsBarEventListener ADD_APPMSG finderShareObject null", null);
                } else {
                    x xVar2 = x.f302881a;
                    String anchorWxUsername = dcVar.f212596d;
                    kotlin.jvm.internal.o.f(anchorWxUsername, "anchorWxUsername");
                    m4 m4Var2 = new m4();
                    m4Var2.field_liveId = ah0.v.Y(s12Var.getString(0));
                    m4Var2.field_hostRoomId = str;
                    m4Var2.field_timeStamp = kc.e();
                    m4Var2.field_anchorWxUsername = anchorWxUsername;
                    m4Var2.field_anchorFinderUsername = s12Var.getString(26);
                    m4Var2.field_anchorFinderNickname = s12Var.getString(25);
                    m4Var2.field_finderObjectId = ah0.v.Y(s12Var.getString(2));
                    m4Var2.field_finderNonceId = s12Var.getString(12);
                    m4Var2.field_sourceType = s12Var.getInteger(15);
                    if (m4Var2.field_liveId == 0) {
                        m2.j("Finder.FinderLiveTipsBarDataEventReceiver", "liveId invalid", null);
                    } else {
                        m4Var = m4Var2;
                    }
                    if (m4Var != null) {
                        x.a(xVar2, m4Var);
                    }
                }
            } else if (i16 == 2 && (vVarB = x.b(x.f302881a)) != null) {
                int iDelete = vVarB.f210271d.delete("FinderLiveTipsBar", "hostRoomId= ? ", new String[]{str});
                if (iDelete < 0) {
                    m2.e("Finder.FinderLiveTipsBarStorage", "deleteByHostRoomId failed, hostRoomId:" + str + ", result:" + iDelete, null);
                } else {
                    Vector vector = dd2.v.f210268g;
                    synchronized (vector) {
                        ah0.v.b0(vector, new dd2.o(str));
                    }
                    Iterator it = ((zq.e) ((zq.c) zq.g.f(wb5.f.class)).all()).iterator();
                    while (true) {
                        zq.f fVar = (zq.f) it;
                        if (!fVar.hasNext()) {
                            break;
                        }
                        zq.q qVar = (zq.q) fVar.next();
                        if (zq.g.d(zq.g.f446839c, qVar)) {
                            ((v35.w) ((wb5.f) ((zq.n) qVar.get()))).b(str);
                        }
                    }
                    vVarB.R0(str);
                    m2.j("Finder.FinderLiveTipsBarStorage", "deleteByHostRoomId, hostRoomId:" + str + ", result:" + iDelete, null);
                }
            }
        }
        return false;
    }
}
