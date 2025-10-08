package m04;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.FlipView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f301728d;

    /* renamed from: e */
    public final /* synthetic */ FlipView f301729e;

    /* renamed from: f */
    public final /* synthetic */ g f301730f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f301731g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(FlipView flipView, g gVar, com.tencent.mm.ui.widget.dialog.i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f301729e = flipView;
        this.f301730f = gVar;
        this.f301731g = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        h0 h0Var = new h0(this.f301729e, this.f301730f, this.f301731g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        return h0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        Object objInvokeSuspend = ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objD;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f301728d;
        FlipView flipView = this.f301729e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r rVar = r.f301827a;
            kotlinx.coroutines.x0 x0VarA = us4.m.a(flipView);
            Context context = flipView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            h hVar = new h(x0VarA, context, this.f301730f, new x(this.f301731g), new y(flipView));
            ph5.p0 p0Var = ph5.p0.f327427d;
            List listC = ph5.b0.c(new c0(flipView));
            List listC2 = ph5.b0.c(new g0(flipView));
            this.f301728d = 1;
            objD = r.d(rVar, hVar, p0Var, listC, listC2, null, this, 16, null);
            if (objD == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            objD = obj;
        }
        ra1.z0 z0Var = (ra1.z0) objD;
        if (z0Var != null) {
            new k0(flipView, z0Var);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        return f0Var;
    }
}
