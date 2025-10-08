package dq;

import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class e extends a {

    /* renamed from: d, reason: collision with root package name */
    public final int f215325d;

    public e(boolean z16, boolean z17) {
        super(v0.b());
        ArrayList<EmojiInfo> arrayListA = bq.t.g().a();
        this.f215325d = arrayListA.size();
        this.f215308c.add(this.f215307b);
        if (z16) {
            this.f215308c.add(new z(0));
        }
        jq.z zVar = jq.k0.f281943q;
        int iA = zVar.b(false).a();
        int iG = zVar.b(false).g();
        int i16 = 0;
        for (EmojiInfo emojiInfo : arrayListA) {
            if (z17 || !ru1.m.l(emojiInfo)) {
                if (i16 >= iG) {
                    break;
                }
                if (i16 >= iA) {
                    LinkedList linkedList = this.f215308c;
                    kotlin.jvm.internal.o.d(emojiInfo);
                    linkedList.add(new g(emojiInfo, 3, null, 0, 12, null));
                } else {
                    LinkedList linkedList2 = this.f215308c;
                    kotlin.jvm.internal.o.d(emojiInfo);
                    linkedList2.add(new g(emojiInfo, 0, null, 0, 12, null));
                }
                i16++;
            }
        }
        if (jq.k0.f281943q.b(false).e()) {
            this.f215308c.add(new e0(0));
        }
    }

    @Override // dq.k0
    public int a() {
        return this.f215325d;
    }
}
