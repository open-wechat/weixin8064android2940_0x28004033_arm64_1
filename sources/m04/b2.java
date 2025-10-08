package m04;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.SnsGalleryUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f301685d;

    /* renamed from: e */
    public final /* synthetic */ SnsGalleryUI f301686e;

    /* renamed from: f */
    public final /* synthetic */ g f301687f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f301688g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(SnsGalleryUI snsGalleryUI, g gVar, com.tencent.mm.ui.widget.dialog.i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f301686e = snsGalleryUI;
        this.f301687f = gVar;
        this.f301688g = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        b2 b2Var = new b2(this.f301686e, this.f301687f, this.f301688g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        return b2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        Object objInvokeSuspend = ((b2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objD;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f301685d;
        SnsGalleryUI snsGalleryUI = this.f301686e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r rVar = r.f301827a;
            kotlinx.coroutines.x0 x0VarB = us4.m.b(snsGalleryUI);
            AppCompatActivity context = snsGalleryUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            h hVar = new h(x0VarB, context, this.f301687f, new r1(this.f301688g), new s1(snsGalleryUI));
            ph5.p0 p0Var = ph5.p0.f327427d;
            List listC = ph5.b0.c(new w1(snsGalleryUI));
            List listC2 = ph5.b0.c(new a2(snsGalleryUI));
            this.f301685d = 1;
            objD = r.d(rVar, hVar, p0Var, listC, listC2, null, this, 16, null);
            if (objD == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            objD = obj;
        }
        ra1.z0 z0Var = (ra1.z0) objD;
        if (z0Var != null) {
            new e2(snsGalleryUI, z0Var);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1");
        return f0Var;
    }
}
