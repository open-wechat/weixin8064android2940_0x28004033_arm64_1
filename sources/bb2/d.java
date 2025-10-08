package bb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import cb2.m;
import gb2.o;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;
import qb2.h4;
import wa2.m0;
import wa2.o0;

/* loaded from: classes14.dex */
public final class d extends o {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01cd A[PHI: r12
  0x01cd: PHI (r12v2 int) = (r12v1 int), (r12v3 int), (r12v4 int) binds: [B:23:0x0091, B:25:0x009c, B:27:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01d1 A[PHI: r8
  0x01d1: PHI (r8v2 int) = (r8v1 int), (r8v3 int), (r8v4 int) binds: [B:15:0x0061, B:17:0x006c, B:19:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // gb2.o, za2.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void T() {
        /*
            Method dump skipped, instructions count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bb2.d.T():void");
    }

    @Override // gb2.o
    public void U() {
    }

    @Override // gb2.o, za2.l, wa2.l0
    public void e() {
        f0 f0Var;
        V();
        h4 h4VarG = getPluginAbility().Y().G();
        if (h4VarG != null) {
            if (h4VarG.h() || h4VarG.i()) {
                ViewGroup pkHearLayout = getPkHearLayout();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(pkHearLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/cross/FinderLiveMicCrossRoomAnchorSelfWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                pkHearLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(pkHearLayout, "com/tencent/mm/plugin/finder/live/mic/widget/cross/FinderLiveMicCrossRoomAnchorSelfWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView finderLiveMicHeartText = getFinderLiveMicHeartText();
                if (finderLiveMicHeartText != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(finderLiveMicHeartText, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/cross/FinderLiveMicCrossRoomAnchorSelfWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    finderLiveMicHeartText.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(finderLiveMicHeartText, "com/tencent/mm/plugin/finder/live/mic/widget/cross/FinderLiveMicCrossRoomAnchorSelfWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (h4VarG.f334440g == 2) {
                    Y(h4VarG);
                } else {
                    X(h4VarG);
                }
            } else {
                super.e();
                getPkHearLayout().setVisibility(8);
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            super.e();
            getPkHearLayout().setVisibility(8);
        }
    }

    @Override // gb2.o, za2.l, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // gb2.o, za2.l, gb2.m, wa2.l0
    public m getMicGiftCallback() {
        return this;
    }

    @Override // gb2.o, wa2.i
    public String getTagString() {
        return "CrossRoomAnchorSelfWidget";
    }

    @Override // gb2.o, wa2.i
    public boolean n() {
        return true;
    }
}
