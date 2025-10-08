package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import android.os.Handler;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.ChattingAnimFrame;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

@ym.c(exportInterface = hx4.h0.class)
/* loaded from: classes10.dex */
public final class j8 extends a implements hx4.h0, s53.z {

    /* renamed from: f */
    public boolean f187576f;

    /* renamed from: g */
    public boolean f187577g;

    /* renamed from: h */
    public com.tencent.mm.storage.i8 f187578h;

    /* renamed from: o */
    public com.tencent.mm.storage.i8 f187582o;

    /* renamed from: e */
    public final String f187575e = "MicroMsg.EmojiEggComponent";

    /* renamed from: i */
    public final com.tencent.mm.ui.chatting.c9 f187579i = new com.tencent.mm.ui.chatting.c9();

    /* renamed from: m */
    public final sp.q f187580m = new sp.q();

    /* renamed from: n */
    public final HashMap f187581n = new HashMap();

    /* renamed from: p */
    public final di5.l f187583p = new x7(this);

    /* renamed from: q */
    public final di5.l f187584q = new u7(this);

    /* renamed from: r */
    public final di5.l f187585r = new g8(this);

    /* renamed from: s */
    public Runnable f187586s = w7.f188292d;

    /* renamed from: t */
    public final ViewTreeObserver.OnScrollChangedListener f187587t = new f8(this);

    /* renamed from: u */
    public final oh5.g f187588u = oh5.h.a(new b8(this));

    /* renamed from: v */
    public final oh5.g f187589v = oh5.h.a(new y7(this));

    /* renamed from: w */
    public final oh5.g f187590w = oh5.h.a(new a8(this));

    /* renamed from: x */
    public final sp.b f187591x = new i8(this);

