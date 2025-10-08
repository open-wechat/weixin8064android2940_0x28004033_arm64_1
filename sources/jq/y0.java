package jq;

import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public final class y0 implements yp.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a1 f282018a;

    public y0(a1 a1Var) {
        this.f282018a = a1Var;
    }

    @Override // yp.q
    public void a(int i16, IEmojiInfo emojiInfo, Object obj) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        boolean z16 = true;
        if (i16 != -1 && i16 != 1) {
            z16 = false;
        }
        if (z16) {
            ah0.v.V(new x0(this.f282018a, emojiInfo, i16));
        }
    }
}
