package y62;

import android.view.ViewGroup;
import com.tencent.mm.autogen.events.FinderLiveShopMsgEvent;
import com.tencent.mm.autogen.events.ResendFinderLiveShopMsgEvent;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.tr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import ld2.u;
import wq4.ej1;
import wq4.g21;
import wq4.sd1;
import wq4.sh2;
import wq4.th1;
import wq4.v61;
import wq4.wu3;
import wq4.xa1;
import y62.cu;
import y62.ju;
import zd2.v0;

/* loaded from: classes3.dex */
public final class ju extends d72.b implements d72.e {

    /* renamed from: w */
    public static final zt f431037w = new zt(null);

    /* renamed from: m */
    public final ArrayList f431038m;

    /* renamed from: n */
    public String f431039n;

    /* renamed from: o */
    public String f431040o;

    /* renamed from: p */
    public boolean f431041p;

    /* renamed from: q */
    public final androidx.lifecycle.j0 f431042q;

    /* renamed from: r */
    public boolean f431043r;

    /* renamed from: s */
    public boolean f431044s;

    /* renamed from: t */
    public final LinkedList f431045t;

    /* renamed from: u */
    public IListener f431046u;

    /* renamed from: v */
    public IListener f431047v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431038m = new ArrayList();
        this.f431042q = new androidx.lifecycle.j0(Boolean.FALSE);
        this.f431045t = new LinkedList();
    }

    public static final String N3(ju juVar) {
        if (!((zd2.v0) juVar.business(zd2.v0.class)).Q && k12.b.f285577e.u1().getInteger(4) != 2) {
            return md2.k4.f304092a.i0(juVar.B3());
        }
        String strS = nt0.w1.s();
        kotlin.jvm.internal.o.d(strS);
        return strS;
    }

    public static final List O3(ju juVar, List list) {
        xa1 xa1Var;
        byte[] bArr;
        juVar.getClass();
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cj0.c cVar = (cj0.c) it.next();
            kotlin.jvm.internal.o.g(cVar, "<this>");
            wu3 wu3Var = null;
            try {
                bArr = cVar.f23973f;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j("LiveShopMsgCommon", "[FinderLiveShopMsg.getAppMsg] e:" + e16.getMessage(), null);
            }
            if (bArr != null) {
                xa1Var = new xa1();
                try {
                    xa1Var.parseFrom(bArr);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
                }
            } else {
                xa1Var = null;
            }
            if (xa1Var != null) {
                r62.l lVar = (r62.l) juVar.business(r62.l.class);
                lVar.getClass();
                qb2.fd fdVarB = lVar.f342840g.b(xa1Var);
                if (fdVarB != null) {
                    qb2.jd jdVar = fdVarB instanceof qb2.jd ? (qb2.jd) fdVarB : null;
                    if (jdVar != null) {
                        int i16 = cVar.f23977j;
                        if (i16 == 0) {
                            wu3Var = wu3.SUCCESS;
                        } else if (i16 == 1) {
                            wu3Var = wu3.FAILED;
                        } else if (i16 == 2) {
                            wu3Var = wu3.LOADING;
                        }
                        kotlin.jvm.internal.o.f(wu3Var, "forNumber(...)");
                        jdVar.s(wu3Var);
                    }
                    linkedList.add(fdVarB);
                }
            }
        }
        return linkedList;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object P3(y62.ju r9, java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ju.P3(y62.ju, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final long Q3() {
        return ((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0);
    }

    public final rf2.e R3() {
        return ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Jd();
    }

    public final boolean S3() {
        Boolean bool = (Boolean) this.f431042q.getValue();
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void T3(String content, String str) {
        kotlin.jvm.internal.o.g(content, "content");
        if (((zd2.v0) business(zd2.v0.class)).Q) {
            return;
        }
        String str2 = this.f431039n;
        if (str2 == null || str2.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveShopMsgDataController", "[postMsg] sessionId empty", null);
            return;
        }
        th1 th1Var = new th1();
        FinderContact finderContact = new FinderContact();
        finderContact.setUsername(((zd2.v0) business(zd2.v0.class)).f444185n);
        th1Var.set(0, finderContact);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        xa1 xa1Var = new xa1();
        xa1Var.set(0, th1Var);
        th1 th1Var2 = new th1();
        md2.k4 k4Var = md2.k4.f304092a;
        th1Var2.set(0, k4Var.o0(getStore().getLiveRoomData()));
        th1Var2.set(11, ((zd2.v0) business(zd2.v0.class)).f444155h);
        th1Var2.set(7, Integer.valueOf(k4Var.h0()));
        xa1Var.set(13, th1Var2);
        sd1 sd1Var = new sd1();
        sd1Var.set(0, content);
        sh2 sh2Var = new sh2();
        vh0.e eVarA = sh0.w.f356154a.a();
        sh2Var.set(0, eVarA != null ? eVarA.B : null);
        sd1Var.set(1, sh2Var);
        xa1Var.set(4, com.tencent.mm.protobuf.g.b(sd1Var.toByteArray()));
        xa1Var.set(1, 20002);
        xa1Var.set(10, 0);
        xa1Var.set(2, str == null ? md2.j4.f304079a.m() : str);
        xa1Var.set(16, Long.valueOf(Q3()));
        h0Var.f292782d = xa1Var;
        com.tencent.mm.sdk.platformtools.m2.j("LiveShopMsgDataController", "[postMsg] sessionId:" + this.f431039n + ", anchorUserName: " + ((zd2.v0) business(zd2.v0.class)).f444185n + ", content:" + content + ", resendClientMsgId:" + str, null);
        r62.l lVar = (r62.l) business(r62.l.class);
        xa1 msg = (xa1) h0Var.f292782d;
        lVar.getClass();
        kotlin.jvm.internal.o.g(msg, "msg");
        qb2.fd fdVarB = lVar.f342840g.b(msg);
        ah0.v.V(new gu(fdVarB, this, str));
        zt ztVar = f431037w;
        oh5.l[] lVarArr = new oh5.l[2];
        String str3 = this.f431039n;
        if (str3 == null) {
            str3 = "";
        }
        lVarArr[0] = new oh5.l("sessionid", str3);
        lVarArr[1] = new oh5.l("sessionid_msg_text", content);
        ztVar.a(7, ph5.c1.j(lVarArr));
        ld2.u.p(this, null, null, new hu(str, h0Var, this, th1Var, fdVarB, content, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        androidx.lifecycle.j0 j0Var;
        ej1 ej1Var;
        androidx.lifecycle.j0 j0Var2;
        ej1 ej1Var2;
        super.onLiveMsg(g21Var);
        StringBuilder sb6 = new StringBuilder("canAskProduct: isBoxLive = ");
        sb6.append(com.tencent.mm.plugin.finder.assist.p0.f96971a.a(getStore().getLiveRoomData()));
        sb6.append(", flag = ");
        sb6.append((g21Var == null || (ej1Var2 = (ej1) g21Var.getCustom(33)) == null) ? null : Long.valueOf(ej1Var2.getLong(7)));
        com.tencent.mm.sdk.platformtools.m2.j("LiveShopMsgDataController", sb6.toString(), null);
        x52.nl nlVar = x52.nl.f420402a;
        if (((Boolean) x52.nl.Q5.p()).booleanValue()) {
            ju juVar = (ju) getStore().controller(ju.class);
            if (juVar == null || (j0Var2 = juVar.f431042q) == null) {
                return;
            }
            j0Var2.postValue(Boolean.TRUE);
            return;
        }
        ju juVar2 = (ju) getStore().controller(ju.class);
        if (juVar2 == null || (j0Var = juVar2.f431042q) == null) {
            return;
        }
        j0Var.postValue(Boolean.valueOf(ah0.v.z((g21Var == null || (ej1Var = (ej1) g21Var.getCustom(33)) == null) ? 0L : ej1Var.getLong(7), 1L)));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        androidx.lifecycle.j0 j0Var;
        ej1 ej1Var;
        androidx.lifecycle.j0 j0Var2;
        ej1 ej1Var2;
        super.onLiveStart(v61Var);
        StringBuilder sb6 = new StringBuilder("canAskProduct: isBoxLive = ");
        sb6.append(com.tencent.mm.plugin.finder.assist.p0.f96971a.a(getStore().getLiveRoomData()));
        sb6.append(", flag = ");
        sb6.append((v61Var == null || (ej1Var2 = (ej1) v61Var.getCustom(68)) == null) ? null : Long.valueOf(ej1Var2.getLong(7)));
        com.tencent.mm.sdk.platformtools.m2.j("LiveShopMsgDataController", sb6.toString(), null);
        x52.nl nlVar = x52.nl.f420402a;
        if (((Boolean) x52.nl.Q5.p()).booleanValue()) {
            ju juVar = (ju) getStore().controller(ju.class);
            if (juVar == null || (j0Var2 = juVar.f431042q) == null) {
                return;
            }
            j0Var2.postValue(Boolean.TRUE);
            return;
        }
        ju juVar2 = (ju) getStore().controller(ju.class);
        if (juVar2 == null || (j0Var = juVar2.f431042q) == null) {
            return;
        }
        j0Var.postValue(Boolean.valueOf(ah0.v.z((v61Var == null || (ej1Var = (ej1) v61Var.getCustom(68)) == null) ? 0L : ej1Var.getLong(7), 1L)));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        IListener iListener = this.f431046u;
        if (iListener != null) {
            iListener.dead();
        }
        final com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f208501e;
        IListener<FinderLiveShopMsgEvent> iListener2 = new IListener<FinderLiveShopMsgEvent>(kcVar) { // from class: com.tencent.mm.plugin.finder.live.controller.LiveVisitorShopMsgDataController$initReceiveMsgListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((k0) kcVar);
                o.e(kcVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
                this.__eventId = 633350705;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLiveShopMsgEvent event = (FinderLiveShopMsgEvent) iEvent;
                o.g(event, "event");
                if (((v0) this.f105705d.business(v0.class)).Q) {
                    return false;
                }
                ju juVar = this.f105705d;
                u.p(juVar, p1.f293216c, null, new cu(juVar, event, null), 2, null);
                return true;
            }
        };
        this.f431046u = iListener2;
        iListener2.alive();
        IListener iListener3 = this.f431047v;
        if (iListener3 != null) {
            iListener3.dead();
        }
        final com.tencent.mm.plugin.finder.live.view.kc kcVar2 = this.f208501e;
        IListener<ResendFinderLiveShopMsgEvent> iListener4 = new IListener<ResendFinderLiveShopMsgEvent>(kcVar2) { // from class: com.tencent.mm.plugin.finder.live.controller.LiveVisitorShopMsgDataController$initResendMsgListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((k0) kcVar2);
                o.e(kcVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
                this.__eventId = -1535684532;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ResendFinderLiveShopMsgEvent event = (ResendFinderLiveShopMsgEvent) iEvent;
                o.g(event, "event");
                tr trVar = event.f52050g;
                String content = trVar.f214179a;
                o.f(content, "content");
                this.f105706d.T3(content, trVar.f214180b);
                return true;
            }
        };
        this.f431047v = iListener4;
        iListener4.alive();
        this.f431042q.observe((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout, new fu(this));
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        IListener iListener = this.f431046u;
        if (iListener != null) {
            iListener.dead();
        }
        this.f431046u = null;
        IListener iListener2 = this.f431047v;
        if (iListener2 != null) {
            iListener2.dead();
        }
        this.f431047v = null;
        this.f431041p = false;
        this.f431038m.clear();
        this.f431039n = null;
        this.f431044s = false;
        this.f431043r = false;
    }
}
