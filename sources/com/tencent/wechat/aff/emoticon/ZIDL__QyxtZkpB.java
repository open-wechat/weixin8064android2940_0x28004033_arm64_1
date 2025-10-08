package com.tencent.wechat.aff.emoticon;

import com.tencent.mm.feature.emoji.k2;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import java.util.ArrayList;
import ph5.n0;
import wk5.q0;

/* loaded from: classes9.dex */
class ZIDL__QyxtZkpB extends ZidlBaseBridge {

    /* renamed from: a, reason: collision with root package name */
    public m f202700a;

    public void ZIDL_A(String str) {
        ((k2) this.f202700a).getClass();
        k kVar = l.f202717c;
        i iVar = (i) kVar.a().f202719a.get(str != null ? Integer.valueOf(q0.a(str)) : null);
        if (iVar != null) {
            ArrayList arrayList = iVar.f202712c;
            int size = arrayList.size();
            ArrayList arrayList2 = iVar.f202713d;
            arrayList2.clear();
            arrayList2.addAll(n0.P(kVar.a().a(iVar.f202710a), size));
            arrayList.clear();
            arrayList.addAll(kVar.a().a(iVar.f202710a));
            di5.l lVar = iVar.f202714e;
            if (lVar != null) {
                lVar.invoke(g.f202706d);
            }
            iVar.f202714e = null;
        }
    }

    public void ZIDL_B(String str) {
        ((k2) this.f202700a).getClass();
        i iVar = (i) l.f202717c.a().f202719a.get(str != null ? Integer.valueOf(q0.a(str)) : null);
        if (iVar != null) {
            di5.l lVar = iVar.f202714e;
            if (lVar != null) {
                lVar.invoke(g.f202707e);
            }
            iVar.f202714e = null;
        }
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        this.f202700a = (m) obj;
    }
}
