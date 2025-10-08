package bs0;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.mj_template.album_template.multi_template.MMMusicManager;
import com.tencent.mm.mj_template.api.MaasAlbumTemplateSnsFeedInfo;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;

/* loaded from: classes6.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f17691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f17692e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(d0 d0Var, Continuation continuation) {
        super(2, continuation);
        this.f17692e = d0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f17692e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objS;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f17691d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        d0 d0Var = this.f17692e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MMMusicManager mMMusicManagerL3 = d0Var.L3();
            this.f17691d = 1;
            mMMusicManagerL3.c();
            q2 q2Var = mMMusicManagerL3.f65644o;
            if (q2Var == null || (objS = ((b3) q2Var).S(this)) != aVar) {
                objS = f0Var;
            }
            if (objS == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MaasAlbumTemplateSnsFeedInfo maasAlbumTemplateSnsFeedInfo = d0Var.K3().f65666h;
        if (maasAlbumTemplateSnsFeedInfo != null && maasAlbumTemplateSnsFeedInfo.f65674i) {
            super/*as0.y*/.g1();
            d0Var.f17610y.e("@@no_template@@");
            d0Var.O3(false, false);
        } else if (d0Var.f17610y.f65977q) {
            m2.j("MaasMultiTemplate.MaasAlbumMultiTemplateOverlayUIC", "onPreview: show directly", null);
            d0.I3(d0Var);
        } else {
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            c0Var.f292771d = true;
            Activity context = d0Var.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).f65681h.removeObservers(d0Var.getActivity());
            Activity context2 = d0Var.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((MaasSdkUIC) ((os0.l) zVar2.a((AppCompatActivity) context2).c(os0.l.class))).f65681h.observe(d0Var.getActivity(), new w(d0Var, c0Var));
        }
        return f0Var;
    }
}
