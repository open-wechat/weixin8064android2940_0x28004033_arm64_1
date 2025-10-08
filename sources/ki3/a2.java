package ki3;

import com.tencent.mm.vfs.r6;

/* loaded from: classes11.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b2 f289937d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(b2 b2Var) {
        super(0);
        this.f289937d = b2Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        r6 r6VarJ = r6.j(this.f289937d.f289963r.getDir("webview", 0));
        sb6.append(r6VarJ != null ? r6VarJ.o() : null);
        sb6.append("/mmscreenshotedit.png");
        return sb6.toString();
    }
}
