package t42;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import org.libpag.PAGComposition;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import pp2.k9;
import wq4.al2;
import wq4.e04;
import wq4.w26;
import xm2.o9;

/* loaded from: classes2.dex */
public final class p extends d2 {
    public double A;

    /* renamed from: y, reason: collision with root package name */
    public final String f361145y = "CNYFeedLoadingJumperObserver";

    /* renamed from: z, reason: collision with root package name */
    public String f361146z;

    @Override // b52.h
    public void D(c75.s0 holder, View jumpView, y42.l0 infoEx, boolean z16, di5.a aVar) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        f(250L, jumpView, z16, aVar);
        e(true, z16);
        ((PAGView) jumpView.findViewById(R.id.eae)).setVisibility(0);
    }

    @Override // t42.d2, b52.h
    public hj2.a i(FinderJumpInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        return info.getBusiness_type() == 2 ? info.getExt_type() == 3 ? hj2.a.f262118h : hj2.a.f262120m : super.i(info);
    }

    @Override // b52.h
    public String j() {
        return this.f361145y;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        return true;
    }

    @Override // b52.h
    public void m(View jumpView, boolean z16, di5.a aVar) {
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        g(250L, jumpView, z16, aVar);
        e(false, z16);
        PAGView pAGView = (PAGView) jumpView.findViewById(R.id.eae);
        pAGView.setVisibility(8);
        pAGView.stop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.Object] */
    @Override // b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) {
        e04 e04Var;
        FinderJumpInfo finderJumpInfo;
        lf0.g gVar;
        w26 next;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        w26 w26Var = this.f12660i;
        FinderJumpInfo finderJumpInfo2 = infoEx.f429607a;
        if (w26Var == null) {
            LinkedList<w26> style = finderJumpInfo2.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = 0;
                    break;
                } else {
                    next = it.next();
                    if (((w26) next).getInteger(2) == 11) {
                        break;
                    }
                }
            }
            w26Var = next;
        }
        if (!n(holder, finderJumpInfo2)) {
            C(8);
            com.tencent.mm.sdk.platformtools.m2.j(this.f361145y, "[onBindView] priority not ok", null);
            return;
        }
        if (w26Var == null || (e04Var = (e04) w26Var.getCustom(17)) == null) {
            return;
        }
        PAGView pAGView = (PAGView) jumpView.findViewById(R.id.eae);
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
        o9 videoView = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
        FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
        int currentPlaySecond = (!kotlin.jvm.internal.o.b(source, "timeline") || finderThumbPlayerProxy == null) ? 0 : finderThumbPlayerProxy.getCurrentPlaySecond();
        int i16 = infoEx.F - infoEx.E;
        if ((pAGView != null ? pAGView.getComposition() : null) == null || !kotlin.jvm.internal.o.b(this.f361146z, e04Var.getString(0))) {
            PAGFile pAGFileLoad = PAGFile.Load(holder.f20431e.getAssets(), "cny_redpack_loading.pag");
            pAGView.setRepeatCount(1);
            pAGView.setComposition(pAGFileLoad);
            kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new n(e04Var, this, pAGView, null), 3, null);
            if (currentPlaySecond < infoEx.E || currentPlaySecond >= infoEx.F) {
                finderJumpInfo = finderJumpInfo2;
            } else {
                finderJumpInfo = finderJumpInfo2;
                pAGView.setProgress((((r14 - i16) + currentPlaySecond) - infoEx.E) / (pAGFileLoad.duration() / 1000000));
            }
            pAGView.play();
        } else {
            finderJumpInfo = finderJumpInfo2;
        }
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        long itemId = baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L;
        y42.l0 l0Var = this.f12658g;
        y42.k0 k0Var = l0Var != null ? l0Var.f429618h : null;
        y42.p pVar = k0Var instanceof y42.p ? (y42.p) k0Var : null;
        Object objOpt = (pVar == null || (gVar = pVar.f429664f) == null) ? null : gVar.opt("report_extra_data");
        if (objOpt == null) {
            objOpt = "";
        }
        Context context = jumpView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(jumpView, "red_preview_icon");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(jumpView, 40, 25496);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(jumpView, new o(itemId, objOpt, al2VarJ3));
        TextView textView = (TextView) jumpView.findViewById(R.id.eaf);
        if (!x8.K0(e04Var.getString(1))) {
            if (textView != null) {
                textView.setText(e04Var.getString(1));
            }
            if (textView != null) {
                textView.setVisibility(0);
            }
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        hj2.c.f262138a.e(holder, jumpView, i(finderJumpInfo), finderJumpInfo.getBusiness_type() == 2);
    }

    @Override // b52.h
    public void x(c75.s0 holder, View jumpView, y42.l0 infoEx, g42.f event) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(event, "event");
        super.x(holder, jumpView, infoEx, event);
        int i16 = event.f236016d;
        if (i16 == 11) {
            PAGView pAGView = (PAGView) jumpView.findViewById(R.id.eae);
            this.A = pAGView.getProgress();
            pAGView.stop();
            return;
        }
        if (i16 == 1) {
            PAGView pAGView2 = (PAGView) jumpView.findViewById(R.id.eae);
            if (pAGView2.isPlaying()) {
                return;
            }
            double progress = pAGView2.getProgress();
            double d16 = this.A;
            if (progress == d16) {
                pAGView2.setProgress(d16);
                pAGView2.play();
            }
        }
    }

    @Override // b52.h
    public void y(c75.s0 holder, View jumpView, y42.l0 infoEx, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.y(holder, jumpView, infoEx, i16);
        if (i16 < infoEx.E || i16 >= infoEx.F) {
            return;
        }
        PAGView pAGView = (PAGView) jumpView.findViewById(R.id.eae);
        PAGComposition composition = pAGView.getComposition();
        long jDuration = (composition != null ? composition.duration() : 0L) / 1000000;
        int i17 = (int) (jDuration - (infoEx.F - infoEx.E));
        double progress = pAGView.getProgress();
        if (Math.abs((((i16 * 1000) * 1000) - infoEx.E) - (((int) (progress * (pAGView.getComposition() != null ? r8.duration() : 0L))) - ((i17 * 1000) * 1000))) >= 1000000) {
            pAGView.setProgress(((i16 + i17) - infoEx.E) / jDuration);
        }
        if (pAGView.isPlaying()) {
            return;
        }
        pAGView.play();
    }
}
