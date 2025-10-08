package jq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.h4;
import com.tencent.mm.storage.i4;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final k f281942d = new k();

    public k() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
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
        return oh5.f0.f319900a;
    }
}
