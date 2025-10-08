package jq;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a1 f282014d;

    /* renamed from: e */
    public final /* synthetic */ IEmojiInfo f282015e;

    /* renamed from: f */
    public final /* synthetic */ int f282016f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(a1 a1Var, IEmojiInfo iEmojiInfo, int i16) {
        super(0);
        this.f282014d = a1Var;
        this.f282015e = iEmojiInfo;
        this.f282016f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        v0 v0Var;
        u0 u0Var = (u0) this.f282014d.f281910b.remove(this.f282015e.getMd5());
        if (u0Var != null && (v0Var = this.f282014d.f281911c) != null) {
            int i16 = this.f282016f;
            k0 k0Var = ((h0) v0Var).f281935a;
            synchronized (k0Var.f281963p) {
                EmojiInfo emojiInfo = u0Var.f282010a;
                m2.j(k0Var.f281950c, "onLoaderFin: " + emojiInfo.getMd5() + ' ' + i16 + ", " + u0Var.f282011b, null);
                k0Var.f281957j.remove(emojiInfo.getMd5());
                if (k0Var.f281957j.size() <= 0) {
                    k0Var.f281955h = false;
                }
                k0Var.f281960m++;
                int i17 = u0Var.f282011b;
                k0Var.f281949b.getClass();
                if ((i17 % 5 == 3) || !k0Var.f281955h) {
                    int i18 = i17 + 1;
                    if (k0Var.f281952e < i18) {
                        k0Var.f281952e = i18;
                    }
                    int i19 = k0Var.f281951d;
                    int i26 = k0Var.f281960m + i19;
                    k0Var.f281951d = i26;
                    int i27 = k0Var.f281953f;
                    if (i26 == i27 && i27 == k0Var.f281954g) {
                        k0Var.f281956i = true;
                    }
                    if (!k0Var.f281955h) {
                        k0Var.f281952e = i27;
                    }
                    Iterator it = k0Var.f281958k.iterator();
                    while (it.hasNext()) {
                        ((e0) it.next()).a(k0Var.f281951d - i19);
                    }
                    k0Var.f281960m = 0;
                }
            }
        }
        a1 a1Var = this.f282014d;
        a1Var.getClass();
        ah0.v.V(new w0(a1Var));
        return oh5.f0.f319900a;
    }
}
