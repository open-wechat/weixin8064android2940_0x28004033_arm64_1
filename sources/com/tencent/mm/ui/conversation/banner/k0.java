package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.ui.gk;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import nt0.w1;
import tq4.lf;

/* loaded from: classes10.dex */
public class k0 extends yp4.b {
    public static final String G = "http://" + w9.a(R.string.fyq) + "/cgi-bin/report_mm?failuretype=1&devicetype=2&clientversion=%s&os=%s&username=%s&iport=%s&t=weixin_bulletin&f=xhtml&lang=%s";
    public boolean A;
    public boolean B;
    public String C;
    public e4 D;
    public IListener E;
    public View F;

    /* renamed from: m, reason: collision with root package name */
    public TextView f194626m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f194627n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f194628o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f194629p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f194630q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f194631r;

    /* renamed from: s, reason: collision with root package name */
    public ImageView f194632s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f194633t;

    /* renamed from: u, reason: collision with root package name */
    public ImageView f194634u;

    /* renamed from: v, reason: collision with root package name */
    public ProgressBar f194635v;

    /* renamed from: w, reason: collision with root package name */
    public String f194636w;

    /* renamed from: x, reason: collision with root package name */
    public int f194637x;

    /* renamed from: y, reason: collision with root package name */
    public int f194638y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f194639z;

    public k0(Context context) {
        super(context);
        this.f194637x = 0;
        this.F = null;
    }

    public static void m(k0 k0Var, int i16) {
        k0Var.getClass();
        Intent intent = new Intent();
        intent.putExtra("diagnose_state", i16);
        intent.putExtra("diagnose_percent", k0Var.f194638y);
        intent.putExtra("diagnose_kvInfo", k0Var.C);
        m2.j("MicroMsg.NetWarnView", "put state: %d, process: %d, kv: %s", Integer.valueOf(i16), Integer.valueOf(k0Var.f194638y), k0Var.C);
        oq4.l.j((Context) k0Var.f438412g.get(), "traceroute", ".ui.NetworkDiagnoseAllInOneUI", intent, null);
    }

    @Override // yp4.b
    public void a() {
        e4 e4Var = this.D;
        if (e4Var != null) {
            e4Var.d();
            this.D = null;
        }
        IListener iListener = this.E;
        if (iListener != null) {
            iListener.dead();
        }
    }

    @Override // yp4.b
    public int c() {
        return R.layout.c7f;
    }

    @Override // yp4.b
    public int d() {
        return 4;
    }

    @Override // yp4.b
    public void i(View view) {
        this.F = view.findViewById(R.id.kh7);
        this.f194626m = (TextView) view.findViewById(R.id.f42523kh2);
        this.f194627n = (TextView) view.findViewById(R.id.f42524kh3);
        this.f194628o = (TextView) view.findViewById(R.id.f42525kh4);
        this.f194629p = (TextView) view.findViewById(R.id.f42522kh1);
        this.f194635v = (ProgressBar) view.findViewById(R.id.kh6);
        this.f194631r = (ImageView) view.findViewById(R.id.f42526kh5);
        this.f194632s = (ImageView) view.findViewById(R.id.close_icon);
        this.f194633t = (ImageView) view.findViewById(R.id.f41542gd1);
        this.f194634u = (ImageView) view.findViewById(R.id.mwv);
        this.f194630q = (TextView) view.findViewById(R.id.dfs);
        this.f194632s.setVisibility(8);
    }

    @Override // yp4.b
    public boolean j() {
        int iO = n8.e().o();
        m2.j("MicroMsg.NetWarnView", "Update network status: %d", Integer.valueOf(iO));
        boolean z16 = true;
        boolean z17 = iO == 0 || iO == 5 || iO == 2 || iO == 3;
        if (z17) {
            g();
        } else if (!this.f438414i) {
            return false;
        }
        this.f194636w = String.format(G, "0x" + Integer.toHexString(lf.f366626g), vn.q.f384892a, w1.s(), n8.e().m(), k2.d());
        WeakReference weakReference = this.f438412g;
        if (iO == 0) {
            this.f194626m.setText(R.string.f46471wu);
            this.f194627n.setVisibility(8);
            this.f194629p.setVisibility(8);
            this.f194635v.setVisibility(8);
            this.f194631r.setVisibility(0);
            this.F.setOnClickListener(new h0(this));
        } else if (iO == 5) {
            this.f194626m.setText(R.string.h7k);
            this.f194627n.setText(((Context) weakReference.get()).getString(R.string.h7l));
            this.f194627n.setVisibility(0);
            this.f194629p.setVisibility(8);
            this.f194635v.setVisibility(8);
            this.f194631r.setVisibility(0);
            this.F.setOnClickListener(new j0(this));
        } else if (iO == 2) {
            if (this.f194637x == 1) {
                this.f194626m.setText(((Context) weakReference.get()).getResources().getString(R.string.h7j, Integer.valueOf(this.f194638y)));
            } else {
                this.f194626m.setText(R.string.h7i);
            }
            this.f194627n.setVisibility(8);
            this.f194629p.setVisibility(8);
            this.f194635v.setVisibility(8);
            this.f194631r.setVisibility(0);
            this.F.setOnClickListener(new i0(this));
        } else if (iO == 3) {
            this.f194626m.setText(R.string.h7g);
            this.f194627n.setVisibility(8);
            this.f194629p.setVisibility(8);
            this.f194635v.setVisibility(0);
            this.f194631r.setVisibility(0);
        }
        if (z17) {
            this.f194628o.setVisibility(8);
            this.f194626m.setVisibility(0);
            this.F.setBackgroundResource(R.drawable.f38928b71);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f194631r.getLayoutParams());
            layoutParams.setMargins(is4.a.b((Context) weakReference.get(), 28), 0, is4.a.b((Context) weakReference.get(), 24), 0);
            this.f194631r.setLayoutParams(layoutParams);
            Object tag = this.f194631r.getTag();
            if (tag == null || ((Integer) tag).intValue() != R.raw.icons_filled_error) {
                this.f194631r.setTag(Integer.valueOf(R.raw.icons_filled_error));
                this.f194631r.setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_filled_error, ((Context) weakReference.get()).getResources().getColor(R.color.f35373ac)));
            }
            this.f194633t.setVisibility(8);
            this.f194634u.setVisibility(8);
            this.f194630q.setVisibility(8);
        }
        if (!z17) {
            this.f194632s.setVisibility(8);
        }
        Object tag2 = this.f194634u.getTag();
        if (tag2 == null || ((Integer) tag2).intValue() != R.raw.chat_mute_notify_normal) {
            this.f194634u.setTag(Integer.valueOf(R.raw.chat_mute_notify_normal));
            this.f194634u.setImageResource(R.raw.chat_mute_notify_normal);
        }
        Object tag3 = this.f194632s.getTag();
        if (tag3 != null && ((Integer) tag3).intValue() == R.raw.chat_mute_notify_normal) {
            z16 = false;
        }
        if (z16) {
            this.f194632s.setTag(Integer.valueOf(R.raw.chat_mute_notify_normal));
            this.f194632s.setImageResource(R.drawable.f37822iv);
        }
        View view = this.F;
        int i16 = z17 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/conversation/banner/NetWarnBanner", "refreshAndReturnIsVisible", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/conversation/banner/NetWarnBanner", "refreshAndReturnIsVisible", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return z17;
    }

    @Override // yp4.b
    public void l(int i16) {
        View view = this.F;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/conversation/banner/NetWarnBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/conversation/banner/NetWarnBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
