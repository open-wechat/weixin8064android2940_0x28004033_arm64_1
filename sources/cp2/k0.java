package cp2;

import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.f9;
import com.tencent.mm.plugin.finder.assist.i9;
import com.tencent.mm.plugin.finder.view.UnchangeTextView;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.FlowTextMixView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import g4.d1;
import g4.o1;
import java.util.WeakHashMap;
import md2.k4;
import zd2.v0;

/* loaded from: classes3.dex */
public final class k0 extends com.tencent.mm.plugin.finder.live.plugin.i {
    public static final e0 E = new e0(null);
    public final i9 A;
    public int B;
    public int C;
    public String D;

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f205169p;

    /* renamed from: q, reason: collision with root package name */
    public final UnchangeTextView f205170q;

    /* renamed from: r, reason: collision with root package name */
    public final UnchangeTextView f205171r;

    /* renamed from: s, reason: collision with root package name */
    public final UnchangeTextView f205172s;

    /* renamed from: t, reason: collision with root package name */
    public final FlowTextMixView f205173t;

    /* renamed from: u, reason: collision with root package name */
    public final WxRecyclerView f205174u;

    /* renamed from: v, reason: collision with root package name */
    public final UnchangeTextView f205175v;

    /* renamed from: w, reason: collision with root package name */
    public final TextView f205176w;

    /* renamed from: x, reason: collision with root package name */
    public final LinearLayout f205177x;

    /* renamed from: y, reason: collision with root package name */
    public final ap2.g0 f205178y;

    /* renamed from: z, reason: collision with root package name */
    public CountDownTimer f205179z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f205169p = statusMonitor;
        f9 f9Var = i9.f96777f;
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.A = f9.a(f9Var, context, root.getContext().getResources().getString(R.string.f9y), 500L, null, 8, null);
        LinearLayout linearLayout = (LinearLayout) root.findViewById(R.id.p8m);
        this.f205170q = (UnchangeTextView) root.findViewById(R.id.p8k);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) root.findViewById(R.id.p8j);
        this.f205174u = wxRecyclerView;
        UnchangeTextView unchangeTextView = (UnchangeTextView) root.findViewById(R.id.p8q);
        this.f205171r = unchangeTextView;
        this.f205172s = (UnchangeTextView) root.findViewById(R.id.p8i);
        this.f205173t = (FlowTextMixView) root.findViewById(R.id.p8p);
        UnchangeTextView unchangeTextView2 = (UnchangeTextView) root.findViewById(R.id.p8h);
        this.f205175v = unchangeTextView2;
        RelativeLayout relativeLayout = (RelativeLayout) root.findViewById(R.id.p8l);
        TextView textView = (TextView) root.findViewById(R.id.p8o);
        this.f205176w = textView;
        if (wxRecyclerView != null) {
            WeakHashMap weakHashMap = o1.f235921a;
            d1.t(wxRecyclerView, false);
        }
        ap2.g0 g0Var = new ap2.g0(root, S0());
        this.f205178y = g0Var;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter(g0Var);
        }
        if (wxRecyclerView != null) {
            wxRecyclerView.setLayoutManager(new LinearLayoutManager(root.getContext()));
        }
        this.f205177x = (LinearLayout) root.findViewById(R.id.p8n);
        g0Var.f8525g = new a0(this, root);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(b0.f205145d);
        }
        root.setOnClickListener(new c0(this));
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new d0(this));
        }
        if (unchangeTextView != null) {
            sj.a(unchangeTextView);
        }
        if (unchangeTextView2 != null) {
            sj.a(unchangeTextView2);
        }
        if (textView != null) {
            sj.a(textView);
        }
        this.D = "";
    }

    @Override // aj0.a
    public boolean B0() {
        if (this.f3734d.getVisibility() != 0) {
            return false;
        }
        K0(8);
        u1(8);
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        CountDownTimer countDownTimer;
        int i17 = ((v0) P0(v0.class)).f444148f6;
        e0 e0Var = E;
        if (i17 == 0 || i17 == e0Var.hashCode()) {
            if (i16 == 0) {
                ((v0) P0(v0.class)).f444148f6 = e0Var.hashCode();
            } else {
                ((v0) P0(v0.class)).f444148f6 = 0;
            }
            if (i16 == 8 && (countDownTimer = this.f205179z) != null) {
                countDownTimer.cancel();
            }
            super.K0(i16);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 99) {
            v1();
        } else if (iOrdinal == 100) {
            CountDownTimer countDownTimer = this.f205179z;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            K0(8);
            u1(8);
        }
        super.M0(status, bundle);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        CountDownTimer countDownTimer = this.f205179z;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((v0) P0(v0.class)).V1 != 2;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final boolean s1() {
        return k4.f304092a.A1() || ((v0) P0(v0.class)).Q;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0162 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x017c A[LOOP:0: B:152:0x0176->B:154:0x017c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:174:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t1() {
        /*
            Method dump skipped, instructions count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cp2.k0.t1():void");
    }

    public final void u1(int i16) {
        aj0.c cVar = this.f205169p;
        if (i16 == 0 && this.f3734d.getVisibility() == 0) {
            v0 v0Var = (v0) P0(v0.class);
            boolean z16 = v0Var.D1;
            if (z16) {
                return;
            }
            v0Var.D1 = !z16;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", v0Var.D1);
            cVar.statusChange(aj0.b.S2, bundle);
            return;
        }
        v0 v0Var2 = (v0) P0(v0.class);
        boolean z17 = v0Var2.D1;
        if (z17) {
            v0Var2.D1 = !z17;
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", v0Var2.D1);
            cVar.statusChange(aj0.b.S2, bundle2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x024f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0333 A[LOOP:0: B:257:0x032d->B:259:0x0333, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v1() {
        /*
            Method dump skipped, instructions count: 885
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cp2.k0.v1():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0043, code lost:
    
        if ((r1 != null && r1.getInteger(4) == 4) != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w1() {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cp2.k0.w1():void");
    }
}
