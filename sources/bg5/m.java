package bg5;

import gg5.w3;

/* loaded from: classes6.dex */
public class m implements zf5.e {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.xweb.pinus.sdk.y f15790a;

    public m() {
        w3.c("PinusStorage", "PinusWebStorage, Default.");
    }

    @Override // zf5.e
    public void a() {
        com.tencent.xweb.pinus.sdk.y yVar = this.f15790a;
        if (yVar != null) {
            yVar.a();
        }
    }

    @Override // zf5.e
    public void b(String str) {
        com.tencent.xweb.pinus.sdk.y yVar = this.f15790a;
        if (yVar != null) {
            yVar.b(str);
            return;
        }
        w3.f("PinusStorage", "delete origin(" + str + ") result is " + k.f15783a.g(80006, new Object[]{str}));
    }

    public m(com.tencent.xweb.pinus.sdk.y yVar) {
        this.f15790a = yVar;
    }
}
