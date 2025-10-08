package jq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f281927d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f281928e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(k0 k0Var, boolean z16) {
        super(0);
        this.f281927d = k0Var;
        this.f281928e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        k0 k0Var = this.f281927d;
        Byte[] bArr = k0Var.f281963p;
        boolean z16 = this.f281928e;
        synchronized (bArr) {
            List listA = k0Var.f281948a.a();
            k0Var.f281954g = listA.size();
            if (!k0Var.f281955h) {
                Iterator it = listA.iterator();
                boolean z17 = false;
                int i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    if (!((EmojiInfo) it.next()).E0()) {
                        break;
                    }
                    i16++;
                }
                if (i16 < 0 || i16 >= listA.size()) {
                    int i17 = k0Var.f281954g;
                    k0Var.f281953f = i17;
                    k0Var.f281951d = i17;
                    k0Var.f281952e = i17;
                    k0Var.f281956i = true;
                    ah0.v.V(new f0(k0Var));
                } else {
                    k0Var.f281951d = i16;
                    if (i16 < ((a0) k0Var.f281949b).a()) {
                        k0Var.f281953f = ((a0) k0Var.f281949b).a();
                    } else {
                        k0Var.f281953f = k0Var.f281951d;
                    }
                    k0Var.f281952e = k0Var.f281951d;
                    k0Var.f281956i = k0Var.f281953f == k0Var.f281954g;
                }
                m2.j(k0Var.f281950c, "checkSyncEmoji: " + k0Var.f281951d + ", " + k0Var.f281953f + ", " + k0Var.f281956i, null);
                if (z16) {
                    synchronized (k0Var.f281963p) {
                        m2.j(k0Var.f281950c, "start: ", null);
                        if (k0Var.f281956i) {
                            k0Var.f281955h = false;
                        } else if (!k0Var.f281955h) {
                            z17 = true;
                        }
                        if (z17) {
                            k0Var.h();
                        }
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