    /* JADX WARN: Removed duplicated region for block: B:80:0x0087  */
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.j8.C():void");
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        j0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        this.f187577g = false;
        j0();
    }

    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
        if (i16 == 3001) {
            this.f187579i.getClass();
        }
    }

    @Override // s53.z
    public void T0(s53.e0 msgStorage, s53.d0 notifyInfo) {
        Object obj;
        kotlin.jvm.internal.o.g(msgStorage, "msgStorage");
        kotlin.jvm.internal.o.g(notifyInfo, "notifyInfo");
        boolean z16 = this.f187576f;
        di5.l lVar = this.f187584q;
        ArrayList msgList = notifyInfo.f351946c;
        String str = notifyInfo.f351945b;
        if (z16) {
            if (com.tencent.mm.sdk.platformtools.x8.D0("insert", str)) {
                kotlin.jvm.internal.o.f(msgList, "msgList");
                ArrayList arrayList = new ArrayList();
                Iterator it = msgList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((Boolean) ((u7) lVar).invoke(next)).booleanValue()) {
                        arrayList.add(next);
                    }
                }
                Iterator it5 = arrayList.iterator();
                if (it5.hasNext()) {
                    Object next2 = it5.next();
                    if (it5.hasNext()) {
                        long msgId = ((com.tencent.mm.storage.i8) next2).getMsgId();
                        do {
                            Object next3 = it5.next();
                            long msgId2 = ((com.tencent.mm.storage.i8) next3).getMsgId();
                            if (msgId < msgId2) {
                                next2 = next3;
                                msgId = msgId2;
                            }
                        } while (it5.hasNext());
                    }
                    obj = next2;
                } else {
                    obj = null;
                }
                this.f187578h = (com.tencent.mm.storage.i8) obj;
                return;
            }
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.D0("insert", str)) {
            kotlin.jvm.internal.o.f(msgList, "msgList");
            ArrayList arrayList2 = new ArrayList();
            Iterator it6 = msgList.iterator();
            while (it6.hasNext()) {
                Object next4 = it6.next();
                if (((Boolean) ((u7) lVar).invoke(next4)).booleanValue()) {
                    arrayList2.add(next4);
                }
            }
            v7 v7Var = new v7(this, false, arrayList2);
            this.f187586s = v7Var;
            ah0.v.W(v7Var);
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("update", str)) {
            kotlin.jvm.internal.o.f(msgList, "msgList");
            ArrayList arrayList3 = new ArrayList();
            Iterator it7 = msgList.iterator();
            while (it7.hasNext()) {
                Object next5 = it7.next();
                com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) next5;
                if ((i8Var.F & 4) == 4 || i8Var.getType() == 10000) {
                    arrayList3.add(next5);
                }
            }
            ah0.v.V(new d8(arrayList3, this));
        }
        kotlin.jvm.internal.o.f(msgList, "msgList");
        di5.l lVar2 = this.f187585r;
        ArrayList arrayList4 = new ArrayList();
        Iterator it8 = msgList.iterator();
        while (it8.hasNext()) {
            Object next6 = it8.next();
            if (((Boolean) ((g8) lVar2).invoke(next6)).booleanValue()) {
                arrayList4.add(next6);
            }
        }
        ah0.v.V(new e8(arrayList4, this));
    }

    @Override // p55.i
    public void e(int i16) {
        if (i16 != 0) {
            l0();
        }
    }

    public final q15.h i0() {
        return (q15.h) ((oh5.n) this.f187590w).getValue();
    }

    public final void j0() {
        ah0.v.B(this.f187586s);
        this.f187586s = h8.f187499d;
        ((ChattingUIFragment) this.f186947d.f315266n).A.getViewTreeObserver().removeOnScrollChangedListener(this.f187587t);
        com.tencent.mm.ui.chatting.c9 c9Var = this.f187579i;
        c9Var.getClass();
        c9Var.h();
        c9Var.getClass();
        dz.a aVar = (dz.a) ((ez.e) bv4.n0.c(ez.e.class));
        aVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EggSpringFeatureService", "cleanPrefetch: ", null);
        HashSet hashSet = (HashSet) aVar.f217040d;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ((d20.a0) ((e20.f) bv4.n0.c(e20.f.class))).getClass();
            com.tencent.mm.plugin.game.luggage.p1.f(str);
        }
        hashSet.clear();
        c9Var.f186898n = null;
        this.f187580m.d();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().cb(this);
        this.f187581n.clear();
        this.f187582o = null;
    }

    public void k0() {
        int paddingTop = ((kx4.l) ((kx4.m) this.f186947d.f315255c.a(kx4.m.class))).f186947d.o().getPaddingTop();
        com.tencent.mm.sdk.platformtools.m2.j(this.f187575e, "updateTipsBarHeight: " + paddingTop, null);
        com.tencent.mm.ui.chatting.c9 c9Var = this.f187579i;
        if (c9Var.f186893i != paddingTop) {
            c9Var.f186893i = paddingTop;
            ChattingAnimFrame chattingAnimFrame = c9Var.f186886b;
            if (chattingAnimFrame != null) {
                chattingAnimFrame.setPadding(0, paddingTop, 0, 0);
            }
        }
    }

    public final void l0() {
        sp.b viewProvider = this.f187591x;
        this.f187580m.e(viewProvider);
        q15.h hVar = this.f187579i.f186887c;
        if (hVar == null) {
            return;
        }
        kotlin.jvm.internal.o.g(viewProvider, "viewProvider");
        while (true) {
            ArrayList arrayList = hVar.f332332t;
            if (!(!arrayList.isEmpty())) {
                return;
            }
            q15.c cVar = (q15.c) ph5.n0.V(arrayList);
            long j16 = cVar.f332319c.f323704b;
            if (j16 != 0 && ((i8) viewProvider).b(j16) == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MEChattingMgr", "[ME]: onChattingViewUpdate: view not found for msgId = " + j16, null);
                return;
            }
            hVar.R(hVar.f332330r, cVar.f332318b, cVar.f332319c);
            arrayList.remove(0);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.y4
    public void r(float f16, boolean z16) {
        l0();
    }

    @Override // p55.i
    public void v(int i16) {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        sp.q qVar = this.f187580m;
        if (qVar.f357814a == null) {
            qVar.f357814a = (FrameLayout) this.f186947d.g().findViewById(R.id.bl0);
        }
        this.f187576f = false;
        com.tencent.mm.storage.i8 i8Var = this.f187578h;
        if (i8Var != null) {
            v7 v7Var = new v7(this, true, ph5.b0.c(i8Var));
            this.f187586s = v7Var;
            ah0.v.W(v7Var);
        }
        this.f187578h = null;
        i0().getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MEChattingMgr", "[ME] start: " + bv4.n0.c(com.tencent.mm.plugin.magicbrush.j4.class), null);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        this.f187576f = true;
        com.tencent.mm.ui.chatting.c9 c9Var = this.f187579i;
        c9Var.getClass();
        c9Var.h();
        this.f187580m.d();
        q15.h hVarI0 = i0();
        hVarI0.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MEChattingMgr", "[ME] stop", null);
        Handler handler = hVarI0.f332328p;
        Runnable runnable = hVarI0.f332335w;
        handler.removeCallbacks(runnable);
        ((q15.d) runnable).run();
    }
}
