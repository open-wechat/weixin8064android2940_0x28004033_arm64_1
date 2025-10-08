package t42;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import wq4.mv0;

/* loaded from: classes2.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f1 f360837d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f360838e;

    /* renamed from: f */
    public final /* synthetic */ int f360839f;

    /* renamed from: g */
    public final /* synthetic */ int f360840g;

    /* renamed from: h */
    public final /* synthetic */ mv0 f360841h;

    /* renamed from: i */
    public final /* synthetic */ int f360842i;

    /* renamed from: m */
    public final /* synthetic */ RefreshLoadMoreLayout f360843m;

    /* renamed from: n */
    public final /* synthetic */ View f360844n;

    /* renamed from: o */
    public final /* synthetic */ y42.l0 f360845o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f1 f1Var, c75.s0 s0Var, int i16, int i17, mv0 mv0Var, int i18, RefreshLoadMoreLayout refreshLoadMoreLayout, View view, y42.l0 l0Var) {
        super(1);
        this.f360837d = f1Var;
        this.f360838e = s0Var;
        this.f360839f = i16;
        this.f360840g = i17;
        this.f360841h = mv0Var;
        this.f360842i = i18;
        this.f360843m = refreshLoadMoreLayout;
        this.f360844n = view;
        this.f360845o = l0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        gn2.m videoScaleCleanHelper;
        to2.y0 info = (to2.y0) obj;
        kotlin.jvm.internal.o.g(info, "info");
        f1 f1Var = this.f360837d;
        com.tencent.mm.sdk.platformtools.m2.j(f1Var.f360899v, "onPlayInfoUpdate", null);
        if (!dw4.b.f216875a.g(true)) {
            c75.s0 s0Var = this.f360838e;
            if (s0Var.f20431e.getResources().getConfiguration().orientation == 1) {
                FinderVideoLayout finderVideoLayout = f1Var.X;
                if (!((finderVideoLayout == null || (videoScaleCleanHelper = finderVideoLayout.getVideoScaleCleanHelper()) == null || !videoScaleCleanHelper.f254687c) ? false : true) && info.f366416b / 1000 > this.f360839f && info.f366417c > this.f360840g && (System.currentTimeMillis() - info.f366418d) / 1000 >= this.f360841h.getInteger(15) && info.f366415a - info.f366417c > this.f360842i) {
                    RefreshLoadMoreLayout refreshLoadMoreLayout = this.f360843m;
                    if (!(refreshLoadMoreLayout != null && refreshLoadMoreLayout.isRefreshing)) {
                        ah0.v.V(new c0(f1Var, s0Var, this.f360844n, this.f360845o));
                        Context context = s0Var.f20431e;
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        d05.z zVar = d05.z.f207384a;
                        if (!(context instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        ((to2.z0) zVar.a((AppCompatActivity) context).a(to2.z0.class)).f366425e.remove(Long.valueOf(f1Var.f12657f));
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
