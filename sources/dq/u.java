package dq;

import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.emotion.EmojiIPSetInfo;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class u extends r {

    /* renamed from: b */
    public final EmojiIPSetInfo f215399b;

    /* renamed from: c */
    public final LinkedList f215400c;

    /* renamed from: d */
    public String f215401d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(EmojiIPSetInfo info) {
        super(4);
        kotlin.jvm.internal.o.g(info, "info");
        this.f215399b = info;
        this.f215400c = new LinkedList();
    }

    @Override // dq.r
    public boolean a(String groupId) {
        boolean z16;
        kotlin.jvm.internal.o.g(groupId, "groupId");
        if (super.a(groupId)) {
            return true;
        }
        LinkedList linkedList = this.f215400c;
        if ((linkedList instanceof Collection) && linkedList.isEmpty()) {
            z16 = false;
        } else {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.o.b(((EmojiGroupInfo) it.next()).field_productID, groupId)) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        return z16;
    }

    @Override // dq.r
    public boolean b(Object obj) {
        boolean z16;
        if (!super.b(obj) || !(obj instanceof u)) {
            return false;
        }
        LinkedList newList = ((u) obj).f215400c;
        LinkedList oldList = this.f215400c;
        kotlin.jvm.internal.o.g(newList, "newList");
        kotlin.jvm.internal.o.g(oldList, "oldList");
        if (newList.size() != oldList.size()) {
            z16 = false;
            break;
        }
        Iterator it = newList.iterator();
        Iterator it5 = oldList.iterator();
        while (it.hasNext() && it5.hasNext()) {
            EmojiGroupInfo emojiGroupInfo = (EmojiGroupInfo) it.next();
            EmojiGroupInfo emojiGroupInfo2 = (EmojiGroupInfo) it5.next();
            if (!(kotlin.jvm.internal.o.b(emojiGroupInfo.field_productID, emojiGroupInfo2.field_productID) && emojiGroupInfo.field_idx == emojiGroupInfo2.field_idx)) {
                z16 = false;
                break;
            }
        }
        z16 = true;
        return z16;
    }

    @Override // dq.r
    public String c() {
        String field_key = this.f215399b.field_key;
        kotlin.jvm.internal.o.f(field_key, "field_key");
        return field_key;
    }

    @Override // dq.r
    public String d() {
        String str = this.f215399b.field_panelUrl;
        return str == null ? "" : str;
    }

    @Override // dq.r
    public String e() {
        String str = this.f215399b.field_title;
        return str == null ? "" : str;
    }
}
