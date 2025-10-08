package sf2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.q40;

/* loaded from: classes2.dex */
public final class i implements j5 {

    /* renamed from: d */
    public final q40 f355402d;

    public i(q40 mixItem) {
        kotlin.jvm.internal.o.g(mixItem, "mixItem");
        this.f355402d = mixItem;
        FinderItem finderItem = mixItem.f120264c;
        if (finderItem != null) {
            dl2.t.f214868a.p(finderItem);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0058  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 r11) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sf2.i.d(com.tencent.mm.plugin.finder.feed.model.internal.r0):int");
    }

    @Override // c75.c
    public long getItemId() {
        return this.f355402d.f120268g;
    }

    @Override // c75.c
    public int h() {
        return this.f355402d.f120267f;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("ItemId=");
        q40 q40Var = this.f355402d;
        sb6.append(q40Var.f120268g);
        sb6.append(",ItemType=");
        sb6.append(q40Var.f120267f);
        sb6.append(' ');
        return sb6.toString();
    }
}
