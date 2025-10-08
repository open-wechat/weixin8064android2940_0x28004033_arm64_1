package dt;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import vr.s1;

/* loaded from: classes7.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ rs.b f215864d;

    /* renamed from: e */
    public final /* synthetic */ FrameLayout f215865e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(rs.b bVar, FrameLayout frameLayout) {
        super(1);
        this.f215864d = bVar;
        this.f215865e = frameLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String strM;
        xn4.f fVarP;
        xn4.f fVarP2;
        String link;
        ku0.c it = (ku0.c) obj;
        kotlin.jvm.internal.o.g(it, "it");
        View view = it.f294052a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue = ((Integer) arrayList.get(0)).intValue();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(iIntValue));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/feature/appmsg/ui/item/RecordDetailUrlItemConvert$onBindContainerView$2", "invoke", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailUrlItemConvert$onBindContainerView$2", "invoke", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(view, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        rs.b bVar = this.f215864d;
        xn4.h hVar = bVar.f348870e;
        int integer = hVar.getInteger(hVar.f329097d + 2);
        pz4.l lVar = pz4.l.f331996a;
        xn4.h hVar2 = bVar.f348870e;
        FrameLayout frameLayout = this.f215865e;
        if (integer == 5) {
            bv4.m mVarC = bv4.n0.c(s1.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = frameLayout.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ju0.s sVar = new ju0.s();
            String link2 = hVar2.getLink();
            String str = null;
            if (!Boolean.valueOf(!wk5.n0.K(link2)).booleanValue()) {
                link2 = null;
            }
            if (link2 == null) {
                xn4.g0 g0VarH0 = hVar2.h0();
                if (g0VarH0 != null && (link = g0VarH0.getLink()) != null && Boolean.valueOf(!wk5.n0.K(link)).booleanValue()) {
                    str = link;
                }
                link2 = str == null ? hVar2.Z() : str;
            }
            kotlin.jvm.internal.o.g(link2, "<set-?>");
            sVar.f284262a = link2;
            xn4.g0 g0VarH02 = hVar2.h0();
            sVar.f284263b = (g0VarH02 == null || (fVarP2 = g0VarH02.p()) == null) ? -1 : fVarP2.k();
            xn4.g0 g0VarH03 = hVar2.h0();
            if (g0VarH03 == null || (fVarP = g0VarH03.p()) == null || (strM = fVarP.o()) == null) {
                strM = hVar2.m();
            }
            kotlin.jvm.internal.o.g(strM, "<set-?>");
            sVar.f284264c = strM;
            lVar.h(context, it, sVar);
        }
        bv4.m mVarC2 = bv4.n0.c(s1.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        Context context2 = frameLayout.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ju0.r rVar = new ju0.r();
        String appId = hVar2.getAppId();
        kotlin.jvm.internal.o.g(appId, "<set-?>");
        rVar.f284259a = appId;
        lVar.g(context2, it, rVar);
        return oh5.f0.f319900a;
    }
}
