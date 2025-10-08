package cb2;

import ah0.v;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import md2.k4;
import ph5.n0;
import qb2.nc;
import v72.l0;
import wa2.k0;
import wa2.m0;
import wq4.ji1;
import xd2.p;
import zd2.z0;

/* loaded from: classes3.dex */
public final class f extends i {

    /* renamed from: x, reason: collision with root package name */
    public final l0 f21745x;

    /* renamed from: y, reason: collision with root package name */
    public Boolean f21746y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01be A[PHI: r7
  0x01be: PHI (r7v7 int) = (r7v6 int), (r7v8 int) binds: [B:21:0x00af, B:23:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01d3 A[PHI: r4
  0x01d3: PHI (r4v7 int) = (r4v6 int), (r4v13 int), (r4v14 int) binds: [B:11:0x0067, B:17:0x0092, B:19:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public f(android.content.Context r30, wa2.m0 r31, wa2.o0 r32) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cb2.f.<init>(android.content.Context, wa2.m0, wa2.o0):void");
    }

    private final TextView getMicHeartText() {
        ViewGroup viewGroupT;
        if (!this.f21754w) {
            return this.f21745x.f379815d;
        }
        m0 pluginAbility = getPluginAbility();
        if (pluginAbility == null || (viewGroupT = pluginAbility.T()) == null) {
            return null;
        }
        return (TextView) viewGroupT.findViewById(R.id.fa_);
    }

    @Override // gb2.m
    public void M(TextView textView) {
        super.M(textView);
        if (!getPluginAbility().Y().m() || textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    @Override // cb2.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void U(boolean r15) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cb2.f.U(boolean):void");
    }

    public final void V(boolean z16) {
        String url;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderObjectDesc objectDesc2;
        ji1 liveDesc;
        i2 i2Var;
        FinderObjectDesc objectDesc3;
        LinkedList<FinderMedia> media2;
        FinderMedia finderMedia2;
        FinderObjectDesc objectDesc4;
        ji1 liveDesc2;
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("checkAudioMode isAudioMode:");
        sb6.append(z16);
        sb6.append(" business(LiveCommonSlice::class.java).audioModeHolderBm:");
        sb6.append(getPluginAbility().Y().f());
        sb6.append(" liveDesc.cover:");
        FinderObject finderObjectY = getPluginAbility().Y().y();
        String string = null;
        sb6.append((finderObjectY == null || (objectDesc4 = finderObjectY.getObjectDesc()) == null || (liveDesc2 = objectDesc4.getLiveDesc()) == null) ? null : liveDesc2.getString(0));
        sb6.append(" media.url:");
        FinderObject finderObjectY2 = getPluginAbility().Y().y();
        sb6.append((finderObjectY2 == null || (objectDesc3 = finderObjectY2.getObjectDesc()) == null || (media2 = objectDesc3.getMedia()) == null || (finderMedia2 = (FinderMedia) n0.X(media2)) == null) ? null : finderMedia2.getUrl());
        m2.j(tag, sb6.toString(), null);
        boolean zC = C();
        l0 l0Var = this.f21745x;
        if (zC) {
            l0Var.f379818g.setVisibility(4);
            return;
        }
        if (k4.f304092a.B1()) {
            if (!z16) {
                l0Var.f379818g.setVisibility(4);
                return;
            }
            k0 k0VarY = getPluginAbility().Y();
            z0 z0Var = (z0) nc.f334681a.i(z0.class);
            if (z0Var != null && (i2Var = z0Var.f444369p) != null) {
                string = (String) ((g3) i2Var).getValue();
            }
            v.V(new c(this, k0VarY.z(string)));
            return;
        }
        if (!z16) {
            l0Var.f379818g.setVisibility(4);
            return;
        }
        FinderObject finderObjectY3 = getPluginAbility().Y().y();
        if (finderObjectY3 != null && (objectDesc2 = finderObjectY3.getObjectDesc()) != null && (liveDesc = objectDesc2.getLiveDesc()) != null) {
            string = liveDesc.getString(0);
        }
        if (string == null || string.length() == 0) {
            FinderObject finderObjectY4 = getPluginAbility().Y().y();
            if (finderObjectY4 == null || (objectDesc = finderObjectY4.getObjectDesc()) == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) n0.X(media)) == null || (url = finderMedia.getUrl()) == null) {
                url = "";
            }
            string = url;
        }
        v.V(new c(this, getPluginAbility().Y().z(string)));
    }

    @Override // cb2.m
    public void a() {
        m2.j(getTAG(), "onGiftAnimationStart", null);
        this.f21745x.f379821j.setVisibility(8);
    }

    @Override // wa2.l0
    public void b(boolean z16, boolean z17) {
        if (this.f21751t != z16 || z17) {
            setAudioMode(z16);
            m2.j(getTAG(), "notifyAnchorAudioModeChange " + z16 + " isForce: " + z17, null);
            v.V(new d(this, z16));
        }
    }

    @Override // cb2.m
    public void d() {
        m2.j(getTAG(), "onGiftAnimationEnd", null);
        this.f21745x.f379821j.setVisibility(0);
    }

    @Override // wa2.l0
    public void e() {
        M(getMicHeartText());
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // cb2.i, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // cb2.i, gb2.m, cb2.m
    public ViewGroup getGiftRootView() {
        RelativeLayout relativeLayout = this.f21745x.f379816e.f379672a;
        o.f(relativeLayout, "getRoot(...)");
        return relativeLayout;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public ViewGroup getLotteryBubbleRootView() {
        return this.f21745x.f379813b.f379945a;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public ViewGroup getLuckyMoneyRootView() {
        RelativeLayout relativeLayout = this.f21745x.f379814c.f379989a;
        o.f(relativeLayout, "getRoot(...)");
        return relativeLayout;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public m getMicGiftCallback() {
        return this;
    }

    @Override // cb2.i
    public RoundCornerConstraintLayout getRoundCornerConstraintLayout() {
        RoundCornerConstraintLayout roundCornerConstraintLayout = this.f21745x.f379812a;
        o.f(roundCornerConstraintLayout, "getRoot(...)");
        return roundCornerConstraintLayout;
    }

    @Override // wa2.i
    public String getTagString() {
        return "FocusAnchorCoverWidget";
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public ViewGroup getVoteBubbleRootView() {
        return this.f21745x.f379817f.f379944a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id6 = this.f21745x.f379812a.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            if (this.f21754w && !D()) {
                T();
                return;
            }
            p bindLinkMicUser = getBindLinkMicUser();
            if (o.b(bindLinkMicUser != null ? bindLinkMicUser.f422719a : null, getPluginAbility().Y().r())) {
                return;
            }
            R();
            return;
        }
        TextView micHeartText = getMicHeartText();
        if (o.b(numValueOf, micHeartText != null ? Integer.valueOf(micHeartText.getId()) : null)) {
            TextView micHeartText2 = getMicHeartText();
            boolean z16 = false;
            if (micHeartText2 != null) {
                if (micHeartText2.getVisibility() == 0) {
                    z16 = true;
                }
            }
            if (z16) {
                F();
            }
        }
    }
}
