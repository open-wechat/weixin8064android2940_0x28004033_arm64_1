package gx2;

import android.util.Pair;
import bv4.n0;
import com.tencent.mm.autogen.events.NotifyGroupSolitatireEvent;
import com.tencent.mm.storage.i8;
import dl.ol;
import java.util.concurrent.ConcurrentHashMap;
import nt0.w1;
import sn0.g0;

/* loaded from: classes7.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f256798d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f256799e;

    public k(p pVar, i8 i8Var) {
        this.f256799e = pVar;
        this.f256798d = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jP0;
        p pVar = this.f256799e;
        ConcurrentHashMap concurrentHashMap = pVar.f256812a;
        i8 i8Var = this.f256798d;
        Pair pair = (Pair) concurrentHashMap.remove(Long.valueOf(i8Var.getMsgId()));
        Boolean bool = (Boolean) pVar.f256813b.remove(Long.valueOf(i8Var.getMsgId()));
        o oVar = (o) pVar.f256815d.remove(Long.valueOf(i8Var.getMsgId()));
        if (pair != null) {
            hx2.a aVarF = ((cx2.e) n0.c(cx2.e.class)).aa().f((String) pair.first, (String) pair.second);
            NotifyGroupSolitatireEvent notifyGroupSolitatireEvent = new NotifyGroupSolitatireEvent();
            ol olVar = notifyGroupSolitatireEvent.f51889g;
            olVar.f213771a = 1;
            olVar.f213773c = aVarF.field_key;
            olVar.f213772b = aVarF.field_username;
            bool.booleanValue();
            olVar.getClass();
            if (bool.booleanValue()) {
                i8 i8VarCh = g0.ch(i8Var.V0(), aVarF.field_firstMsgId);
                jP0 = i8VarCh != null ? i8VarCh.P0() : 0L;
            } else {
                jP0 = i8Var.P0();
            }
            notifyGroupSolitatireEvent.f51890h.f213856b = jP0;
            notifyGroupSolitatireEvent.e();
            this.f256799e.c(aVarF, bool.booleanValue(), w1.s(), jP0);
            if (oVar != null) {
                hx2.a aVar = oVar.f256809a;
                aVar.field_msgSvrId = jP0;
                pVar.i(aVar, oVar.f256810b, oVar.f256811c);
            }
        }
    }
}
