package com.tencent.mm.pluginsdk.ui.span;

import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import wq4.fv5;
import wq4.gv5;
import xp4.l3;
import yy0.o1;

/* loaded from: classes7.dex */
public class h1 implements x90.t {
    public static final rj.j I = new mn0.i(500);

    /* renamed from: J */
    public static final Class[] f180746J = {y45.n.class, x0.class, ForegroundColorSpan.class, t05.b.class};
    public static Boolean K = null;
    public Context A;
    public String C;
    public a E;
    public int F;
    public boolean G;
    public Object H;

    /* renamed from: a */
    public ArrayList f180747a;

    /* renamed from: b */
    public ArrayList f180748b;

    /* renamed from: c */
    public final ArrayList f180749c;

    /* renamed from: d */
    public TextView f180750d = null;

    /* renamed from: e */
    public boolean f180751e = false;

    /* renamed from: f */
    public boolean f180752f = false;

    /* renamed from: g */
    public boolean f180753g = true;

    /* renamed from: h */
    public boolean f180754h = false;

    /* renamed from: i */
    public boolean f180755i = false;

    /* renamed from: j */
    public boolean f180756j = true;

    /* renamed from: k */
    public boolean f180757k = true;

    /* renamed from: l */
    public boolean f180758l = false;

    /* renamed from: m */
    public boolean f180759m = false;

    /* renamed from: n */
    public boolean f180760n = false;

    /* renamed from: o */
    public boolean f180761o = false;

    /* renamed from: p */
    public boolean f180762p = false;

    /* renamed from: q */
    public boolean f180763q = false;

    /* renamed from: r */
    public boolean f180764r = false;

    /* renamed from: s */
    public boolean f180765s = true;

    /* renamed from: t */
    public boolean f180766t = true;

    /* renamed from: u */
    public boolean f180767u = false;

    /* renamed from: v */
    public boolean f180768v = false;

    /* renamed from: w */
    public Set f180769w = null;

    /* renamed from: x */
    public boolean f180770x = false;

    /* renamed from: y */
    public int f180771y = 0;

    /* renamed from: z */
    public int f180772z = 0;
    public boolean B = false;
    public int D = 0;

    public h1(Context context) {
        this.f180747a = new ArrayList();
        this.f180748b = new ArrayList();
        this.f180749c = new ArrayList();
        this.A = null;
        this.f180747a = new ArrayList();
        this.f180748b = new ArrayList();
        this.f180749c = new ArrayList();
        this.A = context;
    }

    public static boolean i() {
        Boolean bool = K;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_wxa_appbrand_link_string_logic, 0) == 1);
        K = boolValueOf;
        m2.j("MicroMsg.SpanProcessor", "useAppBrandLinkLogic:%b", boolValueOf);
        return K.booleanValue();
    }

    public final boolean a(String str, int i16, int i17) {
        l3 l3VarA = b.a(this.A, str, i16, i17, 0, 0);
        if (l3VarA == null) {
            return false;
        }
        Object obj = this.H;
        if (obj != null) {
            l3VarA.f426040e = obj;
        }
        this.f180747a.add(l3VarA);
        this.f180748b.add(new g1(this, i16, i17));
        return true;
    }

    public final boolean b(ArrayList arrayList, g1 g1Var) {
        boolean z16;
        Iterator it = arrayList.iterator();
        do {
            z16 = false;
            if (!it.hasNext()) {
                return false;
            }
            g1 g1Var2 = (g1) it.next();
            g1Var2.getClass();
            if (g1Var2.f180744b > g1Var.f180743a && g1Var.f180744b > g1Var2.f180743a) {
                z16 = true;
            }
        } while (!z16);
        return true;
    }

    public final void c(Spannable spannable) {
        if (this.f180750d == null || x8.K0(spannable.toString())) {
            return;
        }
        if (o1.F) {
            this.f180750d.setText(spannable, TextView.BufferType.SPANNABLE);
        } else {
            this.f180750d.setText(spannable);
        }
    }

    public final void d(SpannableString spannableString) {
        boolean z16;
        boolean z17 = false;
        if (this.f180750d != null) {
            w0 w0Var = new w0(this.f180750d.getContext());
            w0Var.f180833i = this.C;
            w0Var.f180835n = this.E;
            w0Var.f180836o = 0;
            w0Var.f180837p = this.F;
            Object obj = this.H;
            if (obj instanceof Bundle) {
                z17 = ((Bundle) obj).getBoolean("SHOULD_PERFORM_CLICK", false);
                z16 = ((Bundle) this.H).getBoolean("SHOULD_PERFORM_LONG_CLICK", false);
            } else {
                z16 = false;
            }
            if (z17) {
                w0Var.f180840s = new e1(this);
            }
            if (z16) {
                w0Var.f180838q = new f1(this);
            }
            this.f180750d.setOnTouchListener(w0Var);
            return;
        }
        if (spannableString != null) {
            x0[] x0VarArr = (x0[]) spannableString.getSpans(0, spannableString.length(), x0.class);
            if (x0VarArr != null && x0VarArr.length > 0 && this.C != null) {
                for (x0 x0Var : x0VarArr) {
                    x0Var.setSessionId(this.C);
                }
            }
            if (x0VarArr == null || x0VarArr.length <= 0) {
                return;
            }
            for (x0 x0Var2 : x0VarArr) {
                x0Var2.setAdTagClickCallback(this.E, 0);
                x0Var2.setAdTagClickScene(this.F);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.text.SpannableString e(java.lang.CharSequence r13, int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.span.h1.e(java.lang.CharSequence, int, boolean):android.text.SpannableString");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:815:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:816:0x023d  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v104, types: [java.lang.Object[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v117 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [int] */
    /* JADX WARN: Type inference failed for: r9v86 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.text.SpannableString f(java.lang.CharSequence r26, boolean r27, boolean r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3170
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.span.h1.f(java.lang.CharSequence, boolean, boolean):android.text.SpannableString");
    }

    public h1 g(TextView textView) {
        this.f180750d = textView;
        if (textView != null) {
            this.A = textView.getContext();
        }
        return this;
    }

    public final void h(l3 l3Var) {
        Object obj = this.H;
        if (obj == null || !(obj instanceof Bundle)) {
            return;
        }
        byte[] byteArray = ((Bundle) obj).getByteArray("adExtInfo");
        String str = l3Var.f426038c;
        if (byteArray != null) {
            String str2 = "";
            try {
                fv5 fv5Var = new fv5();
                LinkedList linkedList = fv5Var.f399433d;
                fv5Var.parseFrom(byteArray);
                if (linkedList != null) {
                    for (int i16 = 0; i16 < linkedList.size(); i16++) {
                        gv5 gv5Var = (gv5) linkedList.get(i16);
                        if (str != null && gv5Var != null && str.equals(gv5Var.f400330d)) {
                            str2 = gv5Var.f400331e;
                            m2.j("MicroMsg.SpanProcessor", "Ad first Comment url:%s AppendURL:%s", str, str2);
                        }
                    }
                }
            } catch (IOException unused) {
                m2.e("MicroMsg.SpanProcessor", "parse adExtInfo error", null);
            }
            if (x8.K0(str2)) {
                return;
            }
            ((Bundle) this.H).putString("AppendURL_" + str, str2);
        }
    }
}
