package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.text.format.Time;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMSlideDelView;
import com.tencent.mm.ui.gk;
import com.tencent.wcdb.core.Database;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class o2 extends com.tencent.mm.ui.r9 {
    public static long H = 2000;
    public static final /* synthetic */ int I = 0;
    public String A;
    public final m2 B;
    public final int C;
    public final int D;
    public k2 E;
    public boolean F;
    public final com.tencent.mm.sdk.platformtools.e4 G;

    /* renamed from: o */
    public final ColorStateList[] f195020o;

    /* renamed from: p */
    public HashMap f195021p;

    /* renamed from: q */
    public final boolean f195022q;

    /* renamed from: r */
    public final tw4.c6 f195023r;

    /* renamed from: s */
    public final float f195024s;

    /* renamed from: t */
    public final float f195025t;

    /* renamed from: u */
    public final float f195026u;

    /* renamed from: v */
    public final Drawable f195027v;

    /* renamed from: w */
    public boolean f195028w;

    /* renamed from: x */
    public boolean f195029x;

    /* renamed from: y */
    public boolean f195030y;

    /* renamed from: z */
    public final tw4.w8 f195031z;

    public o2(Context context, com.tencent.mm.ui.q9 q9Var) {
        super(context, new com.tencent.mm.storage.p3());
        ColorStateList[] colorStateListArr = new ColorStateList[5];
        this.f195020o = colorStateListArr;
        this.f195022q = true;
        this.f195023r = MMSlideDelView.getItemStatusCallBack();
        this.f195024s = -1.0f;
        this.f195025t = -1.0f;
        this.f195026u = -1.0f;
        this.f195028w = false;
        this.f195029x = false;
        this.f195030y = false;
        this.f195031z = new g2(this);
        this.A = "";
        this.B = new m2(this);
        this.F = false;
        this.G = new com.tencent.mm.sdk.platformtools.e4(rg0.j1.e().a(), (com.tencent.mm.sdk.platformtools.d4) new h2(this), false);
        this.f196428h = q9Var;
        colorStateListArr[0] = is4.a.e(context, R.color.tk);
        colorStateListArr[1] = is4.a.e(context, R.color.a31);
        colorStateListArr[3] = is4.a.e(context, R.color.a0c);
        colorStateListArr[2] = is4.a.e(context, R.color.ym);
        colorStateListArr[2] = is4.a.e(context, R.color.ym);
        colorStateListArr[4] = is4.a.e(context, R.color.vl);
        this.f195021p = new HashMap();
        if (is4.a.E(context)) {
            this.D = context.getResources().getDimensionPixelSize(R.dimen.as);
            this.C = context.getResources().getDimensionPixelSize(R.dimen.at);
        } else if (is4.a.D(context)) {
            this.D = context.getResources().getDimensionPixelSize(R.dimen.ar);
            this.C = context.getResources().getDimensionPixelSize(R.dimen.at);
        } else {
            this.D = context.getResources().getDimensionPixelSize(R.dimen.aq);
            this.C = context.getResources().getDimensionPixelSize(R.dimen.au);
        }
        this.f195024s = is4.a.h(context, R.dimen.ia);
        this.f195025t = is4.a.h(context, R.dimen.h2);
        this.f195026u = is4.a.h(context, R.dimen.ja);
        this.f195027v = gk.e(context, R.raw.icons_outlined_bellring_off, context.getResources().getColor(R.color.eb));
    }

    public final String A(com.tencent.mm.storage.p3 p3Var) {
        if (p3Var.S0() != 0 || !com.tencent.mm.storage.d3.E4(p3Var.l1())) {
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String strI0 = p3Var.I0();
            ((o53.a) u0Var).getClass();
            return nt0.x1.c(strI0);
        }
        p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
        String strI02 = p3Var.I0();
        String strL1 = p3Var.l1();
        ((o53.a) u0Var2).getClass();
        return nt0.x1.d(strI02, strL1);
    }

    public String B() {
        return "";
    }

    public int C(String str) {
        if (str == null || str.length() <= 0) {
            return 1;
        }
        try {
            return Integer.valueOf(str).intValue();
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:426:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x0a65  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.CharSequence D(com.tencent.mm.storage.p3 r20, int r21, com.tencent.mm.ui.conversation.m2 r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 2784
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.o2.D(com.tencent.mm.storage.p3, int, com.tencent.mm.ui.conversation.m2, boolean):java.lang.CharSequence");
    }

    public void E() {
        this.G.d();
        HashMap map = this.f195021p;
        if (map != null) {
            map.clear();
            this.f195021p = null;
        }
        c();
        this.f196428h = null;
        w();
    }

    public void F() {
        tw4.c6 c6Var = this.f195023r;
        if (c6Var != null) {
            c6Var.c();
        }
        this.f195028w = false;
    }

    public void G() {
        HashMap map;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationAdapter", "dkpno onResume mIsFront:%b  mNeedReCreate:%b mChangedBackground:%b mContactBackground:%b", Boolean.valueOf(this.f195028w), Boolean.valueOf(this.f195030y), Boolean.valueOf(this.f195029x), Boolean.FALSE);
        this.f195028w = true;
        Time time = new Time();
        time.setToNow();
        String string = qp4.s.a("MM/dd", time).toString();
        boolean zEquals = true ^ this.A.equals(string);
        this.A = string;
        if (zEquals && (map = this.f195021p) != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                ((l2) ((Map.Entry) it.next()).getValue()).f194927c = null;
            }
        }
        if (this.f195029x) {
            f();
            this.f195029x = false;
        }
    }

    @Override // com.tencent.mm.ui.r9, ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (obj == null || !(obj instanceof String)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationAdapter", "onNotifyChange obj not String event:%d stg:%s obj:%s", Integer.valueOf(i16), y0Var, obj);
        } else {
            onNotifyChange((String) obj, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:489:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x08ef  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x0956  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x09ee  */
    /* JADX WARN: Removed duplicated region for block: B:663:0x0a83  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x0abb  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r29, android.view.View r30, android.view.ViewGroup r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2815
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.o2.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9, ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        HashMap map;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationAdapter", "dkpno onNotifyChange mIsFront:%b mChangedBackground:%b event:%s", Boolean.valueOf(this.f195028w), Boolean.valueOf(this.f195029x), str);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && (map = this.f195021p) != null) {
            map.remove(str);
        }
        if (!this.f195028w) {
            this.f195029x = true;
            return;
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.G;
        e4Var.e();
        this.F = true;
        if (e4Var.e()) {
            com.tencent.mm.sdk.platformtools.x3.h(new i2(this));
        }
    }

    @Override // com.tencent.mm.ui.r9
    /* renamed from: t */
    public com.tencent.mm.storage.p3 d(com.tencent.mm.storage.p3 p3Var, Cursor cursor) {
        if (p3Var == null) {
            p3Var = new com.tencent.mm.storage.p3();
        }
        p3Var.v1("");
        p3Var.y1("");
        p3Var.convertFrom(cursor);
        return p3Var;
    }

    public final String u(String str) {
        if (str == null || str.length() != 32) {
            return null;
        }
        return ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).u(str);
    }

    public void v(String str, n2 n2Var) {
    }

    public void w() {
    }

    public void x(com.tencent.mm.storage.p3 p3Var, boolean z16, int i16, boolean z17, View view) {
    }

    public void y(l2 l2Var, com.tencent.mm.storage.p3 p3Var, n2 n2Var, View view) {
        if ((this.f196425e instanceof NewBizConversationUI) && l2Var.f194934j && p3Var.F0() != -1) {
            n2Var.f194984a.findViewById(R.id.cj0).setBackgroundResource(R.drawable.q2);
        } else if (!l2Var.f194934j || p3Var.F0() == -1) {
            view.findViewById(R.id.cj0).setBackgroundResource(R.drawable.q2);
        } else {
            view.findViewById(R.id.cj0).setBackgroundResource(R.drawable.q1);
        }
    }

    public CharSequence z(com.tencent.mm.storage.p3 p3Var) {
        return p3Var.e1() == 1 ? this.f196425e.getString(R.string.gqx) : p3Var.F0() == Database.DictDefaultMatchValue ? "" : qp4.m1.f(this.f196425e, p3Var.F0(), true);
    }
}
