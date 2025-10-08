package com.tencent.mm.ui.chatting.component;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.rt4;
import wq4.st4;

/* loaded from: classes7.dex */
public class g5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f187420d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h5 f187421e;

    public g5(h5 h5Var, Map map) {
        this.f187421e = h5Var;
        this.f187420d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = this.f187420d;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            long jLongValue = ((Long) it.next()).longValue();
            com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(((rt4) map.get(Long.valueOf(jLongValue))).f409276d, jLongValue);
            if (i8VarCh != null && i8VarCh.getMsgId() == jLongValue) {
                de3.j jVar = (de3.j) bv4.n0.c(de3.j.class);
                String strJ = i8VarCh.j();
                ((ce3.l) jVar).getClass();
                rt4 rt4VarE = v55.s0.e(strJ);
                rt4 rt4VarJ0 = this.f187421e.j0((rt4) map.get(Long.valueOf(jLongValue)), rt4VarE);
                LinkedList linkedList = rt4VarJ0.f409277e;
                try {
                    if (linkedList.size() > 0) {
                        ((st4) linkedList.getLast()).f410160n = 1;
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingPatMsgUpdateComponent", e16, "", new Object[0]);
                }
                i8VarCh.g1(((ce3.l) ((de3.j) bv4.n0.c(de3.j.class))).Ra(rt4VarJ0));
                i8VarCh.setType(922746929);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(jLongValue, i8VarCh, true);
            }
        }
        map.clear();
    }
}
