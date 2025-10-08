package t42;

import android.content.Context;
import android.graphics.Color;
import android.util.ArrayMap;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderCnyEggCardEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.libpag.PAGComposition;
import org.libpag.PAGView;
import pp2.k9;
import rd5.t0;
import t42.n3;
import wq4.al2;
import wq4.f86;
import wq4.w26;

/* loaded from: classes2.dex */
public final class o3 extends b52.h {

    /* renamed from: w, reason: collision with root package name */
    public IListener f361132w;

    /* renamed from: v, reason: collision with root package name */
    public final String f361131v = "FinderJumperCnyWishPag";

    /* renamed from: x, reason: collision with root package name */
    public final int f361133x = 3;

    /* renamed from: y, reason: collision with root package name */
    public final long f361134y = 150;

    /* renamed from: z, reason: collision with root package name */
    public final Map f361135z = ph5.c1.j(new oh5.l(0, Integer.valueOf(R.id.svy)), new oh5.l(1, Integer.valueOf(R.id.svz)), new oh5.l(2, Integer.valueOf(R.id.f41007sw0)));
    public final List A = ph5.c0.k("", "", "");
    public final ArrayMap B = new ArrayMap();
    public final List C = ph5.c0.k(Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d));

    @Override // b52.h
    public void D(c75.s0 holder, View jumpView, y42.l0 infoEx, boolean z16, di5.a aVar) {
        int i16;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        y42.l0 l0Var = this.f12658g;
        View view = this.f12655d;
        if (l0Var != null && view != null) {
            ArrayList arrayList = l0Var.Y;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if ((((y42.l0) next).f429629s == 35 ? 1 : 0) != 0) {
                    arrayList2.add(next);
                }
            }
            int size = arrayList2.size();
            int i17 = this.f361133x;
            if (size != i17) {
                com.tencent.mm.sdk.platformtools.m2.j("TAG", "pag size err, need " + i17 + ", but get " + arrayList2.size(), null);
            } else {
                for (Object obj : arrayList2) {
                    int i18 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    y42.l0 l0Var2 = (y42.l0) obj;
                    Integer num = (Integer) this.f361135z.get(Integer.valueOf(i16));
                    PAGView pAGView = (PAGView) view.findViewById(num != null ? num.intValue() : R.id.svy);
                    kotlin.jvm.internal.o.d(pAGView);
                    F(l0Var2, pAGView);
                    i16 = i18;
                }
            }
        }
        f(500L, jumpView, z16, aVar);
        e(true, z16);
    }

    public final void F(y42.l0 l0Var, PAGView pAGView) {
        r90.x3 x3Var = (r90.x3) bv4.n0.c(r90.x3.class);
        String jump_page_id = l0Var.f429607a.getJump_page_id();
        ((q90.t3) x3Var).getClass();
        SnsMethodCalculate.markStartTimeMs("getHalfEggCardExposedId", "com.tencent.mm.feature.sns.FinderCnyAdService");
        String strD = com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.j0.d(jump_page_id);
        SnsMethodCalculate.markEndTimeMs("getHalfEggCardExposedId", "com.tencent.mm.feature.sns.FinderCnyAdService");
        boolean z16 = !x8.K0(strD);
        if (z16) {
            pAGView.setProgress(0.0d);
            pAGView.flush();
            pAGView.stop();
        }
        this.B.put(l0Var.f429607a.getJump_page_id(), Boolean.valueOf(z16));
    }

    @Override // b52.h
    public hj2.a i(FinderJumpInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        return info.getBusiness_type() == 2 ? info.getExt_type() == 3 ? hj2.a.f262118h : hj2.a.f262120m : super.i(info);
    }

    @Override // b52.h
    public String j() {
        return this.f361131v;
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
        Object next;
        LinkedList<w26> style;
        Object next2;
        f86 f86Var;
        int i16;
        LinkedList<w26> style2;
        Object next3;
        lf0.g gVar;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        y42.p pVar = null;
        if (this.f361132w == null) {
            Context context = jumpView.getContext();
            final MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            IListener<FinderCnyEggCardEvent> iListener = mMActivity != null ? new IListener<FinderCnyEggCardEvent>(mMActivity) { // from class: com.tencent.mm.plugin.finder.feed.component.FeedJumperCnyWishPagObserver$createListener$1
                {
                    this.__eventId = 1918656061;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    FinderCnyEggCardEvent event = (FinderCnyEggCardEvent) iEvent;
                    o.g(event, "event");
                    ((t0) t0.f344539d).B(new n3(this));
                    return true;
                }
            } : null;
            this.f361132w = iListener;
            if (iListener != null) {
                iListener.alive();
            }
        }
        ArrayList arrayList = infoEx.Y;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((y42.l0) next).f429629s == 36) {
                    break;
                }
            }
        }
        y42.l0 l0Var = (y42.l0) next;
        int i17 = 2;
        if (l0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("TAG", "cny wish text err, get null", null);
        } else {
            TextView textView = (TextView) jumpView.findViewById(R.id.f41009sw2);
            FinderJumpInfo finderJumpInfo = l0Var.f429607a;
            if (finderJumpInfo != null && (style = finderJumpInfo.getStyle()) != null) {
                Iterator<T> it5 = style.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    } else {
                        next2 = it5.next();
                        if (((w26) next2).getInteger(2) == 36) {
                            break;
                        }
                    }
                }
                w26 w26Var = (w26) next2;
                if (w26Var != null && (f86Var = (f86) w26Var.getCustom(45)) != null) {
                    if (!x8.K0(f86Var.getString(0))) {
                        try {
                            if (!x8.K0(f86Var.getString(1))) {
                                textView.setTextColor(Color.parseColor(f86Var.getString(1)));
                            }
                        } catch (Throwable unused) {
                            com.tencent.mm.sdk.platformtools.m2.e(this.f361131v, "bindCnyText color err, color: " + f86Var.getString(1), null);
                        }
                        if (textView != null) {
                            textView.setText(f86Var.getString(0));
                        }
                        if (textView != null) {
                            textView.setVisibility(0);
                        }
                    } else if (textView != null) {
                        textView.setVisibility(8);
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it6 = arrayList.iterator();
        while (true) {
            i16 = 35;
            if (!it6.hasNext()) {
                break;
            }
            Object next4 = it6.next();
            if (((y42.l0) next4).f429629s == 35) {
                arrayList2.add(next4);
            }
        }
        int size = arrayList2.size();
        int i18 = this.f361133x;
        if (size != i18) {
            com.tencent.mm.sdk.platformtools.m2.j("TAG", "pag size err, need " + i18 + ", but get " + arrayList2.size(), null);
        } else {
            Iterator it7 = arrayList2.iterator();
            int i19 = 0;
            while (it7.hasNext()) {
                Object next5 = it7.next();
                int i26 = i19 + 1;
                if (i19 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                y42.l0 l0Var2 = (y42.l0) next5;
                if (i19 >= 3) {
                    break;
                }
                Integer num = (Integer) this.f361135z.get(Integer.valueOf(i19));
                PAGView pAGView = (PAGView) jumpView.findViewById(num != null ? num.intValue() : R.id.svy);
                kotlin.jvm.internal.o.d(pAGView);
                pAGView.setRepeatCount(1);
                FinderJumpInfo finderJumpInfo2 = l0Var2.f429607a;
                if (finderJumpInfo2 != null && (style2 = finderJumpInfo2.getStyle()) != null) {
                    Iterator<T> it8 = style2.iterator();
                    while (true) {
                        if (!it8.hasNext()) {
                            next3 = pVar;
                            break;
                        } else {
                            next3 = it8.next();
                            if (((w26) next3).getInteger(i17) == i16) {
                                break;
                            }
                        }
                    }
                    w26 w26Var2 = (w26) next3;
                    if (w26Var2 == null) {
                        continue;
                    } else {
                        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new k3(this, i19, w26Var2, pAGView, null), 3, null);
                        F(l0Var2, pAGView);
                        pAGView.setOnClickListener(new l3(holder, l0Var2));
                        y42.l0 l0Var3 = this.f12658g;
                        y42.k0 k0Var = l0Var3 != null ? l0Var3.f429618h : pVar;
                        y42.p pVar2 = k0Var instanceof y42.p ? (y42.p) k0Var : pVar;
                        Object objOpt = (pVar2 == null || (gVar = pVar2.f429664f) == null) ? pVar : gVar.opt("report_extra_data");
                        if (objOpt == null) {
                            objOpt = "";
                        }
                        Object obj = objOpt;
                        BaseFinderFeed baseFinderFeed = l0Var2.f429616f;
                        long itemId = baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L;
                        Context context2 = pAGView.getContext();
                        kotlin.jvm.internal.o.f(context2, "getContext(...)");
                        d05.z zVar = d05.z.f207384a;
                        if (!(context2 instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        al2 al2VarJ3 = ((jz) ((k9) zVar.a((AppCompatActivity) context2).c(k9.class))).J3();
                        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(pAGView, "finder_red_packet_extract");
                        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(pAGView, 40, 25496);
                        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(pAGView, new m3(itemId, this, l0Var2, obj, al2VarJ3));
                        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).xd(pAGView, 40, 1, false);
                    }
                }
                i19 = i26;
                pVar = null;
                i17 = 2;
                i16 = 35;
            }
        }
        FinderJumpInfo finderJumpInfo3 = infoEx.f429607a;
        hj2.c.f262138a.e(holder, jumpView, i(finderJumpInfo3), finderJumpInfo3.getBusiness_type() == 2);
    }

    @Override // b52.h
    public void x(c75.s0 holder, View jumpView, y42.l0 infoEx, g42.f event) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(event, "event");
        super.x(holder, jumpView, infoEx, event);
        ArrayList arrayList = infoEx.Y;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((y42.l0) next).f429629s == 35) {
                arrayList2.add(next);
            }
        }
        int size = arrayList2.size();
        int i16 = this.f361133x;
        if (size != i16) {
            com.tencent.mm.sdk.platformtools.m2.j("TAG", "pag size err, need " + i16 + ", but get " + arrayList2.size(), null);
            return;
        }
        int i17 = 0;
        for (Object obj : arrayList2) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            y42.l0 l0Var = (y42.l0) obj;
            if (i17 >= 3) {
                return;
            }
            Integer num = (Integer) this.f361135z.get(Integer.valueOf(i17));
            PAGView pAGView = (PAGView) jumpView.findViewById(num != null ? num.intValue() : R.id.svy);
            ArrayMap arrayMap = this.B;
            List list = this.C;
            int i19 = event.f236016d;
            if (i19 == 11 && !kotlin.jvm.internal.o.b(arrayMap.get(l0Var.f429607a.getJump_page_id()), Boolean.TRUE)) {
                list.set(i17, Double.valueOf(pAGView.getProgress()));
                pAGView.stop();
            } else if (i19 == 1) {
                if ((pAGView.getProgress() == ((Number) list.get(i17)).doubleValue()) && !pAGView.isPlaying() && !kotlin.jvm.internal.o.b(arrayMap.get(l0Var.f429607a.getJump_page_id()), Boolean.TRUE)) {
                    pAGView.setProgress(((Number) list.get(i17)).doubleValue());
                    pAGView.play();
                }
            }
            i17 = i18;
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
        ArrayList arrayList = infoEx.Y;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((y42.l0) next).f429629s == 35) {
                arrayList2.add(next);
            }
        }
        int size = arrayList2.size();
        int i17 = this.f361133x;
        if (size != i17) {
            com.tencent.mm.sdk.platformtools.m2.j("TAG", "pag size err, need " + i17 + ", but get " + arrayList2.size(), null);
            return;
        }
        int i18 = 0;
        for (Object obj : arrayList2) {
            int i19 = i18 + 1;
            if (i18 < 0) {
                ph5.c0.p();
                throw null;
            }
            y42.l0 l0Var = (y42.l0) obj;
            if (i18 >= 3) {
                return;
            }
            Integer num = (Integer) this.f361135z.get(Integer.valueOf(i18));
            PAGView pAGView = (PAGView) jumpView.findViewById(num != null ? num.intValue() : R.id.svy);
            kotlin.jvm.internal.o.d(pAGView);
            Boolean bool = (Boolean) this.B.get(l0Var.f429607a.getJump_page_id());
            if (bool == null ? false : bool.booleanValue()) {
                pAGView.setProgress(0.0d);
                pAGView.flush();
                pAGView.stop();
            } else {
                PAGComposition composition = pAGView.getComposition();
                if ((composition != null ? composition.duration() : 0L) / 1000 != 0) {
                    long j16 = (i16 - l0Var.E) * 1000;
                    long j17 = this.f361134y;
                    pAGView.setProgress(((j16 % (r12 - j17)) + j17) / r12);
                    if (!pAGView.isPlaying()) {
                        pAGView.play();
                    }
                }
            }
            i18 = i19;
        }
    }
}
