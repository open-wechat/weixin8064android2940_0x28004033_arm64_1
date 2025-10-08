package fb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import ba2.s1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import l92.h;
import org.json.JSONException;
import wa2.m0;
import wa2.o0;
import za2.m;

/* loaded from: classes14.dex */
public final class b extends m {
    public MMPAGView G;
    public FrameLayout H;
    public ViewGroup I;

    /* renamed from: J, reason: collision with root package name */
    public ViewGroup f227670J;
    public ViewGroup K;
    public ImageView L;
    public TextView M;
    public TextView N;
    public ViewGroup P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
    }

    @Override // za2.m, gb2.m
    public void L() throws Throwable {
        super.L();
        if (T()) {
            ViewGroup viewGroup = this.f227670J;
            if (viewGroup == null) {
                o.o("finderLiveMicSmallLayout");
                throw null;
            }
            viewGroup.setVisibility(8);
            ViewGroup viewGroup2 = this.I;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
                return;
            } else {
                o.o("finderLiveMicFocusLayout");
                throw null;
            }
        }
        ViewGroup viewGroup3 = this.f227670J;
        if (viewGroup3 == null) {
            o.o("finderLiveMicSmallLayout");
            throw null;
        }
        viewGroup3.setVisibility(0);
        ViewGroup viewGroup4 = this.I;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(8);
        } else {
            o.o("finderLiveMicFocusLayout");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01b1 A[PHI: r8
  0x01b1: PHI (r8v4 int) = (r8v3 int), (r8v5 int), (r8v6 int), (r8v7 int), (r8v8 int), (r8v9 int), (r8v10 int), (r8v11 int), (r8v12 int) binds: [B:17:0x006e, B:19:0x0079, B:21:0x0084, B:23:0x008f, B:25:0x009a, B:27:0x00a5, B:29:0x00b0, B:31:0x00bb, B:33:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b3 A[PHI: r6
  0x01b3: PHI (r6v2 int) = (r6v1 int), (r6v3 int), (r6v4 int), (r6v6 int) binds: [B:11:0x004b, B:13:0x0056, B:15:0x005f, B:43:0x0114] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // za2.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void S() {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fb2.b.S():void");
    }

    public final boolean T() {
        h hVar;
        l92.a bindMicData = getBindMicData();
        return (bindMicData == null || (hVar = bindMicData.f296807b) == null || hVar.f296835e != 1) ? false : true;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // za2.m
    public ImageView getAvatarView() {
        if (!T()) {
            return getFinderLiveMicStateAudioAvatar();
        }
        ImageView imageView = this.L;
        if (imageView != null) {
            return imageView;
        }
        o.o("finderLiveMicFocusStateAudioAvatar");
        throw null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // za2.m, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // za2.m, gb2.m, cb2.m
    public ViewGroup getGiftRootView() {
        if (!T()) {
            return getFinderLiveMicNewNormalMicGiftItemLayout();
        }
        ViewGroup viewGroup = this.K;
        if (viewGroup != null) {
            return viewGroup;
        }
        o.o("finderLiveMicFocusGiftItemLayout");
        throw null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public ViewGroup getLuckyMoneyRootView() {
        m2.j(getTAG(), "getLuckyMoneyRootView", null);
        if (!T()) {
            return getFinderLiveLuckyMoneyBubbleUiRoot();
        }
        ViewGroup viewGroup = this.P;
        if (viewGroup != null) {
            return viewGroup;
        }
        o.o("finderLiveFocusLuckyMoneyBubbleUiRoot");
        throw null;
    }

    @Override // za2.m
    public MMPAGView getMicAudioWaveIcon() {
        if (!T()) {
            return super.getMicAudioWaveIcon();
        }
        MMPAGView mMPAGView = this.G;
        if (mMPAGView != null) {
            return mMPAGView;
        }
        o.o("finderLiveMicFocusStateAudioWaveIcon");
        throw null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    @Override // za2.m
    public FrameLayout getMicMuteIcon() {
        if (!T()) {
            return super.getMicMuteIcon();
        }
        FrameLayout frameLayout = this.H;
        if (frameLayout != null) {
            return frameLayout;
        }
        o.o("finderLiveMicFocusMuteIcon");
        throw null;
    }

    @Override // za2.m
    public TextView getMicUserLevelTextView() {
        if (!T()) {
            return getFinderLiveMicUserLevel();
        }
        TextView textView = this.N;
        if (textView != null) {
            return textView;
        }
        o.o("finderLiveMicFocusUserLevel");
        throw null;
    }

    @Override // za2.m
    public TextView getNickTextView() {
        if (!T()) {
            return getFinderLiveMicStateAudioName();
        }
        TextView textView = this.M;
        if (textView != null) {
            return textView;
        }
        o.o("finderLiveMicFocusStateAudioName");
        throw null;
    }

    @Override // wa2.i
    public String getTagString() {
        return "GrabCoverAudioWidget";
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    @Override // za2.m, android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/grabfocus/FinderLiveMicGrabFocusCoverAudioWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        super.onClick(view);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        FrameLayout frameLayout = this.H;
        if (frameLayout == null) {
            o.o("finderLiveMicFocusMuteIcon");
            throw null;
        }
        int id6 = frameLayout.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            J();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/grabfocus/FinderLiveMicGrabFocusCoverAudioWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
