package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f426869d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f426870e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426871f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(String str, float f16, ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426869d = str;
        this.f426870e = f16;
        this.f426871f = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z7(this.f426869d, this.f426870e, this.f426871f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z7 z7Var = (z7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ir0.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426871f;
        ma templateUIPlugin = shootComposingPluginLayout.getTemplateUIPlugin();
        templateUIPlugin.getClass();
        String templateId = this.f426869d;
        kotlin.jvm.internal.o.g(templateId, "templateId");
        x9 x9Var = templateUIPlugin.f426561h;
        x9Var.getClass();
        u9 u9Var = x9Var.f426838h;
        boolean zB = kotlin.jvm.internal.o.b(u9Var != null ? u9Var.f426763a : null, templateId);
        float f16 = this.f426870e;
        if (zB) {
            x9Var.f426838h = new u9(templateId, (int) (100 * f16));
            Iterator it = x9Var.f426836f.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (kotlin.jvm.internal.o.b(((hi3.o) it.next()).f261957b, templateId)) {
                    break;
                }
                i16++;
            }
            if (i16 >= 0) {
                x9Var.notifyItemChanged(x9Var.x(i16), v9.f426782d);
            }
        }
        ir0.n nVar = shootComposingPluginLayout.D1;
        if (nVar != null) {
            kotlin.jvm.internal.o.g(templateId, "templateId");
            ir0.c cVarA = nVar.a();
            if (cVarA != null && (f0Var = cVarA.f272076g) != null) {
                Iterator it5 = ((LinkedHashMap) f0Var.f272111h).values().iterator();
                while (it5.hasNext()) {
                    ir0.d0 d0Var = ((ir0.e0) it5.next()).f272100a;
                    d0Var.getClass();
                    ir0.t tVar = d0Var.f272093i;
                    tVar.getClass();
                    ir0.u uVar = tVar.f272154h;
                    if (kotlin.jvm.internal.o.b(uVar != null ? uVar.f272157a : null, templateId)) {
                        tVar.f272154h = new ir0.u(templateId, Integer.valueOf((int) (100 * f16)));
                        Iterator it6 = ((ArrayList) tVar.f272153g).iterator();
                        int i17 = 0;
                        while (true) {
                            if (!it6.hasNext()) {
                                i17 = -1;
                                break;
                            }
                            if (kotlin.jvm.internal.o.b(((hi3.o) it6.next()).f261957b, templateId)) {
                                break;
                            }
                            i17++;
                        }
                        if (i17 >= 0) {
                            tVar.notifyItemChanged(i17, 0);
                        }
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
