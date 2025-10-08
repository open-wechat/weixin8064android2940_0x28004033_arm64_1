package s72;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveConfettiView;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ r f353143d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(r rVar, Continuation continuation) {
        super(2, continuation);
        this.f353143d = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f353143d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n nVar = (n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        nVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        r rVar = this.f353143d;
        ViewGroup viewGroup = rVar.f353269g;
        if (viewGroup != null) {
            if (!(viewGroup.getWidth() > 0)) {
                viewGroup = null;
            }
            if (viewGroup != null) {
                int[] iArr = {0, 0};
                viewGroup.getLocationOnScreen(iArr);
                int width = iArr[0] + ((int) ((viewGroup.getWidth() * viewGroup.getScaleX()) / 2));
                int i16 = xi0.i.f423960a;
                int i17 = width - (xi0.i.f423960a / 2);
                int iB = iArr[1] - is4.a.b(viewGroup.getContext(), 40);
                com.tencent.mm.sdk.platformtools.m2.j("LiveConvertCheerUIController", "like pos, x: " + i17 + ", y: " + iB + ", locX: " + iArr[0] + ", locY: " + iArr[1], null);
                FinderLiveConfettiView finderLiveConfettiView = rVar.f353272m;
                if (finderLiveConfettiView != null) {
                    finderLiveConfettiView.f111115m = false;
                }
                if (finderLiveConfettiView != null) {
                    finderLiveConfettiView.setInterval(200L);
                }
                FinderLiveConfettiView finderLiveConfettiView2 = rVar.f353272m;
                if (finderLiveConfettiView2 != null) {
                    finderLiveConfettiView2.f111118p = i17;
                    finderLiveConfettiView2.f111119q = iB;
                }
                if (finderLiveConfettiView2 != null) {
                    finderLiveConfettiView2.setIconAlpha(0.5f);
                }
                FinderLiveConfettiView finderLiveConfettiView3 = rVar.f353272m;
                if (finderLiveConfettiView3 != null) {
                    finderLiveConfettiView3.d();
                }
            }
        }
        rVar.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.drawable.br3));
        arrayList.add(Integer.valueOf(R.drawable.br4));
        arrayList.add(Integer.valueOf(R.drawable.br5));
        arrayList.add(Integer.valueOf(R.drawable.br6));
        arrayList.add(Integer.valueOf(R.drawable.br7));
        arrayList.add(Integer.valueOf(R.drawable.br8));
        FinderLiveConfettiView finderLiveConfettiView4 = rVar.f353272m;
        if (finderLiveConfettiView4 != null) {
            finderLiveConfettiView4.c(arrayList);
        }
        return oh5.f0.f319900a;
    }
}
