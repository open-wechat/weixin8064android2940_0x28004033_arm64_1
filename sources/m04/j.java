package m04;

import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f301743d;

    /* renamed from: e */
    public /* synthetic */ Object f301744e;

    /* renamed from: f */
    public final /* synthetic */ List f301745f;

    /* renamed from: g */
    public final /* synthetic */ m4 f301746g;

    /* renamed from: h */
    public final /* synthetic */ h f301747h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(List list, m4 m4Var, h hVar, Continuation continuation) {
        super(2, continuation);
        this.f301745f = list;
        this.f301746g = m4Var;
        this.f301747h = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$checkNotReadyConditions$2");
        j jVar = new j(this.f301745f, this.f301746g, this.f301747h, continuation);
        jVar.f301744e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$checkNotReadyConditions$2");
        return jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$checkNotReadyConditions$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$checkNotReadyConditions$2");
        Object objInvokeSuspend = ((j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$checkNotReadyConditions$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$checkNotReadyConditions$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$checkNotReadyConditions$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f301743d;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f301744e;
            List<c> list = this.f301745f;
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (c cVar : list) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials", "checkNotReadyConditions, condition: " + cVar.getName(), null);
                arrayList.add(kotlinx.coroutines.l.b(x0Var, null, null, new i(cVar, this.f301746g, this.f301747h, null), 3, null));
            }
            this.f301743d = 1;
            obj = kotlinx.coroutines.h.a(arrayList, this);
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$checkNotReadyConditions$2");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$checkNotReadyConditions$2");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        Iterable iterable = (Iterable) obj;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!((Boolean) it.next()).booleanValue()) {
                    z16 = false;
                    break;
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$checkNotReadyConditions$2");
        return boolValueOf;
    }
}
