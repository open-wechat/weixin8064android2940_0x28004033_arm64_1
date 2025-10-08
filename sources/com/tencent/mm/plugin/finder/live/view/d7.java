package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.sy2;

/* loaded from: classes6.dex */
public final class d7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f109866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveGameWelfareTaskProgressView f109867e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(FinderLiveGameWelfareTaskProgressView finderLiveGameWelfareTaskProgressView, Continuation continuation) {
        super(2, continuation);
        this.f109867e = finderLiveGameWelfareTaskProgressView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d7(this.f109867e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f109866d;
        int i17 = 1;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskProgressView", "#render mainScope.launch", null);
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        do {
            FinderLiveGameWelfareTaskProgressView finderLiveGameWelfareTaskProgressView = this.f109867e;
            if (((finderLiveGameWelfareTaskProgressView.f109567o.isEmpty() ? 1 : 0) ^ i17) == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskProgressView", "#render taskList is empty", null);
                finderLiveGameWelfareTaskProgressView.f109568p = null;
                finderLiveGameWelfareTaskProgressView.f109562g.removeAllViews();
                finderLiveGameWelfareTaskProgressView.f109569q = null;
                return oh5.f0.f319900a;
            }
            if (finderLiveGameWelfareTaskProgressView.f109568p == null) {
                finderLiveGameWelfareTaskProgressView.f109568p = (sy2) ph5.n0.X(finderLiveGameWelfareTaskProgressView.f109567o);
            } else {
                int i18 = 0;
                int i19 = 0;
                for (Object obj2 : finderLiveGameWelfareTaskProgressView.f109567o) {
                    int i26 = i18 + 1;
                    if (i18 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    sy2 sy2Var = (sy2) obj2;
                    sy2 sy2Var2 = finderLiveGameWelfareTaskProgressView.f109568p;
                    if (kotlin.jvm.internal.o.b(sy2Var2 != null ? sy2Var2.getString(7) : null, sy2Var.getString(7)) && i26 < ((ArrayList) finderLiveGameWelfareTaskProgressView.f109567o).size()) {
                        i19 = i26;
                    }
                    i18 = i26;
                }
                finderLiveGameWelfareTaskProgressView.f109568p = (sy2) ph5.n0.Y(finderLiveGameWelfareTaskProgressView.f109567o, i19);
            }
            StringBuilder sb6 = new StringBuilder("#render currentShowTask task id: ");
            sy2 sy2Var3 = finderLiveGameWelfareTaskProgressView.f109568p;
            sb6.append(sy2Var3 != null ? sy2Var3.getString(7) : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskProgressView", sb6.toString(), null);
            sy2 sy2Var4 = finderLiveGameWelfareTaskProgressView.f109568p;
            if (sy2Var4 != null) {
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((yc2.p0) mVarC).xd(yc2.a2.f433730e, sy2Var4.getByteString(6), 0);
                FinderLiveGameWelfareTaskProgressItemView finderLiveGameWelfareTaskProgressItemView = finderLiveGameWelfareTaskProgressView.f109569q;
                RelativeLayout relativeLayout = finderLiveGameWelfareTaskProgressView.f109562g;
                if (finderLiveGameWelfareTaskProgressItemView == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskProgressView", "#render first time to show child view", null);
                    Context context = finderLiveGameWelfareTaskProgressView.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    FinderLiveGameWelfareTaskProgressItemView finderLiveGameWelfareTaskProgressItemView2 = new FinderLiveGameWelfareTaskProgressItemView(context, null, 2, null);
                    finderLiveGameWelfareTaskProgressItemView2.a(sy2Var4);
                    relativeLayout.addView(finderLiveGameWelfareTaskProgressItemView2);
                    finderLiveGameWelfareTaskProgressView.f109569q = finderLiveGameWelfareTaskProgressItemView2;
                } else if (((ArrayList) finderLiveGameWelfareTaskProgressView.f109567o).size() == i17) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskProgressView", "#render taskList.size == 1", null);
                    FinderLiveGameWelfareTaskProgressItemView finderLiveGameWelfareTaskProgressItemView3 = finderLiveGameWelfareTaskProgressView.f109569q;
                    if (finderLiveGameWelfareTaskProgressItemView3 != null) {
                        finderLiveGameWelfareTaskProgressItemView3.a(sy2Var4);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskProgressView", "#render not first time to show child view", null);
                    FinderLiveGameWelfareTaskProgressItemView finderLiveGameWelfareTaskProgressItemView4 = finderLiveGameWelfareTaskProgressView.f109569q;
                    TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -1.0f);
                    translateAnimation.setAnimationListener(new c7(finderLiveGameWelfareTaskProgressView, finderLiveGameWelfareTaskProgressItemView4));
                    translateAnimation.setDuration(400L);
                    if (finderLiveGameWelfareTaskProgressItemView4 != null) {
                        finderLiveGameWelfareTaskProgressItemView4.startAnimation(translateAnimation);
                    }
                    Context context2 = finderLiveGameWelfareTaskProgressView.getContext();
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    FinderLiveGameWelfareTaskProgressItemView finderLiveGameWelfareTaskProgressItemView5 = new FinderLiveGameWelfareTaskProgressItemView(context2, null, 2, null);
                    finderLiveGameWelfareTaskProgressItemView5.a(sy2Var4);
                    relativeLayout.addView(finderLiveGameWelfareTaskProgressItemView5);
                    finderLiveGameWelfareTaskProgressView.f109569q = finderLiveGameWelfareTaskProgressItemView5;
                    TranslateAnimation translateAnimation2 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
                    translateAnimation2.setDuration(400L);
                    finderLiveGameWelfareTaskProgressItemView5.startAnimation(translateAnimation2);
                }
                i17 = 1;
            }
            this.f109866d = i17;
        } while (kotlinx.coroutines.j1.b(5000L, this) != aVar);
        return aVar;
    }
}
