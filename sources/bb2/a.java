package bb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import cb2.m;
import gb2.s;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import oh5.f0;
import qb2.h4;
import wa2.m0;
import wa2.o0;

/* loaded from: classes14.dex */
public final class a extends s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x01d7 A[PHI: r11
  0x01d7: PHI (r11v2 int) = (r11v1 int), (r11v3 int) binds: [B:23:0x0093, B:25:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01db A[PHI: r6
  0x01db: PHI (r6v2 int) = (r6v1 int), (r6v3 int), (r6v4 int), (r6v5 int) binds: [B:13:0x0058, B:15:0x0063, B:17:0x006e, B:19:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // gb2.s, za2.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void U() {
        /*
            Method dump skipped, instructions count: 500
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bb2.a.U():void");
    }

    @Override // gb2.s
    public void W() {
    }

    @Override // gb2.s, za2.o, wa2.l0
    public void e() {
        f0 f0Var;
        Y();
        h4 h4VarG = getPluginAbility().Y().G();
        if (h4VarG != null) {
            if (h4VarG.h() || h4VarG.i()) {
                ViewGroup pkHearLayout = getPkHearLayout();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(pkHearLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/cross/FinderLiveMicCrossRoomAnchorOtherWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                pkHearLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(pkHearLayout, "com/tencent/mm/plugin/finder/live/mic/widget/cross/FinderLiveMicCrossRoomAnchorOtherWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView finderLiveMicHeartText = getFinderLiveMicHeartText();
                if (finderLiveMicHeartText != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(finderLiveMicHeartText, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/cross/FinderLiveMicCrossRoomAnchorOtherWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    finderLiveMicHeartText.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(finderLiveMicHeartText, "com/tencent/mm/plugin/finder/live/mic/widget/cross/FinderLiveMicCrossRoomAnchorOtherWidget", "onBindLinkMicUserUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (h4VarG.f334440g == 2) {
                    b0(h4VarG);
                } else {
                    a0(h4VarG);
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

    @Override // gb2.s, za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // gb2.s, za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // gb2.s, za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // gb2.s, za2.o, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // gb2.s, za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // gb2.s, za2.o, gb2.m, wa2.l0
    public m getMicGiftCallback() {
        return this;
    }

    @Override // gb2.s, wa2.i
    public String getTagString() {
        return "CrossRoomAnchorOtherWidget";
    }

    @Override // gb2.s, za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    @Override // gb2.s, wa2.i
    public boolean n() {
        return false;
    }
}
