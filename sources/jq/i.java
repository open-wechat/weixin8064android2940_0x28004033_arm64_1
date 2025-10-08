package jq;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.h4;
import com.tencent.mm.storage.i4;
import java.util.LinkedList;
import wq4.r53;
import wq4.xf0;
import wq4.zv4;

/* loaded from: classes4.dex */
public final class i implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f281936a;

    public i(String str, di5.l lVar) {
        this.f281936a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        zv4 zv4Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        m2.j("MicroMsg.EmojiPackSyncManager", "CgiGetEmotionDetail end: " + i16 + ", " + i17, null);
        r53 r53Var = (r53) fVar.f66523d;
        if (i16 == 0 && i17 == 0) {
            ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).da().d().G0(this.f281936a, r53Var, k2.f(a3.f181960a));
            xf0 xf0Var = r53Var.f408766d;
            if (xf0Var != null && (zv4Var = xf0Var.E) != null) {
                int iIntValue = Integer.valueOf(zv4Var.f416409d).intValue();
                i4 i4VarA = h4.f183430a.a(iIntValue);
                StringBuilder sb6 = new StringBuilder("checkPack: checkDesigner ");
                sb6.append(iIntValue);
                sb6.append(' ');
                LinkedList linkedList = i4VarA.f183482b;
                sb6.append(linkedList.size());
                m2.j("MicroMsg.EmojiPackSyncManager", sb6.toString(), null);
                if (linkedList.isEmpty()) {
                    new d(iIntValue, null).b();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
