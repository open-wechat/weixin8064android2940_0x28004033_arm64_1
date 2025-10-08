package y62;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.libpag.PAGFile;

/* loaded from: classes3.dex */
public final class jo extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ to f431028d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo(to toVar, Continuation continuation) {
        super(2, continuation);
        this.f431028d = toVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new jo(this.f431028d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        jo joVar = (jo) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        joVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        to toVar = this.f431028d;
        com.tencent.mm.sdk.platformtools.m2.j(toVar.f431830m, "notify show, animView = " + toVar.P3(), null);
        ViewGroup viewGroup = (ViewGroup) toVar.F3(R.id.szm);
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        MMPAGView mMPAGViewP3 = toVar.P3();
        if (mMPAGViewP3 != null) {
            boolean z16 = toVar.f431832o;
            String str = toVar.f431831n;
            if (z16) {
                RfxPagFile rfxPagFileLoad = toVar.f431834q;
                if (rfxPagFileLoad == null) {
                    rfxPagFileLoad = RfxPagFile.Load(com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets(), str);
                }
                toVar.f431834q = rfxPagFileLoad;
                mMPAGViewP3.setComposition(rfxPagFileLoad);
            } else {
                PAGFile pAGFileLoad = toVar.f431833p;
                if (pAGFileLoad == null) {
                    pAGFileLoad = PAGFile.Load(com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets(), str);
                }
                toVar.f431833p = pAGFileLoad;
                mMPAGViewP3.setComposition(pAGFileLoad);
            }
            mMPAGViewP3.d();
            mMPAGViewP3.setRepeatCount(1);
            mMPAGViewP3.setProgress(0.0d);
            mMPAGViewP3.a(new io(toVar));
            mMPAGViewP3.g();
        }
        return oh5.f0.f319900a;
    }
}
