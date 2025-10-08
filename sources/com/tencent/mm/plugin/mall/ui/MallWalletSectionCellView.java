package com.tencent.mm.plugin.mall.ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.WcPayMoneyLoadingView;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.bp3;
import wq4.bs4;
import wq4.g86;
import wq4.gc0;
import wq4.q66;
import wq4.z76;
import wq4.z95;

/* loaded from: classes4.dex */
public class MallWalletSectionCellView extends LinearLayout {

    /* renamed from: v, reason: collision with root package name */
    public static final int f139523v = is4.a.b(a3.f181960a, 16);

    /* renamed from: d, reason: collision with root package name */
    public View f139524d;

    /* renamed from: e, reason: collision with root package name */
    public CdnImageView f139525e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f139526f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f139527g;

    /* renamed from: h, reason: collision with root package name */
    public CdnImageView f139528h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f139529i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f139530m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f139531n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f139532o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f139533p;

    /* renamed from: q, reason: collision with root package name */
    public View f139534q;

    /* renamed from: r, reason: collision with root package name */
    public ViewGroup f139535r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f139536s;

    /* renamed from: t, reason: collision with root package name */
    public WcPayMoneyLoadingView f139537t;

    /* renamed from: u, reason: collision with root package name */
    public z95 f139538u;

    public MallWalletSectionCellView(Context context) {
        super(context);
        d(context);
    }

