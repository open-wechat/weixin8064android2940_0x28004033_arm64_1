package s42;

import android.graphics.Rect;
import android.view.View;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import o32.g;
import oh5.f0;
import oh5.n;
import ph5.d0;
import vh5.l;
import wq4.b86;
import wq4.ye2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class d extends l implements p {

    /* renamed from: d */
    public int f351772d;

    /* renamed from: e */
    public final /* synthetic */ e f351773e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Continuation continuation) {
        super(2, continuation);
        this.f351773e = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f351773e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        FinderItem feedObject;
        FinderObject feedObject2;
        zd2 object_extend;
        ye2 ye2Var;
        View view;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f351772d;
        int i17 = 1;
        ArrayList<View> arrayList = null;
        e eVar = this.f351773e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            eVar.D3();
            a20 a20Var = a20.f118939a;
            long jLongValue = ((Number) ((g) ((n) a20.R7).getValue()).p()).longValue() * 1000;
            m2.j("FinderFeedAlphaManagerUIC", "setAlphaForOcrBox, delay: " + jLongValue, null);
            this.f351772d = 1;
            if (j1.b(jLongValue, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        s0 s0Var = eVar.f351774d;
        BaseFinderFeed baseFinderFeed = s0Var != null ? (BaseFinderFeed) s0Var.f20435i : null;
        FinderMediaLayout finderMediaLayout = s0Var != null ? (FinderMediaLayout) s0Var.n(R.id.fs6) : null;
        f0 f0Var = f0.f319900a;
        if (finderMediaLayout != null && baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (feedObject2 = feedObject.getFeedObject()) != null && (object_extend = feedObject2.getObject_extend()) != null && (ye2Var = (ye2) object_extend.getCustom(52)) != null) {
            s0 s0Var2 = eVar.f351774d;
            View viewN = s0Var2 != null ? s0Var2.n(R.id.sx8) : null;
            s0 s0Var3 = eVar.f351774d;
            if (s0Var3 != null && (view = s0Var3.itemView) != null) {
                eVar.getClass();
                arrayList = new ArrayList();
                eVar.C3(view, arrayList);
            }
            int i18 = 0;
            LinkedList list = ye2Var.getList(0);
            if ((list != null ? list.size() : 0) > 0) {
                LinkedList list2 = ye2Var.getList(0);
                o.f(list2, "getBoxes(...)");
                ArrayList<b86> arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (((b86) obj2).getList(0).size() >= 4) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
                for (b86 b86Var : arrayList2) {
                    o.d(b86Var);
                    Rect rectE3 = eVar.E3(finderMediaLayout);
                    float fWidth = rectE3.width();
                    float fHeight = rectE3.height();
                    int iFloatValue = rectE3.left + ((int) (((Number) b86Var.getList(i18).get(i18)).floatValue() * fWidth));
                    FinderMediaLayout finderMediaLayout2 = finderMediaLayout;
                    int iFloatValue2 = rectE3.top + ((int) (((Number) b86Var.getList(i18).get(i17)).floatValue() * fHeight));
                    int iFloatValue3 = rectE3.left + ((int) (((Number) b86Var.getList(i18).get(2)).floatValue() * fWidth));
                    i18 = 0;
                    Rect rect = new Rect(iFloatValue, iFloatValue2, iFloatValue3, rectE3.top + ((int) (((Number) b86Var.getList(0).get(3)).floatValue() * fHeight)));
                    eVar.F3(rect, "textBox");
                    arrayList3.add(rect);
                    finderMediaLayout = finderMediaLayout2;
                    i17 = 1;
                }
                c0 c0Var = new c0();
                if (arrayList != null) {
                    e eVar2 = this.f351773e;
                    for (View view2 : arrayList) {
                        view2.post(new c(eVar2, view2, viewN, arrayList3, c0Var, arrayList));
                    }
                }
            }
        }
        return f0Var;
    }
}
