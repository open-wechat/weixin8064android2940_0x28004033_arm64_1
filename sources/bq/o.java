package bq;

import bv4.n0;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.emotion.EmojiIPSetInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public final class o {
    public o(kotlin.jvm.internal.i iVar) {
    }

    public final List a(List emojiGroupInfoList) {
        kotlin.jvm.internal.o.g(emojiGroupInfoList, "emojiGroupInfoList");
        LinkedList<p> linkedList = new LinkedList();
        HashMap map = new HashMap();
        uo4.b bVarFa = ((gz.g) ((qt1.s) n0.c(qt1.s.class))).fa();
        Iterator it = emojiGroupInfoList.iterator();
        while (it.hasNext()) {
            EmojiGroupInfo emojiGroupInfo = (EmojiGroupInfo) it.next();
            String str = emojiGroupInfo.field_ipKey;
            EmojiIPSetInfo emojiIPSetInfoK = bVarFa.k(str);
            if (emojiIPSetInfoK == null) {
                p pVar = new p(null);
                pVar.f17331b.add(emojiGroupInfo);
                linkedList.add(pVar);
            } else {
                p pVar2 = (p) map.get(str);
                if (pVar2 == null) {
                    pVar2 = new p(emojiIPSetInfoK);
                    kotlin.jvm.internal.o.d(str);
                    map.put(str, pVar2);
                    linkedList.add(pVar2);
                }
                pVar2.f17331b.add(emojiGroupInfo);
            }
        }
        for (p pVar3 : linkedList) {
            if (pVar3.f17331b.size() == 1) {
                pVar3.f17330a = null;
            }
        }
        return linkedList;
    }
}