    public static void a(MallWalletSectionCellView mallWalletSectionCellView, String str) {
        mallWalletSectionCellView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletSectionCellView", "clear reddot: %s", str);
        JSONObject redDotConfig = mallWalletSectionCellView.getRedDotConfig();
        if (redDotConfig == null) {
            return;
        }
        redDotConfig.remove(str);
        redDotConfig.remove(String.format("%s_expiretime", str));
        redDotConfig.remove(String.format("%s_wording", str));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_New_MALL_UI_ITEM_REDDOT_CONFIG_STRING_SYNC, redDotConfig.toString());
    }

    private JSONObject getRedDotConfig() {
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_New_MALL_UI_ITEM_REDDOT_CONFIG_STRING_SYNC, "");
        if (!x8.K0(str)) {
            try {
                return new JSONObject(str);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MallWalletSectionCellView", e16, "", new Object[0]);
            }
        }
        return null;
    }

    public final void b() {
        this.f139532o.setVisibility(8);
        this.f139530m.setVisibility(8);
        this.f139531n.setVisibility(8);
        this.f139533p.setVisibility(8);
        z95 z95Var = this.f139538u;
        if (z95Var == null || z95Var.f415858d != 4) {
            return;
        }
        this.f139527g.setText("");
    }

    public void c(q66 q66Var, JSONObject jSONObject, boolean z16, String str, boolean z17, j11.z0 z0Var, com.tencent.mm.plugin.wallet_core.utils.x1 x1Var) {
        g86 g86Var;
        LinkedList linkedList;
        z76 z76Var;
        gc0 gc0Var;
        com.tencent.mm.plugin.wallet_core.utils.y1.g(this.f139525e, q66Var.f408069d, -1, 0, 0, true, 1.0f);
        bp3 bp3Var = q66Var.f408072g;
        if (bp3Var == null || x8.K0(bp3Var.f395797d)) {
            this.f139528h.setImageResource(R.raw.icons_outlined_arrow);
            this.f139528h.setColorFilter(getContext().getResources().getColor(R.color.f35529eb), PorterDuff.Mode.SRC_ATOP);
        } else {
            com.tencent.mm.plugin.wallet_core.utils.y1.g(this.f139528h, q66Var.f408072g, R.drawable.ch7, 0, 0, true, 1.0f);
        }
        LinkedList linkedList2 = q66Var.f408070e;
        if (linkedList2 == null || linkedList2.size() <= 0) {
            this.f139526f.setText("");
        } else {
            com.tencent.mm.plugin.wallet_core.utils.y1.j(this.f139526f, (g86) linkedList2.get(0));
        }
        if (q66Var.f408077o != null) {
            if (js4.d.b() && (g86Var = q66Var.f408077o.f401588e) != null && (linkedList = g86Var.f399719d) != null && linkedList.size() > 0 && (gc0Var = (z76Var = (z76) q66Var.f408077o.f401588e.f399719d.get(0)).f415811n) != null) {
                gc0Var.f399786d = 4292966169L;
                z76Var.f415804d = 4292966169L;
            }
            com.tencent.mm.plugin.wallet_core.utils.y1.i(this.f139536s, q66Var.f408077o);
            this.f139536s.setVisibility(0);
        } else {
            this.f139536s.setVisibility(8);
        }
        LinkedList linkedList3 = q66Var.f408071f;
        if (linkedList3 == null || linkedList3.size() <= 0) {
            if (x8.K0(str)) {
                this.f139527g.setText("");
                this.f139537t.b();
                this.f139527g.setVisibility(0);
            } else {
                this.f139537t.e("", !z17);
                this.f139537t.setVisibility(0);
                this.f139527g.setVisibility(8);
            }
        } else if (x8.K0(str)) {
            com.tencent.mm.plugin.wallet_core.utils.y1.j(this.f139527g, (g86) linkedList3.get(0));
            this.f139537t.b();
            this.f139527g.setVisibility(0);
        } else {
            this.f139537t.e(str, !z17);
            this.f139537t.setVisibility(0);
            this.f139527g.setVisibility(8);
        }
        if (linkedList3 == null || linkedList3.size() <= 1) {
            this.f139529i.setVisibility(8);
        } else {
            com.tencent.mm.plugin.wallet_core.utils.y1.j(this.f139529i, (g86) linkedList3.get(1));
        }
        b();
        z95 z95Var = q66Var.f408073h;
        if (z95Var != null && jSONObject != null) {
            this.f139538u = z95Var;
            boolean z18 = jSONObject.optInt(z95Var.f415859e, 0) == 1;
            long jOptLong = jSONObject.optLong(String.format("%s_expiretime", q66Var.f408073h.f415859e), 0L);
            boolean z19 = (jOptLong <= 0 || System.currentTimeMillis() <= jOptLong) ? z18 : false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallWalletSectionCellView", "red dot expired: %s, %s, %s, %s, %s", q66Var.f408073h.f415859e, Long.valueOf(jOptLong), Boolean.valueOf(z18), Boolean.valueOf(z19), Integer.valueOf(q66Var.f408073h.f415858d));
            if (z18 && !z19) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22735, q66Var.f408073h.f415859e, 2, "");
            }
            if (z19) {
                int i16 = q66Var.f408073h.f415858d;
                if (i16 == 1) {
                    this.f139530m.setVisibility(0);
                } else if (i16 == 2) {
                    this.f139532o.setVisibility(0);
                } else if (i16 == 3) {
                    this.f139533p.setText(com.tencent.mm.plugin.wallet_core.utils.y1.e(getContext(), q66Var.f408073h.f415860f, null).toString());
                    this.f139533p.setContentDescription(getContext().getString(R.string.f45778c7, this.f139533p.getText()));
                    this.f139533p.setVisibility(0);
                } else if (i16 == 4) {
                    this.f139531n.setVisibility(0);
                    this.f139527g.setVisibility(0);
                    com.tencent.mm.plugin.wallet_core.utils.y1.j(this.f139527g, q66Var.f408073h.f415860f);
                    this.f139537t.b();
                } else {
                    z19 = false;
                }
                if (z19) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22735, q66Var.f408073h.f415859e, 1, "");
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22735, q66Var.f408073h.f415859e, 0, "Red Dot Type returned by server is invalid.");
                }
            }
        }
        bs4 bs4Var = q66Var.f408075m;
        if (bs4Var != null) {
            float f16 = bs4Var.f395901f;
            int iB = f139523v;
            int iB2 = f16 > 0.0f ? is4.a.b(getContext(), (int) f16) : iB;
            float f17 = bs4Var.f395902g;
            int iB3 = f17 > 0.0f ? is4.a.b(getContext(), (int) f17) : iB;
            float f18 = bs4Var.f395899d;
            int iB4 = f18 > 0.0f ? is4.a.b(getContext(), (int) f18) : iB;
            float f19 = bs4Var.f395900e;
            if (f19 > 0.0f) {
                iB = is4.a.b(getContext(), (int) f19);
            }
            this.f139535r.setPadding(iB2, iB4, iB3, iB);
        }
        if (z16) {
            this.f139526f.post(new n2(this));
        } else {
            View view = this.f139534q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mall/ui/MallWalletSectionCellView", "fillCell", "(Lcom/tencent/mm/protocal/protobuf/TableCellViewData;Lorg/json/JSONObject;ZLjava/lang/String;ZLcom/tencent/mm/plugin/appbrand/api/WeAppOpenUICallback;Lcom/tencent/mm/plugin/wallet_core/utils/WcPayViewEngineRender$RouteCallback;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/mall/ui/MallWalletSectionCellView", "fillCell", "(Lcom/tencent/mm/protocal/protobuf/TableCellViewData;Lorg/json/JSONObject;ZLjava/lang/String;ZLcom/tencent/mm/plugin/appbrand/api/WeAppOpenUICallback;Lcom/tencent/mm/plugin/wallet_core/utils/WcPayViewEngineRender$RouteCallback;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (q66Var.f408076n != null) {
            setOnClickListener(new o2(this, q66Var, z0Var, x1Var));
        }
    }

    public final void d(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bwu, (ViewGroup) this, true);
        this.f139524d = viewInflate;
        this.f139525e = (CdnImageView) viewInflate.findViewById(R.id.k2i);
        this.f139526f = (TextView) this.f139524d.findViewById(R.id.k2s);
        this.f139527g = (TextView) this.f139524d.findViewById(R.id.k2f);
        this.f139528h = (CdnImageView) this.f139524d.findViewById(R.id.k2q);
        this.f139529i = (TextView) this.f139524d.findViewById(R.id.k2r);
        ImageView imageView = (ImageView) this.f139524d.findViewById(R.id.k2m);
        this.f139530m = imageView;
        imageView.setContentDescription(context.getString(R.string.f45777c6));
        this.f139531n = (ImageView) this.f139524d.findViewById(R.id.k2p);
        TextView textView = (TextView) this.f139524d.findViewById(R.id.k2k);
        this.f139532o = textView;
        textView.setContentDescription(context.getString(R.string.f45777c6));
        this.f139533p = (TextView) this.f139524d.findViewById(R.id.k2l);
        this.f139534q = this.f139524d.findViewById(R.id.k2g);
        this.f139535r = (ViewGroup) this.f139524d.findViewById(R.id.k2j);
        this.f139536s = (TextView) this.f139524d.findViewById(R.id.k2h);
        this.f139537t = (WcPayMoneyLoadingView) this.f139524d.findViewById(R.id.k2e);
        this.f139537t.setLoadingPb((ProgressBar) this.f139524d.findViewById(R.id.pcr));
        setOrientation(1);
        setBackgroundResource(R.drawable.aj7);
    }

    public MallWalletSectionCellView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d(context);
    }

    public MallWalletSectionCellView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        d(context);
    }
}
