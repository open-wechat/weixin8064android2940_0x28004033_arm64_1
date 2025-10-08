package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.emotion.EmojiIPSetInfo;
import com.tencent.mm.storage.r4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class n implements p0 {

    /* renamed from: a */
    public final boolean f92189a;

    /* renamed from: b */
    public final LinkedList f92190b = new LinkedList();

    /* renamed from: c */
    public final LinkedList f92191c = new LinkedList();

    public n(boolean z16) {
        this.f92189a = z16;
        reset();
    }

    @Override // com.tencent.mm.plugin.emoji.model.p0
    public List b() {
        return this.f92190b;
    }

    @Override // com.tencent.mm.plugin.emoji.model.p0
    public void c() {
        LinkedList linkedList = this.f92191c;
        int i16 = 0;
        for (Object obj : linkedList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            EmojiGroupInfo emojiGroupInfo = (EmojiGroupInfo) obj;
            m2.j("MicroMsg.EmojiMineListDataSource", "updateSort: " + emojiGroupInfo.field_packName + ' ' + i16, null);
            emojiGroupInfo.field_idx = i16;
            i16 = i17;
        }
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().b().v2(linkedList);
    }

    @Override // com.tencent.mm.plugin.emoji.model.p0
    public LinkedList d() {
        return this.f92191c;
    }

    @Override // com.tencent.mm.plugin.emoji.model.p0
    public void onMove(int i16, int i17) {
        EmojiGroupInfo emojiGroupInfo;
        LinkedList linkedList = this.f92190b;
        Object obj = linkedList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        qu1.i iVar = (qu1.i) obj;
        LinkedList<EmojiGroupInfo> linkedList2 = new LinkedList();
        if (iVar instanceof qu1.k) {
            emojiGroupInfo = ((qu1.k) iVar).f340209a;
        } else {
            if (!(iVar instanceof qu1.l)) {
                return;
            }
            LinkedList linkedList3 = ((qu1.l) iVar).f340211b;
            linkedList2.addAll(linkedList3);
            linkedList2.removeFirst();
            Object obj2 = linkedList3.get(0);
            kotlin.jvm.internal.o.d(obj2);
            emojiGroupInfo = (EmojiGroupInfo) obj2;
        }
        qu1.i iVar2 = (qu1.i) ph5.n0.Y(linkedList, i17);
        EmojiGroupInfo emojiGroupInfo2 = iVar2 instanceof qu1.k ? ((qu1.k) iVar2).f340209a : iVar2 instanceof qu1.l ? (EmojiGroupInfo) ((qu1.l) iVar2).f340211b.get(0) : null;
        LinkedList linkedList4 = this.f92191c;
        int iIndexOf = emojiGroupInfo2 != null ? linkedList4.indexOf(emojiGroupInfo2) : 0;
        StringBuilder sb6 = new StringBuilder("onMove: index:");
        sb6.append(i16);
        sb6.append(" -> ");
        sb6.append(i17);
        sb6.append(" (toOriginIndex:");
        sb6.append(iIndexOf);
        sb6.append("), from:");
        sb6.append(emojiGroupInfo.field_packName);
        sb6.append(" toAfter:");
        sb6.append(emojiGroupInfo2 != null ? emojiGroupInfo2.field_packName : null);
        m2.j("MicroMsg.EmojiMineListDataSource", sb6.toString(), null);
        linkedList4.remove(emojiGroupInfo);
        linkedList4.add(iIndexOf, emojiGroupInfo);
        for (EmojiGroupInfo emojiGroupInfo3 : linkedList2) {
            int iIndexOf2 = linkedList4.indexOf(emojiGroupInfo3);
            if (iIndexOf2 <= iIndexOf) {
                m2.j("MicroMsg.EmojiMineListDataSource", "onMove: other group: " + iIndexOf2 + " -> " + iIndexOf + ", " + emojiGroupInfo3.field_packName, null);
                linkedList4.remove(emojiGroupInfo3);
                linkedList4.add(iIndexOf, emojiGroupInfo3);
            }
        }
    }

    @Override // com.tencent.mm.plugin.emoji.model.p0
    public void reset() {
        LinkedList linkedList = this.f92190b;
        linkedList.clear();
        LinkedList linkedList2 = this.f92191c;
        linkedList2.clear();
        linkedList2.addAll(bq.t.g().d());
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            m2.j("MicroMsg.EmojiMineListDataSource", "beforeSort: " + ((EmojiGroupInfo) it.next()).field_packName, null);
        }
        if (!this.f92189a) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList2, 10));
            Iterator it5 = linkedList2.iterator();
            while (it5.hasNext()) {
                arrayList.add(new qu1.k((EmojiGroupInfo) it5.next()));
            }
            linkedList.addAll(arrayList);
            return;
        }
        for (bq.p pVar : bq.p.f17329c.a(linkedList2)) {
            if (!pVar.f17331b.isEmpty()) {
                EmojiIPSetInfo emojiIPSetInfo = pVar.f17330a;
                LinkedList linkedList3 = pVar.f17331b;
                if (emojiIPSetInfo == null) {
                    Object obj = linkedList3.get(0);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    linkedList.add(new qu1.k((EmojiGroupInfo) obj));
                } else {
                    qu1.l lVar = new qu1.l(emojiIPSetInfo);
                    lVar.f340211b.addAll(linkedList3);
                    linkedList.add(lVar);
                }
            }
        }
    }
}
