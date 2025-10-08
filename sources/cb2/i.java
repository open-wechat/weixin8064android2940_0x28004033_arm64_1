package cb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import ba2.s1;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;
import ei0.v0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import qb2.nc;
import th0.q;
import wa2.m0;
import wa2.o0;

/* loaded from: classes3.dex */
public abstract class i extends gb2.m implements View.OnClickListener {

    /* renamed from: t */
    public boolean f21751t;

    /* renamed from: u */
    public int f21752u;

    /* renamed from: v */
    public ArrayList f21753v;

    /* renamed from: w */
    public boolean f21754w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, m0 pluginAbility, o0 service, int i16) {
        super(context, pluginAbility, service, i16);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
    }

    public boolean S() {
        if (di0.b.T1 != null) {
            return true;
        }
        nc ncVar = nc.f334681a;
        v0 v0Var = nc.f334685c;
        if ((v0Var == null || v0Var.V()) ? false : true) {
            if (!(q.Q1 != null)) {
                return true;
            }
        }
        return false;
    }

    public final void T() {
        zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
        if (v0Var != null) {
            v0Var.D1 = !v0Var.D1;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", v0Var.D1);
            aj0.c cVarN = getPluginAbility().n();
            if (cVarN != null) {
                cVarN.statusChange(aj0.b.S2, bundle);
            }
        }
    }

    public abstract void U(boolean z16);

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ViewGroup getGiftRootView() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLuckyMoneyRootView() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public m getMicGiftCallback() {
        return this;
    }

    public final ArrayList<RectF> getPotholingRectList() {
        return this.f21753v;
    }

    public final int getRightOffestSize() {
        return this.f21752u;
    }

    public abstract RoundCornerConstraintLayout getRoundCornerConstraintLayout();

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    public final void setAudioMode(boolean z16) {
        this.f21751t = z16;
    }

    public final void setFocus(boolean z16) {
        this.f21754w = z16;
    }

    public final void setPotholingRectList(ArrayList<RectF> arrayList) {
        this.f21753v = arrayList;
    }

    public final void setRightOffestSize(int i16) {
        this.f21752u = i16;
    }

    public final void setScreenMode(boolean z16) {
    }
}
