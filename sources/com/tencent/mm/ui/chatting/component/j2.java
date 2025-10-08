package com.tencent.mm.ui.chatting.component;

import android.database.Cursor;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.repairer.config.autotranslation.RepairerConfigClearAutoTranslationSysTip;
import com.tencent.mm.ui.chatting.viewitems.wp;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class j2 extends a implements ym.e, s53.z {
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Cursor cursorA;
        boolean zI0 = i0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAutoTranslationComponent", "onChattingEnterAnimEnd() called isSupportChat:" + zI0 + " talker:" + this.f186947d.s().h1() + ' ', null);
        if (zI0) {
            gn.d dVar = gn.d.f254624a;
            gn.d.f254628e = this.f186947d.v();
            gn.d.f254627d = 0;
            String strV = this.f186947d.v();
            j0(strV);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().s0(this, Looper.getMainLooper());
            this.f186947d.h().b(hy4.m.ACTION_UPDATE, false);
            if (v55.c1.f378898a.g(new RepairerConfigClearAutoTranslationSysTip()) == 1) {
                com.tencent.mm.storage.k8 k8VarKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka();
                k8VarKa.getClass();
                if (TextUtils.isEmpty(strV)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgInfoStorage", "getLimitNonSys fail, argument is invalid", null);
                    cursorA = null;
                } else {
                    cursorA = k8VarKa.f183579r.a("select * from " + k8VarKa.ya(strV) + " where" + k8VarKa.Ba(strV) + "AND type IN (10000,10002,570425393,64,855638065,889192497,922746929,268445456,1077936177,603979825) AND isSend=0 order by createTime ASC limit 100", null, 2);
                }
                while (cursorA.moveToNext()) {
                    try {
                        com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
                        i8Var.convertFrom(cursorA);
                        String strJ = i8Var.j();
                        if (strJ != null && strJ.contains("tmpl_type_auto_translation_sys_tip")) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoTranslationSysTipHelper", "removeSysTip talkerMap:" + strV + ", msg: " + i8Var.getMsgId(), null);
                            nt0.g9.f(i8Var.getMsgId(), strV);
                        }
                    } catch (Throwable th6) {
                        try {
                            throw th6;
                        } catch (Throwable th7) {
                            ai5.b.a(cursorA, th6);
                            throw th7;
                        }
                    }
                }
                ai5.b.a(cursorA, null);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().cb(this);
        gn.d dVar = gn.d.f254624a;
        gn.d.f254627d = 0;
        if (dVar.c(gn.d.f254628e) == 1) {
            dVar.e().x(gn.d.f254628e, 0);
        }
    }

    @Override // s53.z
    public void T0(s53.e0 e0Var, s53.d0 d0Var) {
        boolean z16;
        if (d0Var != null) {
            String strV = this.f186947d.v();
            String talker = d0Var.f351944a;
            if (kotlin.jvm.internal.o.b(talker, strV) && i0()) {
                ArrayList msgList = d0Var.f351946c;
                kotlin.jvm.internal.o.f(msgList, "msgList");
                if (msgList.isEmpty()) {
                    z16 = false;
                } else {
                    Iterator it = msgList.iterator();
                    while (it.hasNext()) {
                        if (((com.tencent.mm.storage.i8) it.next()).J0() == 0) {
                            z16 = true;
                            break;
                        }
                    }
                    z16 = false;
                }
                if (z16) {
                    String str = d0Var.f351945b;
                    if (kotlin.jvm.internal.o.b(str, "insert") || kotlin.jvm.internal.o.b(str, "delete")) {
                        kotlin.jvm.internal.o.f(talker, "talker");
                        j0(talker);
                        gn.d dVar = gn.d.f254624a;
                        kotlin.jvm.internal.o.f(talker, "talker");
                        if (dVar.c(talker) == 2) {
                            kotlin.jvm.internal.o.f(msgList, "msgList");
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : msgList) {
                                com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) obj;
                                if (i8Var.J0() == 0 && i8Var.getType() == 1 && com.tencent.mm.plugin.record.ui.k2.b(i8Var.j())) {
                                    arrayList.add(obj);
                                }
                            }
                            gn.d dVar2 = gn.d.f254624a;
                            Iterator it5 = arrayList.iterator();
                            while (it5.hasNext()) {
                                dVar2.f((com.tencent.mm.storage.i8) it5.next());
                            }
                        }
                    }
                }
            }
        }
    }

    public final boolean i0() {
        return (com.tencent.mm.storage.d3.B4(this.f186947d.v()) && !this.f186947d.s().o2()) || com.tencent.mm.storage.d3.E4(this.f186947d.v());
    }

    public final void j0(String talker) {
        Object next;
        Object next2;
        Iterator it = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().q6(talker, false, 5).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (com.tencent.mm.plugin.record.ui.k2.b(((com.tencent.mm.storage.i8) next).j())) {
                    break;
                }
            }
        }
        com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) next;
        if (i8Var == null) {
            return;
        }
        long msgId = i8Var.getMsgId();
        gn.d dVar = gn.d.f254624a;
        kotlin.jvm.internal.o.g(talker, "talker");
        gn.d.f254625b.put(talker, Long.valueOf(msgId));
        List list = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).K;
        kotlin.jvm.internal.o.f(list, "getDataMap(...)");
        Iterator it5 = list.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it5.next();
                if (((com.tencent.mm.storage.i8) next2).getMsgId() == msgId) {
                    break;
                }
            }
        }
        com.tencent.mm.storage.i8 i8Var2 = (com.tencent.mm.storage.i8) next2;
        Object obj = i8Var2 != null ? i8Var2.W1 : null;
        wp wpVar = obj instanceof wp ? (wp) obj : null;
        if (wpVar == null) {
            return;
        }
        wpVar.f192992e = gn.d.f254624a.c(talker);
    }
}
