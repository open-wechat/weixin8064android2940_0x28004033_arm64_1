package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TingCategoryChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.ArrayList;
import java.util.Collections;
import wq4.hr1;
import wq4.ir1;

/* loaded from: classes.dex */
public final class w90 implements ul0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f108829d;

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f108830e;

    /* renamed from: f, reason: collision with root package name */
    public final aj0.c f108831f;

    /* renamed from: g, reason: collision with root package name */
    public final qd2.t f108832g;

    /* renamed from: h, reason: collision with root package name */
    public final String f108833h;

    /* renamed from: i, reason: collision with root package name */
    public final ViewGroup f108834i;

    /* renamed from: m, reason: collision with root package name */
    public kotlinx.coroutines.q2 f108835m;

    /* renamed from: n, reason: collision with root package name */
    public final long f108836n;

    /* renamed from: o, reason: collision with root package name */
    public String f108837o;

    /* renamed from: p, reason: collision with root package name */
    public String f108838p;

    /* renamed from: q, reason: collision with root package name */
    public qd2.g0 f108839q;

    /* renamed from: r, reason: collision with root package name */
    public final ImageView f108840r;

    /* renamed from: s, reason: collision with root package name */
    public final l90 f108841s;

    /* renamed from: t, reason: collision with root package name */
    public final FinderLiveTingBubble$tingEventListener$1 f108842t;

    /* JADX WARN: Type inference failed for: r3v2, types: [com.tencent.mm.plugin.finder.live.plugin.FinderLiveTingBubble$tingEventListener$1] */
    public w90(Context context, tb2.e buContext, aj0.c statusMonitor, di5.l lVar, qd2.t tVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108829d = context;
        this.f108830e = buContext;
        this.f108831f = statusMonitor;
        this.f108832g = tVar;
        this.f108833h = "FinderLiveTingBubble";
        this.f108836n = 5000L;
        String string = context.getString(R.string.m5p);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f108837o = string;
        this.f108841s = new l90(this);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f108842t = new IListener<TingCategoryChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.plugin.FinderLiveTingBubble$tingEventListener$1
            {
                this.__eventId = -1986766098;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                hr1 hr1Var;
                hr1 hr1Var2;
                gf5.m20 m20VarS0;
                TingCategoryChangeEvent event = (TingCategoryChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                w90 w90Var = this.f105886d;
                String str = w90Var.f108833h;
                StringBuilder sb6 = new StringBuilder("[tingEventListener] action = ");
                dl.vy vyVar = event.f52232g;
                sb6.append(vyVar.f214417a);
                sb6.append(", isLike = ");
                sb6.append(vyVar.f214418b);
                sb6.append(", isPublic = ");
                sb6.append(vyVar.f214419c);
                sb6.append(", itemId = ");
                sb6.append(vyVar.f214420d.c());
                byte[] byteArray = null;
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                String strC = vyVar.f214420d.c();
                qd2.g0 g0Var = w90Var.f108839q;
                String strB = (g0Var == null || (hr1Var2 = g0Var.f335584v) == null || (m20VarS0 = md2.k4.f304092a.S0(hr1Var2)) == null) ? null : m20VarS0.b();
                if (kotlin.jvm.internal.o.b(strC, strB)) {
                    int i16 = vyVar.f214417a;
                    if (i16 == 1) {
                        w90.a(w90Var, "tingEventListener", vyVar.f214418b);
                    } else if (i16 == 5) {
                        hr1 hr1Var3 = new hr1();
                        qd2.g0 g0Var2 = w90Var.f108839q;
                        if (g0Var2 != null && (hr1Var = g0Var2.f335584v) != null) {
                            byteArray = hr1Var.toByteArray();
                        }
                        hr1Var3.parseFrom(byteArray);
                        qd2.g0 g0Var3 = new qd2.g0(hr1Var3);
                        x74.l lVar2 = x74.l.f421331a;
                        gf5.jx item = vyVar.f214420d;
                        kotlin.jvm.internal.o.f(item, "item");
                        g0Var3.f335584v.set(0, new com.tencent.mm.protobuf.g(lVar2.o(item).toByteArray()));
                        ah0.v.V(new v90(w90Var, g0Var3));
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(w90Var.f108833h, "eventCategoryId = " + strC + ", bubbleCategoryId = " + strB + ", not same categoryId, do nothing", null);
                }
                return false;
            }
        };
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.f45068dn2, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f108834i = viewGroup;
        View viewFindViewById = viewGroup.findViewById(R.id.r3c);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f108840r = (ImageView) viewFindViewById;
    }

    public static final void a(w90 w90Var, String str, boolean z16) {
        hr1 hr1Var;
        hr1 hr1Var2;
        qd2.g0 g0Var = w90Var.f108839q;
        boolean z17 = (g0Var == null || (hr1Var2 = g0Var.f335584v) == null) ? false : hr1Var2.getBoolean(2);
        String str2 = w90Var.f108833h;
        byte[] byteArray = null;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "[changeLikeStatus-" + str + "] isLiked = " + z16 + ", currentBubbleLiked = " + z17, null);
        if (z17 == z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "[changeLikeStatus-" + str + "] isLiked is same, do nothing", null);
            return;
        }
        hr1 hr1Var3 = new hr1();
        qd2.g0 g0Var2 = w90Var.f108839q;
        if (g0Var2 != null && (hr1Var = g0Var2.f335584v) != null) {
            byteArray = hr1Var.toByteArray();
        }
        hr1Var3.parseFrom(byteArray);
        qd2.g0 g0Var3 = new qd2.g0(hr1Var3);
        g0Var3.f335584v.set(2, Boolean.valueOf(z16));
        ah0.v.V(new i90(w90Var, g0Var3));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f108832g;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void B(Bundle bundle, Object obj, long j16) {
        oh5.f0 f0Var;
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (kotlin.jvm.internal.o.b(string != null ? string : "", "POST_TING_PORTRAIT")) {
            Bundle bundle2 = obj instanceof Bundle ? (Bundle) obj : null;
            if (bundle2 != null) {
                hr1 hr1Var = new hr1();
                hr1Var.parseFrom(bundle2.getByteArray("POST_TING_PORTRAIT_DATA"));
                md2.k4 k4Var = md2.k4.f304092a;
                gf5.m20 m20VarS0 = k4Var.S0(hr1Var);
                if (m20VarS0 != null) {
                    ViewGroup viewGroup = this.f108834i;
                    if (viewGroup == null) {
                        kotlin.jvm.internal.o.o("root");
                        throw null;
                    }
                    Context context = viewGroup.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    k4Var.s2(context, m20VarS0, gf5.vc0.TingScene_Live_CategoryBubble);
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f108833h, "[jumpTing] play info null!", null);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    public final void b(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f108833h, str + " [bubble-cleared]", null);
        kotlinx.coroutines.q2 q2Var = this.f108835m;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        dead();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        return R.id.eqy;
    }

    public final void c(qd2.g0 g0Var, boolean z16, boolean z17) {
        int color;
        int color2;
        ViewGroup viewGroup = this.f108834i;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.r3g);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.r3d);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView3 = (TextView) viewGroup.findViewById(R.id.r3e);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById = viewGroup.findViewById(R.id.r3b);
        ir1 ir1Var = (ir1) g0Var.f335584v.getCustom(5);
        ImageView imageView = this.f108840r;
        if (ir1Var != null && !z16) {
            try {
                ir1 ir1Var2 = (ir1) g0Var.f335584v.getCustom(5);
                if (ir1Var2 != null) {
                    int color3 = Color.parseColor(ir1Var2.getString(0));
                    int color4 = Color.parseColor(ir1Var2.getString(1));
                    textView.setTextColor(color3);
                    textView3.setTextColor(color4);
                    int color5 = !z17 ? Color.parseColor(ir1Var2.getString(2)) : Color.parseColor(ir1Var2.getString(4));
                    viewFindViewById.setBackgroundDrawable(null);
                    viewFindViewById.setBackgroundColor(color5);
                    int color6 = !z17 ? Color.parseColor(ir1Var2.getString(3)) : Color.parseColor(ir1Var2.getString(5));
                    textView2.setTextColor(color6);
                    if (imageView == null) {
                        kotlin.jvm.internal.o.o("btnIconView");
                        throw null;
                    }
                    if (viewGroup != null) {
                        imageView.setImageDrawable(com.tencent.mm.ui.gk.e(viewGroup.getContext(), R.raw.icons_filled_done, color6));
                        return;
                    } else {
                        kotlin.jvm.internal.o.o("root");
                        throw null;
                    }
                }
                return;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f108833h, "use sp_config err = " + e16.getMessage(), null);
                return;
            }
        }
        if (!z16) {
            color = Color.parseColor("#E6ffffff");
        } else {
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("root");
                throw null;
            }
            color = viewGroup.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9);
        }
        if (z16) {
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("root");
                throw null;
            }
            color2 = viewGroup.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_5);
        } else {
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("root");
                throw null;
            }
            color2 = viewGroup.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5);
        }
        textView.setTextColor(color);
        textView3.setTextColor(color2);
        if (z17) {
            color = color2;
        }
        textView2.setTextColor(color);
        if (imageView == null) {
            kotlin.jvm.internal.o.o("btnIconView");
            throw null;
        }
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        imageView.setImageDrawable(com.tencent.mm.ui.gk.e(viewGroup.getContext(), R.raw.icons_filled_done, color));
        if (z16) {
            if (viewGroup != null) {
                viewFindViewById.setBackgroundDrawable(viewGroup.getContext().getResources().getDrawable(R.drawable.a6d));
                return;
            } else {
                kotlin.jvm.internal.o.o("root");
                throw null;
            }
        }
        if (z17) {
            if (viewGroup != null) {
                viewFindViewById.setBackgroundDrawable(viewGroup.getContext().getResources().getDrawable(R.drawable.f38557a31));
                return;
            } else {
                kotlin.jvm.internal.o.o("root");
                throw null;
            }
        }
        if (viewGroup != null) {
            viewFindViewById.setBackgroundDrawable(viewGroup.getContext().getResources().getDrawable(R.drawable.f38556a30));
        } else {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.g0) {
            e((qd2.g0) data);
        }
    }

    public final void d(String str, View view, Bitmap bitmap, qd2.g0 g0Var, boolean z16) {
        oh5.f0 f0Var;
        if (bitmap != null) {
            ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).Na(str, view, bitmap, new m90(view, this, g0Var, z16));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            view.setBackgroundResource(R.drawable.a8s);
            c(g0Var, true, z16);
        }
    }

    public final void e(qd2.g0 g0Var) {
        View view;
        gf5.m20 m20Var;
        hr1 hr1Var;
        hr1 hr1Var2;
        StringBuilder sb6 = new StringBuilder("data = ");
        sb6.append(ah0.b0.g(g0Var.f335584v));
        sb6.append(", oldData = ");
        qd2.g0 g0Var2 = this.f108839q;
        sb6.append((g0Var2 == null || (hr1Var2 = g0Var2.f335584v) == null) ? null : ah0.b0.g(hr1Var2));
        String string = sb6.toString();
        String str = this.f108833h;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        ViewGroup viewGroup = this.f108834i;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById = viewGroup.findViewById(R.id.hhj);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById2 = viewGroup.findViewById(R.id.eqy);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.r3g);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById3 = viewGroup.findViewById(R.id.r3b);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.r3e);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        textView2.setTextColor(viewGroup.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_5));
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        md2.k4 k4Var = md2.k4.f304092a;
        hr1 hr1Var3 = g0Var.f335584v;
        gf5.m20 m20VarS0 = k4Var.S0(hr1Var3);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.r3f);
        Context context = this.f108829d;
        this.f108837o = k4Var.h1(context, m20VarS0);
        this.f108838p = hr1Var3.getString(3);
        Drawable drawableE = com.tencent.mm.ui.gk.e(context, R.raw.ting_image_empty_lightmode, 0);
        imageView.setImageDrawable(drawableE);
        kotlin.jvm.internal.o.d(viewFindViewById);
        d("DEFAULT_TING_COLOR_BG_KEY", viewFindViewById, com.tencent.mm.sdk.platformtools.x.G0(drawableE), g0Var, hr1Var3.getBoolean(2));
        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
        String strC = m20VarS0 != null ? m20VarS0.c() : null;
        if (strC == null) {
            strC = "";
        }
        gj0.c cVarA = m1Var.a(new oe2.z3(strC, com.tencent.mm.plugin.finder.storage.f40.f119622f));
        p90 p90Var = new p90(imageView, this, g0Var, viewFindViewById);
        cVarA.getClass();
        cVarA.f247285d = p90Var;
        cVarA.f();
        textView.setText(m20VarS0 != null ? m20VarS0.d() : null);
        int i16 = k4Var.A1() ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTingBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteTingItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTingBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteTingItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ah0.v.V(new n90(this, hr1Var3.getBoolean(2)));
        boolean z16 = hr1Var3.getBoolean(2);
        tb2.e eVar = this.f108830e;
        if (z16) {
            qd2.g0 g0Var3 = this.f108839q;
            if (!((g0Var3 == null || (hr1Var = g0Var3.f335584v) == null || !hr1Var.getBoolean(2)) ? false : true)) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "[launchDismissJob]", null);
                kotlinx.coroutines.q2 q2Var = this.f108835m;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                n82.b bVar = eVar.f363005i;
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                kotlinx.coroutines.l.d(bVar, kotlinx.coroutines.internal.b0.f293133a, null, new k90(this, null), 2, null);
            }
        } else {
            kotlinx.coroutines.q2 q2Var2 = this.f108835m;
            if (q2Var2 != null) {
                kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
            }
        }
        if (k4Var.C1(eVar)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            view = viewFindViewById3;
            m20Var = m20VarS0;
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTingBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteTingItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTingBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteTingItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            view = viewFindViewById3;
            m20Var = m20VarS0;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTingBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteTingItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTingBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteTingItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setOnClickListener(new q90(this, m20Var, g0Var));
        }
        view.setOnClickListener(new r90(g0Var, this, m20Var));
        viewFindViewById.setOnClickListener(new s90(this, m20Var, g0Var));
        this.f108839q = g0Var;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
        b("onBubbleDel");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        ViewGroup viewGroup = this.f108834i;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void j(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.g0) {
            qd2.g0 g0Var = (qd2.g0) data;
            e(g0Var);
            alive();
            gf5.m20 m20VarS0 = md2.k4.f304092a.S0(g0Var.f335584v);
            w62.c cVar = w62.c.f389175a;
            tb2.e eVar = this.f108830e;
            String strB = m20VarS0 != null ? m20VarS0.b() : null;
            if (strB == null) {
                strB = "";
            }
            w62.c.c(cVar, eVar, 1, 12, strB, 0, null, 0, 1, null, 0, j61.w0.CTRL_INDEX, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        return R.id.hhj;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void s() {
        b("onViewUnMount");
    }
}
