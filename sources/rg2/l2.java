package rg2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f345742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t2 f345743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f345744f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f345745g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(t2 t2Var, RecyclerView recyclerView, WxRecyclerAdapter wxRecyclerAdapter, Continuation continuation) {
        super(2, continuation);
        this.f345743e = t2Var;
        this.f345744f = recyclerView;
        this.f345745g = wxRecyclerAdapter;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l2(this.f345743e, this.f345744f, this.f345745g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f345742d;
        boolean z16 = false;
        t2 t2Var = this.f345743e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = t2Var.f345825n.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                for (ah2.b bVar : j2.f345725a.c(this.f345744f, this.f345745g, ph5.c0.d(new Integer(iIntValue)))) {
                    if (t2.B3(t2Var, iIntValue, bVar)) {
                        t2.D3(t2Var, iIntValue, bVar);
                        if (!arrayList.contains(bVar)) {
                            arrayList.add(bVar);
                        }
                        if (!arrayList2.contains(new Integer(iIntValue))) {
                            arrayList2.add(new Integer(iIntValue));
                        }
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j(t2Var.f345818d, "handleLoopMsg requestSize: " + arrayList2.size() + " objectSize: " + arrayList.size(), null);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            k2 k2Var = new k2(arrayList2, arrayList, t2Var, null);
            this.f345742d = 1;
            if (kotlinx.coroutines.l.g(o0Var, k2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        int iG3 = t2Var.G3();
        AppCompatActivity activity = t2Var.getActivity();
        MMFinderUI mMFinderUI = activity instanceof MMFinderUI ? (MMFinderUI) activity : null;
        if (mMFinderUI != null && mMFinderUI.isPaused()) {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(t2Var.f345818d, "handleLoopMsg next refreshInterval: " + iG3 + " isPagePaused: " + z16, null);
        if (iG3 > 0 && !z16) {
            t2Var.f345827p.sendEmptyMessageDelayed(1, iG3 * 1000);
        }
        return oh5.f0.f319900a;
    }
}
