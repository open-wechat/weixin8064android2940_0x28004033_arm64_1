package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.r4;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class m implements p0 {

    /* renamed from: a */
    public final String f92184a;

    /* renamed from: b */
    public final String f92185b;

    /* renamed from: c */
    public final LinkedList f92186c;

    /* renamed from: d */
    public final LinkedList f92187d;

    public m(String ipSetKey) {
        kotlin.jvm.internal.o.g(ipSetKey, "ipSetKey");
        this.f92184a = ipSetKey;
        this.f92185b = "MicroMsg.EmojiMineIPListDataSource";
        this.f92186c = new LinkedList();
        this.f92187d = new LinkedList();
        reset();
    }

    @Override // com.tencent.mm.plugin.emoji.model.p0
    public List b() {
        return this.f92186c;
    }

    @Override // com.tencent.mm.plugin.emoji.model.p0
    public void c() {
        LinkedList linkedList = this.f92187d;
        int i16 = 0;
        for (Object obj : linkedList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            EmojiGroupInfo emojiGroupInfo = (EmojiGroupInfo) obj;
            m2.j(this.f92185b, "updateSort: " + emojiGroupInfo.field_packName + ' ' + i16, null);
            emojiGroupInfo.field_idx = i16;
            i16 = i17;
        }
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().b().v2(linkedList);
    }

    @Override // com.tencent.mm.plugin.emoji.model.p0
    public LinkedList d() {
        return this.f92187d;
    }

    @Override // com.tencent.mm.plugin.emoji.model.p0
    public void onMove(int i16, int i17) {
        LinkedList linkedList = this.f92186c;
        Object obj = linkedList.get(i16);
        qu1.k kVar = obj instanceof qu1.k ? (qu1.k) obj : null;
        EmojiGroupInfo emojiGroupInfo = kVar != null ? kVar.f340209a : null;
        Object obj2 = linkedList.get(i17);
        qu1.k kVar2 = obj2 instanceof qu1.k ? (qu1.k) obj2 : null;
        EmojiGroupInfo emojiGroupInfo2 = kVar2 != null ? kVar2.f340209a : null;
        LinkedList linkedList2 = this.f92187d;
        int iA0 = ph5.n0.a0(linkedList2, emojiGroupInfo);
        int iA02 = ph5.n0.a0(linkedList2, emojiGroupInfo2);
        StringBuilder sb6 = new StringBuilder("onMove: ");
        sb6.append(emojiGroupInfo != null ? emojiGroupInfo.field_packName : null);
        sb6.append(" -> ");
        sb6.append(emojiGroupInfo2 != null ? emojiGroupInfo2.field_packName : null);
        sb6.append("; originList:");
        sb6.append(iA0);
        sb6.append(" -> ");
        sb6.append(iA02);
        m2.j(this.f92185b, sb6.toString(), null);
        if (iA0 >= 0 && iA0 < linkedList2.size()) {
            if (iA02 >= 0 && iA02 < linkedList2.size()) {
                Object objRemove = linkedList2.remove(iA0);
                kotlin.jvm.internal.o.f(objRemove, "removeAt(...)");
                linkedList2.add(iA02, (EmojiGroupInfo) objRemove);
            }
        }
    }

    @Override // com.tencent.mm.plugin.emoji.model.p0
    public void reset() {
        LinkedList linkedList = this.f92186c;
        linkedList.clear();
        LinkedList<EmojiGroupInfo> linkedList2 = this.f92187d;
        linkedList2.clear();
        linkedList2.addAll(bq.t.g().d());
        for (EmojiGroupInfo emojiGroupInfo : linkedList2) {
            if (kotlin.jvm.internal.o.b(emojiGroupInfo.field_ipKey, this.f92184a)) {
                linkedList.add(new qu1.k(emojiGroupInfo));
            }
        }
    }
}
