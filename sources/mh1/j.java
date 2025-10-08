package mh1;

import com.tencent.mm.sdk.platformtools.u2;
import java.io.File;

/* loaded from: classes11.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f304952d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f304953e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f304954f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, String str, boolean z16) {
        super(0);
        this.f304952d = kVar;
        this.f304953e = str;
        this.f304954f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        r rVarC;
        k kVar = this.f304952d;
        u2 u2Var = kVar.f304957c;
        String str = this.f304953e;
        r rVar = (r) u2Var.get(str);
        if (rVar != null) {
            return rVar;
        }
        u2 u2Var2 = kVar.f304957c;
        if (!this.f304954f) {
            rVarC = kVar.f304955a.c(str);
            if (rVarC != null) {
                u2Var2.put(str, rVarC);
                return rVarC;
            }
            return null;
        }
        File file = new File(str);
        r rVarB = kVar.b(file.getParent());
        if (rVarB != null) {
            String name = file.getName();
            kotlin.jvm.internal.o.f(name, "getName(...)");
            rVarC = rVarB.d(name, true);
            if (rVarC != null) {
                u2Var2.put(str, rVarC);
                return rVarC;
            }
        }
        return null;
    }
}
