package dq;

import com.tencent.mm.feature.emoji.api.m6;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.h4;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class e1 extends a {

    /* renamed from: d, reason: collision with root package name */
    public final int f215327d;

    /* renamed from: e, reason: collision with root package name */
    public int f215328e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(u groupInfo, boolean z16) {
        super(groupInfo);
        kotlin.jvm.internal.o.g(groupInfo, "groupInfo");
        if (z16) {
            return;
        }
        LinkedList linkedList = groupInfo.f215400c;
        EmojiGroupInfo emojiGroupInfo = (EmojiGroupInfo) linkedList.getFirst();
        if (emojiGroupInfo != null) {
            zv4 zv4VarC = bq.t.g().c(emojiGroupInfo.field_productID);
            if (zv4VarC != null) {
                i0 i0Var = this.f215307b;
                i0Var.f215362c = zv4VarC;
                if (((m6) bv4.n0.c(m6.class)) != null) {
                    cu1.p.f206136a.b(zv4VarC.f416409d, new h0(i0Var));
                }
                this.f215307b.f215363d = h4.f183430a.a(zv4VarC.f416409d).a();
            }
            this.f215308c.add(this.f215307b);
        }
        int i16 = 0;
        for (Object obj : linkedList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            EmojiGroupInfo emojiGroupInfo2 = (EmojiGroupInfo) obj;
            String str = groupInfo.f215401d;
            if (!(str == null || str.length() == 0) && kotlin.jvm.internal.o.b(groupInfo.f215401d, emojiGroupInfo2.field_productID)) {
                this.f215328e = this.f215308c.size();
            }
            ArrayList<EmojiInfo> arrayListF = bq.t.g().f(emojiGroupInfo2.field_productID);
            for (EmojiInfo emojiInfo : arrayListF) {
                LinkedList linkedList2 = this.f215308c;
                kotlin.jvm.internal.o.d(emojiInfo);
                linkedList2.add(new g(emojiInfo, 2, null, 0, 12, null));
            }
            this.f215327d += arrayListF.size();
            if (i16 < linkedList.size() - 1) {
                this.f215308c.add(new g0());
            }
            i16 = i17;
        }
    }

    @Override // dq.k0
    public int a() {
        return this.f215327d;
    }
}
