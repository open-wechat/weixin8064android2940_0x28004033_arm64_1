package dq;

import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class c extends a {

    /* renamed from: d, reason: collision with root package name */
    public final int f215314d;

    public c(boolean z16) {
        super(v0.a());
        ArrayList<EmojiInfo> arrayListB = bq.t.g().b(true);
        this.f215314d = arrayListB.size();
        if (arrayListB.isEmpty()) {
            if (z16) {
                this.f215308c.add(new b());
                return;
            }
            return;
        }
        this.f215308c.add(this.f215307b);
        if (z16) {
            this.f215308c.add(new z(1));
        }
        jq.z zVar = jq.k0.f281943q;
        int iA = zVar.a(false).a();
        int iG = zVar.a(false).g();
        int i16 = 0;
        for (EmojiInfo emojiInfo : arrayListB) {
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
                linkedList2.add(new g(emojiInfo, 1, null, 0, 12, null));
            }
            i16++;
        }
        if (jq.k0.f281943q.a(false).e()) {
            this.f215308c.add(new e0(1));
        }
    }

    @Override // dq.k0
    public int a() {
        return this.f215314d;
    }
}
