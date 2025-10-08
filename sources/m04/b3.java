package m04;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f301689d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsOnlineVideoActivity f301690e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f301691f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(SnsOnlineVideoActivity snsOnlineVideoActivity, g gVar, Continuation continuation) {
        super(2, continuation);
        this.f301690e = snsOnlineVideoActivity;
        this.f301691f = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        b3 b3Var = new b3(this.f301690e, this.f301691f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        return b3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        Object objInvokeSuspend = ((b3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f301689d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r rVar = r.f301827a;
            SnsOnlineVideoActivity snsOnlineVideoActivity = this.f301690e;
            kotlinx.coroutines.x0 x0VarB = us4.m.b(snsOnlineVideoActivity);
            AppCompatActivity context = snsOnlineVideoActivity.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            h hVar = new h(x0VarB, context, this.f301691f, new w2(snsOnlineVideoActivity), new x2(snsOnlineVideoActivity));
            ph5.p0 p0Var = ph5.p0.f327427d;
            List listC = ph5.b0.c(new z2(snsOnlineVideoActivity));
            a3 a3Var = new a3(snsOnlineVideoActivity);
            this.f301689d = 1;
            if (rVar.c(hVar, p0Var, p0Var, listC, a3Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        return f0Var;
    }
}
