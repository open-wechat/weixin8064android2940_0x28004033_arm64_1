package rb0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wk5.i0;

/* loaded from: classes6.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ String f343905d;

    /* renamed from: e */
    public final /* synthetic */ String f343906e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f343905d = str;
        this.f343906e = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f343905d, this.f343906e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q qVar = (q) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        qVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str = this.f343906e;
        String str2 = this.f343905d;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        t tVar = t.f343909a;
        try {
            String str3 = str2 + "/pkg/assets";
            String str4 = q7.b("PublicResource") + "/anops";
            z7 z7VarA = z7.a(str4);
            String str5 = z7VarA.f199965f;
            if (str5 != null) {
                String strK = e8.k(str5, false, false);
                if (!str5.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            b3 b3Var = a3.f199467a;
            z2 z2VarO = b3Var.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                z7 z7VarA2 = z7.a(str4);
                String str6 = z7VarA2.f199965f;
                if (str6 != null) {
                    String strK2 = e8.k(str6, false, false);
                    if (!str6.equals(strK2)) {
                        z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                    }
                }
                z2 z2VarO2 = b3Var.o(z7VarA2, null);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            r6[] r6VarArrE = new r6(str3).E();
            if (r6VarArrE != null) {
                Iterator itA = kotlin.jvm.internal.c.a(r6VarArrE);
                while (true) {
                    kotlin.jvm.internal.b bVar = (kotlin.jvm.internal.b) itA;
                    if (!bVar.hasNext()) {
                        break;
                    }
                    r6 r6Var = (r6) bVar.next();
                    if (r6Var != null) {
                        String name = r6Var.getName();
                        kotlin.jvm.internal.o.f(name, "getName(...)");
                        if (i0.l(name, "up.img", false)) {
                            tVar.e(str4, r6Var, str);
                        } else {
                            tVar.a(str4, r6Var);
                        }
                    }
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.TLModuleManager", "copyAssetsToWXPublicResource failed: %s", e16.getLocalizedMessage());
            t tVar2 = t.f343909a;
        }
        if (t.f343911c) {
            t.f343914f = str2;
            t.f343915g = str;
            r4 r4VarG = r4.G();
            if (r4VarG != null) {
                r4VarG.putString("WXANOPSLAVR", t.f343915g);
            }
            r4 r4VarG2 = r4.G();
            if (r4VarG2 != null) {
                r4VarG2.putString("WXANOPSLAPH", t.f343914f);
            }
            z zVar = z.f343922a;
            synchronized (z.f343925d) {
                zVar.a();
            }
        }
        return f0.f319900a;
    }
}
