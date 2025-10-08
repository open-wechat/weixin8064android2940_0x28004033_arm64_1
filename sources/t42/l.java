package t42;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderCnyEggCardEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import pp2.k9;
import rd5.t0;
import t42.i;
import wq4.al2;
import wq4.jo;
import wq4.w26;
import wq4.yc;
import wq4.zc;

/* loaded from: classes2.dex */
public final class l extends b52.h {

    /* renamed from: v, reason: collision with root package name */
    public final String f361055v = "CNYFeedBariableButtonJumperObserver";

    /* renamed from: w, reason: collision with root package name */
    public IListener f361056w;

    @Override // b52.h
    public void D(c75.s0 holder, View jumpView, y42.l0 infoEx, boolean z16, di5.a aVar) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        y42.l0 l0Var = this.f12658g;
        if (l0Var != null) {
            F(l0Var, jumpView);
        }
        f(500L, jumpView, z16, aVar);
        e(true, z16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.lang.Object] */
    public final void F(y42.l0 l0Var, View view) {
        zc zcVar;
        Object next;
        jo joVar;
        w26 next2;
        w26 w26Var = this.f12660i;
        if (w26Var == null) {
            LinkedList<w26> style = l0Var.f429607a.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = 0;
                    break;
                } else {
                    next2 = it.next();
                    if (((w26) next2).getInteger(2) == 13) {
                        break;
                    }
                }
            }
            w26Var = next2;
        }
        if (w26Var == null || (zcVar = (zc) w26Var.getCustom(21)) == null) {
            return;
        }
        r90.x3 x3Var = (r90.x3) bv4.n0.c(r90.x3.class);
        String group_key = l0Var.f429607a.getGroup_key();
        ((q90.t3) x3Var).getClass();
        SnsMethodCalculate.markStartTimeMs("getHalfEggCardExposedId", "com.tencent.mm.feature.sns.FinderCnyAdService");
        String strD = com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.j0.d(group_key);
        SnsMethodCalculate.markEndTimeMs("getHalfEggCardExposedId", "com.tencent.mm.feature.sns.FinderCnyAdService");
        int i16 = x8.K0(strD) ^ true ? 2 : 1;
        LinkedList list = zcVar.getList(1);
        kotlin.jvm.internal.o.f(list, "getBraiable_button_list(...)");
        Iterator it5 = list.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next = null;
                break;
            } else {
                next = it5.next();
                if (((yc) next).getInteger(0) == i16) {
                    break;
                }
            }
        }
        yc ycVar = (yc) next;
        if (ycVar == null || (joVar = (jo) ycVar.getCustom(1)) == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.eez);
        View viewFindViewById = view.findViewById(R.id.eey);
        if (textView != null) {
            textView.setText(joVar.getString(0));
        }
        if (viewFindViewById != null) {
            try {
                viewFindViewById.setBackgroundColor(Color.parseColor(joVar.getString(2)));
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("CNYFeedBariableButton", th6, "parse color crash, bg_color=" + joVar.getString(2) + "\uff0c font_color=" + joVar.getString(1), new Object[0]);
            }
        }
        if (textView != null) {
            textView.setTextColor(Color.parseColor(joVar.getString(1)));
        }
        oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
    }

    @Override // b52.h
    public String j() {
        return this.f361055v;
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
    }

    @Override // b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) {
        lf0.g gVar;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        Object objOpt = null;
        if (this.f361056w == null) {
            Context context = jumpView.getContext();
            final MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            IListener<FinderCnyEggCardEvent> iListener = mMActivity != null ? new IListener<FinderCnyEggCardEvent>(mMActivity) { // from class: com.tencent.mm.plugin.finder.feed.component.CNYFeedBariableButtonJumperObserver$createListener$1
                {
                    this.__eventId = 1918656061;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    FinderCnyEggCardEvent event = (FinderCnyEggCardEvent) iEvent;
                    o.g(event, "event");
                    ((t0) t0.f344539d).B(new i(this));
                    return true;
                }
            } : null;
            this.f361056w = iListener;
            if (iListener != null) {
                iListener.alive();
            }
        }
        F(infoEx, jumpView);
        y42.l0 l0Var = this.f12658g;
        y42.k0 k0Var = l0Var != null ? l0Var.f429618h : null;
        y42.p pVar = k0Var instanceof y42.p ? (y42.p) k0Var : null;
        if (pVar != null && (gVar = pVar.f429664f) != null) {
            objOpt = gVar.opt("report_extra_data");
        }
        Object obj = objOpt == null ? "" : objOpt;
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        long itemId = baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L;
        Context context2 = jumpView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) ((k9) zVar.a((AppCompatActivity) context2).c(k9.class))).J3();
        r90.x3 x3Var = (r90.x3) bv4.n0.c(r90.x3.class);
        String group_key = infoEx.f429607a.getGroup_key();
        ((q90.t3) x3Var).getClass();
        SnsMethodCalculate.markStartTimeMs("getHalfEggCardExposedId", "com.tencent.mm.feature.sns.FinderCnyAdService");
        String strD = com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.j0.d(group_key);
        SnsMethodCalculate.markEndTimeMs("getHalfEggCardExposedId", "com.tencent.mm.feature.sns.FinderCnyAdService");
        boolean z16 = !(strD == null || strD.length() == 0);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(jumpView, "finder_bariable_button");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(jumpView, 40, 25496);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).xd(jumpView, 40, 1, false);
        Object obj2 = obj;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(jumpView, new j(al2VarJ3, itemId, infoEx, obj2, z16));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Cd(jumpView, 40, new k(this, itemId, z16, obj2, al2VarJ3));
    }
}
