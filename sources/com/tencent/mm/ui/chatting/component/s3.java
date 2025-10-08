package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class s3 implements com.tencent.mm.pluginsdk.ui.chat.w {

    /* renamed from: a */
    public final /* synthetic */ vv2.i f188066a;

    /* renamed from: b */
    public final /* synthetic */ u3 f188067b;

    public s3(u3 u3Var, vv2.i iVar) {
        this.f188067b = u3Var;
        this.f188066a = iVar;
    }

    public String a() {
        LinkedList linkedList;
        Object next;
        LinkedList linkedList2;
        dw2.b0 b0Var = (dw2.b0) bv4.n0.c(dw2.b0.class);
        String strV = this.f188067b.f186947d.v();
        int i16 = this.f188066a.f386476d;
        ((mw2.e) b0Var).getClass();
        ew2.c cVar = ((ow2.e) ((ow2.h) ((dw2.e0) bv4.n0.c(dw2.e0.class))).da(strV)).field_extInfo;
        Object obj = null;
        if (cVar == null || (cVar.f224370e & (1 << (i16 - 1))) == 0) {
            return null;
        }
        vv2.m mVarH = com.tencent.mm.plugin.game.commlib.i.h();
        if (mVarH != null && (linkedList = mVarH.f386601d) != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((vv2.i) next).f386476d == i16) {
                    break;
                }
            }
            vv2.i iVar = (vv2.i) next;
            if (iVar != null && (linkedList2 = iVar.f386485p) != null) {
                Iterator it5 = linkedList2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next2 = it5.next();
                    if (kotlin.jvm.internal.o.b(((vv2.z) next2).f386926d, com.tencent.mm.sdk.platformtools.k2.d())) {
                        obj = next2;
                        break;
                    }
                }
                vv2.z zVar = (vv2.z) obj;
                if (zVar != null) {
                    return zVar.f386927e;
                }
            }
        }
        return is4.a.r(com.tencent.mm.sdk.platformtools.i.a(), R.string.fqh);
    }
}
