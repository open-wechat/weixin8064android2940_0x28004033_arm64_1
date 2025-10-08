package bq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.emotion.EmojiIPSetInfo;
import com.tencent.mm.storage.r4;
import java.util.Iterator;
import java.util.LinkedList;
import ph5.n0;
import wq4.bt4;
import wq4.dg0;

/* loaded from: classes4.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    public static final o f17329c = new o(null);

    /* renamed from: a, reason: collision with root package name */
    public EmojiIPSetInfo f17330a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f17331b = new LinkedList();

    public p(EmojiIPSetInfo emojiIPSetInfo) {
        this.f17330a = emojiIPSetInfo;
    }

    public static final void a(bt4 bt4Var) {
        LinkedList linkedList;
        dg0 dg0Var;
        StringBuilder sb6 = new StringBuilder("updateGroupIpInfo: ip:");
        sb6.append((bt4Var == null || (dg0Var = bt4Var.f395909d) == null) ? null : dg0Var.f397355g);
        sb6.append(", group:[");
        sb6.append((bt4Var == null || (linkedList = bt4Var.f395910e) == null) ? null : n0.e0(linkedList, null, null, null, 0, null, null, 63, null));
        sb6.append(']');
        m2.j("MicroMsg.EmojiIPSetGroupInfo", sb6.toString(), null);
        if (bt4Var == null) {
            return;
        }
        uu4.g gVar = EmojiIPSetInfo.f183364v;
        dg0 EmotionSetInfo = bt4Var.f395909d;
        kotlin.jvm.internal.o.f(EmotionSetInfo, "EmotionSetInfo");
        EmojiIPSetInfo emojiIPSetInfoA = gVar.a(EmotionSetInfo);
        String str = emojiIPSetInfoA.field_key;
        if (str == null || str.length() == 0) {
            return;
        }
        r4.f().f183752q.G0(emojiIPSetInfoA);
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = bt4Var.f395910e;
        if (linkedList3 != null) {
            Iterator it = linkedList3.iterator();
            while (it.hasNext()) {
                EmojiGroupInfo emojiGroupInfoR1 = r4.f().b().r1((String) it.next(), false);
                if (emojiGroupInfoR1 != null) {
                    emojiGroupInfoR1.field_ipKey = emojiIPSetInfoA.field_key;
                    linkedList2.add(emojiGroupInfoR1);
                }
            }
        }
        r4.f().b().v2(linkedList2);
    }
}
