package uc2;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import java.util.HashMap;
import ld2.u;
import md2.s4;
import md2.t4;
import md2.y4;
import org.json.JSONException;
import wk5.n0;
import wq4.kf1;
import wq4.q02;
import zd2.k5;
import zd2.q5;
import zd2.v0;

/* loaded from: classes.dex */
public final class r extends com.tencent.mm.plugin.finder.live.plugin.i implements vc2.a {

    /* renamed from: p */
    public final HashMap f372111p;

    /* renamed from: q */
    public wc2.n f372112q;

    /* renamed from: r */
    public final oh5.g f372113r;

    /* renamed from: s */
    public boolean f372114s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f372111p = new HashMap();
        this.f372113r = oh5.h.a(new k(root, this));
    }

    public static final void s1(r rVar, k5 data) throws JSONException, Resources.NotFoundException {
        q02 q02Var = ((q5) rVar.P0(q5.class)).f444024i;
        m2.j("FinderLiveRestrictConsumePlugin", "receive consume dialog it: " + data, null);
        if (q02Var != null) {
            if (rVar.f372112q == null) {
                Context context = rVar.f3734d.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                rVar.f372112q = new wc2.n(context, rVar);
            }
            wc2.n nVar = rVar.f372112q;
            if (nVar != null) {
                xd2.j jVar = ((q5) rVar.P0(q5.class)).f444025m;
                kotlin.jvm.internal.o.g(data, "data");
                StringBuilder sb6 = new StringBuilder("showPanel data: ");
                sb6.append(data);
                sb6.append(" balanceData: ");
                sb6.append(jVar);
                sb6.append(" info: ");
                kf1 kf1Var = (kf1) q02Var.getCustom(2);
                sb6.append(kf1Var != null ? Long.valueOf(kf1Var.getLong(1)) : null);
                m2.j("RestrictConsumeDialogWidget", sb6.toString(), null);
                nVar.f390504t = data;
                long j16 = data.f443886b;
                nVar.f390501q = j16;
                s4 s4VarA = y4.f304305a.a(j16, q02Var);
                nVar.f390502r = s4VarA;
                if (s4VarA == s4.f304191e || s4VarA == s4.f304192f) {
                    String str = data.f443888d;
                    if (str == null || str.length() == 0) {
                        m2.e("RestrictConsumeDialogWidget", "showPanel verifyUrl is null or empty, change to normal mode, oriOoticeType: " + nVar.f390502r, null);
                        nVar.f390502r = s4.f304190d;
                    }
                }
                int iOrdinal = nVar.f390502r.ordinal();
                Context context2 = nVar.f111732d;
                if (iOrdinal == 0) {
                    TextView textView = nVar.f390497m;
                    if (textView == null) {
                        kotlin.jvm.internal.o.o("contentText");
                        throw null;
                    }
                    textView.setText(context2.getString(R.string.ebe, Long.valueOf(j16)));
                    TextView textView2 = nVar.f390500p;
                    if (textView2 == null) {
                        kotlin.jvm.internal.o.o("rightBtn");
                        throw null;
                    }
                    textView2.setText(context2.getString(R.string.ebf));
                } else if (iOrdinal == 1) {
                    TextView textView3 = nVar.f390497m;
                    if (textView3 == null) {
                        kotlin.jvm.internal.o.o("contentText");
                        throw null;
                    }
                    textView3.setText(context2.getString(R.string.ebc, Long.valueOf(j16)));
                    TextView textView4 = nVar.f390500p;
                    if (textView4 == null) {
                        kotlin.jvm.internal.o.o("rightBtn");
                        throw null;
                    }
                    textView4.setText(context2.getString(R.string.ebo));
                }
                s.f372115a.a(t4.f304204e, j16);
                TextView textView5 = nVar.f390498n;
                if (textView5 == null) {
                    kotlin.jvm.internal.o.o("consumeText");
                    throw null;
                }
                String string = textView5.getContext().getResources().getString(R.string.ebd);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                String string2 = textView5.getContext().getResources().getString(R.string.ebb);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
                kotlin.jvm.internal.o.f(str2, "format(...)");
                int I = n0.I(str2, string, 0, false, 6, null);
                int length = string.length() + I;
                SpannableString spannableString = new SpannableString(str2);
                spannableString.setSpan(new wc2.m(nVar), I, length, 33);
                textView5.setHighlightColor(textView5.getContext().getResources().getColor(android.R.color.transparent));
                textView5.setMovementMethod(LinkMovementMethod.getInstance());
                textView5.setText(spannableString);
                nVar.u();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x002d, code lost:
    
        r9 = r0.getValue();
     */
    @Override // aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A0(int r9, int r10, android.content.Intent r11) {
        /*
            r8 = this;
            boolean r10 = r8.f372114s
            if (r10 == 0) goto L4a
            java.util.HashMap r10 = r8.f372111p
            monitor-enter(r10)
            java.util.Set r11 = r10.entrySet()     // Catch: java.lang.Throwable -> L47
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> L47
        Lf:
            boolean r0 = r11.hasNext()     // Catch: java.lang.Throwable -> L47
            r1 = 0
            if (r0 == 0) goto L33
            java.lang.Object r0 = r11.next()     // Catch: java.lang.Throwable -> L47
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L47
            java.lang.Object r2 = r0.getKey()     // Catch: java.lang.Throwable -> L47
            java.lang.Number r2 = (java.lang.Number) r2     // Catch: java.lang.Throwable -> L47
            int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L47
            if (r2 != r9) goto L2a
            r2 = 1
            goto L2b
        L2a:
            r2 = 0
        L2b:
            if (r2 == 0) goto Lf
            java.lang.Object r9 = r0.getValue()     // Catch: java.lang.Throwable -> L47
            monitor-exit(r10)
            goto L35
        L33:
            monitor-exit(r10)
            r9 = r1
        L35:
            uc2.a r9 = (uc2.a) r9
            if (r9 == 0) goto L4a
            r3 = 0
            r4 = 0
            uc2.j r5 = new uc2.j
            r5.<init>(r8, r9, r1)
            r6 = 3
            r7 = 0
            r2 = r8
            ld2.u.n(r2, r3, r4, r5, r6, r7)
            goto L4a
        L47:
            r9 = move-exception
            monitor-exit(r10)
            throw r9
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uc2.r.A0(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        wc2.n nVar;
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        if (b.f372066a[status.ordinal()] != 1 || (nVar = this.f372112q) == null) {
            return;
        }
        nVar.a();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        wc2.n nVar = this.f372112q;
        if (nVar != null) {
            nVar.a();
        }
    }

    @Override // vc2.b
    public void a0(a verifyData) {
        kotlin.jvm.internal.o.g(verifyData, "verifyData");
        HashMap map = this.f372111p;
        int i16 = verifyData.f372062a;
        map.put(Integer.valueOf(i16 + 194735), verifyData);
        this.f372114s = true;
        Intent intent = new Intent();
        intent.putExtra("open_custom_style_url", true);
        intent.putExtra("forceHideShare", true);
        intent.putExtra("show_native_web_view", true);
        intent.putExtra("rawUrl", verifyData.f372064c);
        intent.putExtra("screen_orientation", 1);
        oq4.l.n(this.f3734d.getContext(), "webview", ".ui.tools.WebViewUI", intent, i16 + 194735);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void e1(float f16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((v0) P0(v0.class)).V1 != 1;
    }

    @Override // vc2.b
    public void l0(int i16, long j16, di5.q callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        u.n(this, null, null, new d(this, i16, j16, callback, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void m1() {
        ((q5) P0(q5.class)).f444021f.observe(this, new n(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public void t1(kf1 quotaData, boolean z16) {
        kotlin.jvm.internal.o.g(quotaData, "quotaData");
        m2.j("FinderLiveRestrictConsumePlugin", "updateQuotaMoneySetting amount " + quotaData.getLong(1) + " enable: " + quotaData.getInteger(0), null);
        u.n(this, null, null, new q(quotaData, z16, null), 3, null);
    }
}
