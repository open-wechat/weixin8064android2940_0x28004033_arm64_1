package com.tencent.wechat.aff.emoticon;

import com.tencent.mm.feature.emoji.i2;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import gf5.b7;
import java.util.ArrayList;
import java.util.Iterator;
import ph5.n0;
import wk5.q0;

/* loaded from: classes9.dex */
class ZIDL__QyxtUAHB extends ZidlBaseBridge {

    /* renamed from: a, reason: collision with root package name */
    public f f202699a;

    public void ZIDL_A(String str, int i16, int i17) {
        ((i2) this.f202699a).getClass();
        if (((s) v.f202741c.a().f202743a.get(str != null ? Integer.valueOf(q0.a(str)) : null)) == null || str == null) {
            return;
        }
        q0.a(str);
    }

    public void ZIDL_B(String str) {
        ((i2) this.f202699a).getClass();
        s sVar = (s) v.f202741c.a().f202743a.get(str != null ? Integer.valueOf(q0.a(str)) : null);
        if (sVar != null) {
            if (str != null) {
                q0.a(str);
            }
            synchronized (sVar) {
                Iterator it = ((ArrayList) sVar.f202738j).iterator();
                while (it.hasNext()) {
                    ((di5.l) it.next()).invoke(o.f202723d);
                }
                ((ArrayList) sVar.f202738j).clear();
            }
        }
    }

    public void ZIDL_C(String str) {
        ((i2) this.f202699a).getClass();
        s sVar = (s) v.f202741c.a().f202743a.get(str != null ? Integer.valueOf(q0.a(str)) : null);
        if (sVar != null) {
            if (str != null) {
                q0.a(str);
            }
            synchronized (sVar) {
                Iterator it = ((ArrayList) sVar.f202738j).iterator();
                while (it.hasNext()) {
                    ((di5.l) it.next()).invoke(o.f202724e);
                }
                ((ArrayList) sVar.f202738j).clear();
            }
        }
    }

    public void ZIDL_D(String str, int i16, boolean z16) {
        f fVar = this.f202699a;
        b7 b7Var = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : b7.EmoticonDesignerListDataType_IPSet : b7.EmoticonDesignerListDataType_SingleEmoji : b7.EmoticonDesignerListDataType_StorePack;
        ((i2) fVar).getClass();
        s sVar = (s) v.f202741c.a().f202743a.get(str != null ? Integer.valueOf(q0.a(str)) : null);
        if (sVar != null) {
            sVar.f202737i.put(b7Var, Boolean.valueOf(z16));
            int i17 = b7Var == null ? -1 : p.f202726a[b7Var.ordinal()];
            if (i17 == 1) {
                ArrayList arrayList = sVar.f202731c;
                int size = arrayList.size();
                ArrayList arrayList2 = sVar.f202734f;
                arrayList2.clear();
                w wVar = w.f202745b;
                ArrayList arrayListC = wVar.c(sVar.f202729a);
                kotlin.jvm.internal.o.f(arrayListC, "getStorePackList(...)");
                arrayList2.addAll(n0.P(arrayListC, size));
                arrayList.clear();
                arrayList.addAll(wVar.c(sVar.f202729a));
            } else if (i17 == 2) {
                ArrayList arrayList3 = sVar.f202732d;
                int size2 = arrayList3.size();
                ArrayList arrayList4 = sVar.f202735g;
                arrayList4.clear();
                w wVar2 = w.f202745b;
                ArrayList arrayListA = wVar2.a(sVar.f202729a);
                kotlin.jvm.internal.o.f(arrayListA, "getEmojiInfoList(...)");
                arrayList4.addAll(n0.P(arrayListA, size2));
                arrayList3.clear();
                arrayList3.addAll(wVar2.a(sVar.f202729a));
            } else if (i17 == 3) {
                ArrayList arrayList5 = sVar.f202733e;
                int size3 = arrayList5.size();
                ArrayList arrayList6 = sVar.f202736h;
                arrayList6.clear();
                w wVar3 = w.f202745b;
                ArrayList arrayListB = wVar3.b(sVar.f202729a);
                kotlin.jvm.internal.o.f(arrayListB, "getIpSetList(...)");
                arrayList6.addAll(n0.P(arrayListB, size3));
                arrayList5.clear();
                arrayList5.addAll(wVar3.b(sVar.f202729a));
            }
            di5.l lVar = sVar.f202739k;
            if (lVar != null) {
                lVar.invoke(o.f202723d);
            }
            sVar.f202739k = null;
        }
    }

    public void ZIDL_E(String str, int i16) {
        ((i2) this.f202699a).getClass();
        s sVar = (s) v.f202741c.a().f202743a.get(str != null ? Integer.valueOf(q0.a(str)) : null);
        if (sVar != null) {
            di5.l lVar = sVar.f202739k;
            if (lVar != null) {
                lVar.invoke(o.f202724e);
            }
            sVar.f202739k = null;
        }
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        this.f202699a = (f) obj;
    }
}
