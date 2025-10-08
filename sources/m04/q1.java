package m04;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class q1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f301819d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsFlexibleVideoActivity f301820e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f301821f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ty3.j0 f301822g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f301823h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(SnsFlexibleVideoActivity snsFlexibleVideoActivity, g gVar, ty3.j0 j0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f301820e = snsFlexibleVideoActivity;
        this.f301821f = gVar;
        this.f301822g = j0Var;
        this.f301823h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        q1 q1Var = new q1(this.f301820e, this.f301821f, this.f301822g, this.f301823h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        return q1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        Object objInvokeSuspend = ((q1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f301819d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r rVar = r.f301827a;
            SnsFlexibleVideoActivity snsFlexibleVideoActivity = this.f301820e;
            kotlinx.coroutines.x0 x0VarB = us4.m.b(snsFlexibleVideoActivity);
            AppCompatActivity context = snsFlexibleVideoActivity.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            g gVar = this.f301821f;
            ty3.j0 j0Var = this.f301822g;
            h hVar = new h(x0VarB, context, gVar, new m1(j0Var), new n1(this.f301823h));
            ph5.p0 p0Var = ph5.p0.f327427d;
            List listC = ph5.b0.c(new o1(j0Var));
            p1 p1Var = p1.f301813d;
            this.f301819d = 1;
            if (rVar.c(hVar, p0Var, p0Var, listC, p1Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        return f0Var;
    }
}
