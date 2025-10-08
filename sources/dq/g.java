package dq;

import com.tencent.mm.api.IEmojiInfo;
import vj.b7;

/* loaded from: classes10.dex */
public final class g extends u0 {

    /* renamed from: b, reason: collision with root package name */
    public final IEmojiInfo f215331b;

    /* renamed from: c, reason: collision with root package name */
    public final int f215332c;

    /* renamed from: d, reason: collision with root package name */
    public final String f215333d;

    /* renamed from: e, reason: collision with root package name */
    public final int f215334e;

    /* JADX WARN: Illegal instructions before constructor call */
    public g(IEmojiInfo emojiInfo, int i16, String sosDocId, int i17) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        kotlin.jvm.internal.o.g(sosDocId, "sosDocId");
        b7 b7VarO1 = emojiInfo.o1();
        int i18 = b7VarO1 == null ? -1 : w0.f215406a[b7VarO1.ordinal()];
        super((i18 == -1 || i18 == 1) ? 0 : 6);
        this.f215331b = emojiInfo;
        this.f215332c = i16;
        this.f215333d = sosDocId;
        this.f215334e = i17;
    }

    @Override // dq.u0
    public boolean a(Object obj) {
        if (equals(obj) && (obj instanceof g)) {
            g gVar = (g) obj;
            b7 b7VarO1 = gVar.f215331b.o1();
            IEmojiInfo iEmojiInfo = this.f215331b;
            if (b7VarO1 == iEmojiInfo.o1() && gVar.f215331b.getIndex() == iEmojiInfo.getIndex() && gVar.f215331b.q1() == iEmojiInfo.q1() && gVar.f215332c == this.f215332c) {
                return true;
            }
        }
        return false;
    }

    @Override // dq.u0
    public boolean equals(Object obj) {
        if (super.equals(obj) && (obj instanceof g)) {
            g gVar = (g) obj;
            String md52 = gVar.f215331b.getMd5();
            IEmojiInfo iEmojiInfo = this.f215331b;
            if (kotlin.jvm.internal.o.b(md52, iEmojiInfo.getMd5()) || (iEmojiInfo.k1() != 0 && gVar.f215331b.k1() == iEmojiInfo.k1())) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ g(IEmojiInfo iEmojiInfo, int i16, String str, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(iEmojiInfo, i16, (i18 & 4) != 0 ? "" : str, (i18 & 8) != 0 ? 0 : i17);
    }
}
