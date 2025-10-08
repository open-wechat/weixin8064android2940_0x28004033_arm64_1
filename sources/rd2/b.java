package rd2;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.finder.live.view.finderlivelogo.FinderLiveLogoGroupView;
import com.tencent.mm.plugin.finder.live.view.finderlivelogo.FinderLiveLogoItemView;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.c0;
import ph5.n0;
import vh5.l;
import wq4.t24;

/* loaded from: classes3.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f344453d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveLogoGroupView f344454e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(FinderLiveLogoGroupView finderLiveLogoGroupView, Continuation continuation) {
        super(2, continuation);
        this.f344454e = finderLiveLogoGroupView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f344454e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int iCurrentTimeMillis;
        long j16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f344453d;
        boolean z16 = true;
        AttributeSet attributeSet = null;
        byte b16 = 0;
        byte b17 = 0;
        byte b18 = 0;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("FinderLiveLogoGroupView", "#render mainScope.launch", null);
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        do {
            FinderLiveLogoGroupView finderLiveLogoGroupView = this.f344454e;
            if (!(finderLiveLogoGroupView.f109955g.isEmpty() ^ z16)) {
                m2.j("FinderLiveLogoGroupView", "#render taskList is empty", null);
                finderLiveLogoGroupView.f109956h = null;
                finderLiveLogoGroupView.f109954f.removeAllViews();
                finderLiveLogoGroupView.f109957i = null;
                return f0.f319900a;
            }
            int i17 = 2;
            if (finderLiveLogoGroupView.f109956h == null) {
                iCurrentTimeMillis = (int) (System.currentTimeMillis() % ((ArrayList) finderLiveLogoGroupView.f109955g).size());
                finderLiveLogoGroupView.f109956h = (t24) n0.Y(finderLiveLogoGroupView.f109955g, iCurrentTimeMillis);
            } else {
                int i18 = 0;
                int i19 = 0;
                for (Object obj2 : finderLiveLogoGroupView.f109955g) {
                    int i26 = i19 + 1;
                    if (i19 < 0) {
                        c0.p();
                        throw null;
                    }
                    t24 t24Var = (t24) obj2;
                    t24 t24Var2 = finderLiveLogoGroupView.f109956h;
                    if (o.b(t24Var2 != null ? t24Var2.getString(2) : null, t24Var.getString(2)) && i26 < ((ArrayList) finderLiveLogoGroupView.f109955g).size()) {
                        i18 = i26;
                    }
                    i19 = i26;
                }
                finderLiveLogoGroupView.f109956h = (t24) n0.Y(finderLiveLogoGroupView.f109955g, i18);
                iCurrentTimeMillis = i18;
            }
            m2.j("FinderLiveLogoGroupView", "#render currentShowTask: index=" + iCurrentTimeMillis + ' ' + finderLiveLogoGroupView.f109956h, null);
            t24 t24Var3 = finderLiveLogoGroupView.f109956h;
            if (t24Var3 != null) {
                FinderLiveLogoItemView finderLiveLogoItemView = finderLiveLogoGroupView.f109957i;
                RelativeLayout relativeLayout = finderLiveLogoGroupView.f109954f;
                if (finderLiveLogoItemView == null) {
                    m2.j("FinderLiveLogoGroupView", "#render first time to show child view", null);
                    Context context = finderLiveLogoGroupView.getContext();
                    o.f(context, "getContext(...)");
                    FinderLiveLogoItemView finderLiveLogoItemView2 = new FinderLiveLogoItemView(context, attributeSet, i17, b18 == true ? 1 : 0);
                    finderLiveLogoItemView2.a(t24Var3);
                    relativeLayout.addView(finderLiveLogoItemView2);
                    finderLiveLogoGroupView.f109957i = finderLiveLogoItemView2;
                } else if (((ArrayList) finderLiveLogoGroupView.f109955g).size() == z16) {
                    m2.j("FinderLiveLogoGroupView", "#render taskList.size == 1", null);
                    FinderLiveLogoItemView finderLiveLogoItemView3 = finderLiveLogoGroupView.f109957i;
                    if (finderLiveLogoItemView3 != null) {
                        finderLiveLogoItemView3.a(t24Var3);
                    }
                } else {
                    m2.j("FinderLiveLogoGroupView", "#render not first time to show child view", null);
                    FinderLiveLogoItemView finderLiveLogoItemView4 = finderLiveLogoGroupView.f109957i;
                    TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, -1.0f, 1, 0.0f, 1, 0.0f);
                    translateAnimation.setAnimationListener(new a(finderLiveLogoGroupView, finderLiveLogoItemView4));
                    translateAnimation.setDuration(400L);
                    if (finderLiveLogoItemView4 != null) {
                        finderLiveLogoItemView4.startAnimation(translateAnimation);
                    }
                    Context context2 = finderLiveLogoGroupView.getContext();
                    o.f(context2, "getContext(...)");
                    FinderLiveLogoItemView finderLiveLogoItemView5 = new FinderLiveLogoItemView(context2, b17 == true ? 1 : 0, i17, b16 == true ? 1 : 0);
                    finderLiveLogoItemView5.a(t24Var3);
                    relativeLayout.addView(finderLiveLogoItemView5);
                    finderLiveLogoGroupView.f109957i = finderLiveLogoItemView5;
                    TranslateAnimation translateAnimation2 = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
                    translateAnimation2.setDuration(400L);
                    finderLiveLogoItemView5.startAnimation(translateAnimation2);
                }
            }
            t24 t24Var4 = finderLiveLogoGroupView.f109956h;
            long j17 = (t24Var4 != null ? t24Var4.getLong(5) : 0L) * 1000;
            if (j17 == 0) {
                j17 = 3000;
            }
            j16 = j17 >= 3000 ? j17 : 3000L;
            z16 = true;
            this.f344453d = 1;
        } while (j1.b(j16, this) != aVar);
        return aVar;
    }
}
