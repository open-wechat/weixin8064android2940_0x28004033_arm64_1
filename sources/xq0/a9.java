package xq0;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426236d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426237e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f426238f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(ShootComposingPluginLayout shootComposingPluginLayout, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f426237e = shootComposingPluginLayout;
        this.f426238f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a9(this.f426237e, this.f426238f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426236d;
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426237e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            shootComposingPluginLayout.z0();
            if (!this.f426238f) {
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                b4Var.f198353c = shootComposingPluginLayout.getContext().getString(R.string.o89);
                b4Var.c();
                shootComposingPluginLayout.u0();
                return oh5.f0.f319900a;
            }
            jr0.z7 z7Var = shootComposingPluginLayout.f65472v;
            this.f426236d = 1;
            obj = z7Var.R(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        shootComposingPluginLayout.getMaterialImportPreviewUIPlugin().d(((Boolean) obj).booleanValue());
        shootComposingPluginLayout.getClosePlugin().setVisibility(0);
        shootComposingPluginLayout.getMaterialImportPreviewUIPlugin().e();
        return oh5.f0.f319900a;
    }
}
