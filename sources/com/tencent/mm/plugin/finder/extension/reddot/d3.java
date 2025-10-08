package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.plugin.finder.storage.a20;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import wq4.mk2;
import wq4.o61;
import wq4.ok2;
import wq4.rt0;

/* loaded from: classes9.dex */
public final class d3 {

    /* renamed from: a, reason: collision with root package name */
    public final pp2.z8 f99645a;

    /* renamed from: b, reason: collision with root package name */
    public final String f99646b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f99647c;

    /* renamed from: d, reason: collision with root package name */
    public mk2 f99648d;

    public d3(pp2.z8 redDotManager) {
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        this.f99645a = redDotManager;
        this.f99646b = "Finder.RedDotExposeBufferHandler";
    }

    public final LinkedList a(String source) {
        LinkedList<String> list;
        oh5.f0 f0Var;
        boolean z16;
        boolean z17;
        boolean z18;
        kotlin.jvm.internal.o.g(source, "source");
        mk2 mk2Var = this.f99648d;
        String str = this.f99646b;
        if (mk2Var == null || this.f99647c) {
            this.f99647c = false;
            mk2 mk2Var2 = new mk2();
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m311constructorimpl(mk2Var2.parseFrom(com.tencent.mm.sdk.platformtools.x8.h(rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_REDDOT_EXPOSE_INFO_CONFIG_STRING_SYNC, ""))));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "init redDotExposeInfo " + ah0.b0.g(mk2Var2), null);
            this.f99648d = mk2Var2;
        }
        mk2 mk2Var3 = this.f99648d;
        if (mk2Var3 == null || (list = mk2Var3.getList(0)) == null) {
            return null;
        }
        LinkedList linkedList = null;
        for (String str2 : list) {
            kotlin.jvm.internal.o.d(str2);
            ra raVarI0 = this.f99645a.I0(str2);
            boolean z19 = true;
            if (raVarI0 != null) {
                com.tencent.mm.protobuf.g gVar = raVarI0.field_ctrInfo.B;
                if ((gVar != null ? gVar.f181696a.length : 0) > 0) {
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                    }
                    ok2 ok2Var = new ok2();
                    ok2Var.set(2, gVar);
                    linkedList.add(ok2Var);
                }
                if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                    z17 = true;
                } else {
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    z17 = false;
                }
                if (z17 || vs4.c.a()) {
                    z18 = true;
                } else {
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    z18 = false;
                }
                if (z18) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(source);
                    sb6.append(" getRedDotExposeListInfo redDotExposeInfo ");
                    sb6.append(str2);
                    sb6.append(" exposeBuff size=");
                    sb6.append(gVar != null ? Integer.valueOf(gVar.f181696a.length) : null);
                    sb6.append(" content=");
                    sb6.append(gVar != null ? gVar.g() : null);
                    sb6.append('!');
                    com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                }
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                    z16 = true;
                } else {
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    z16 = false;
                }
                if (!z16 && !vs4.c.a()) {
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    z19 = false;
                }
                if (z19) {
                    com.tencent.mm.sdk.platformtools.m2.s(str, source + " getRedDotExposeListInfo redDotExposeInfo " + str2 + " have not ctrl info!", null);
                }
            }
        }
        return linkedList;
    }

    public final void b(o61 resp) {
        Object next;
        kotlin.jvm.internal.o.g(resp, "resp");
        LinkedList list = resp.getList(30);
        kotlin.jvm.internal.o.f(list, "getFinder_config_item(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((rt0) next).getString(0), "reddot_expose_info_config")) {
                    break;
                }
            }
        }
        rt0 rt0Var = (rt0) next;
        if (rt0Var != null) {
            mk2 mk2Var = new mk2();
            try {
                Result.Companion companion = Result.INSTANCE;
                com.tencent.mm.protobuf.g byteString = rt0Var.getByteString(1);
                mk2Var.parseFrom(byteString != null ? byteString.g() : null);
                mk2 mk2Var2 = this.f99648d;
                if (!kotlin.jvm.internal.o.b(mk2Var2 != null ? mk2Var2.getList(0) : null, mk2Var.getList(0))) {
                    this.f99647c = true;
                }
                Result.m311constructorimpl(oh5.f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_REDDOT_EXPOSE_INFO_CONFIG_STRING_SYNC, com.tencent.mm.sdk.platformtools.x8.l(mk2Var.toByteArray()));
            com.tencent.mm.sdk.platformtools.m2.j(this.f99646b, "reddot_expose_info_config " + rt0Var.getByteString(1) + ",needUpdateConfig=" + this.f99647c + ", redDotExposeInfo=" + ah0.b0.g(mk2Var), null);
        }
    }
}
