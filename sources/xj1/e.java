package xj1;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.d3;
import gl.c1;
import ht4.e0;
import r53.i3;
import rg0.j1;
import x90.x;

/* loaded from: classes9.dex */
public final class e extends c1 {

    /* renamed from: p0 */
    public static final e0 f424070p0 = c1.initAutoDBInfo(e.class);
    public d3 W;
    public CharSequence X;
    public String Y;
    public d Z;

    public e(d opDelegator) {
        kotlin.jvm.internal.o.g(opDelegator, "opDelegator");
        this.Z = opDelegator;
    }

    public final void D0() {
        CharSequence charSequenceI;
        if (this.Z != null) {
            if (kotlin.jvm.internal.o.b(this.field_sessionId, "bizfansnofiticationholder@bizfansmsg")) {
                String string = a3.f181960a.getString(R.string.n4n);
                this.Y = string;
                this.X = string;
                return;
            }
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.field_sessionId, true);
            this.W = d3VarN;
            this.Y = d3VarN != null ? d3VarN.l2() : null;
            d3 d3Var = this.W;
            if (d3Var == null || (charSequenceI = d3Var.C2) == null) {
                x xVar = (x) n0.c(x.class);
                Context context = a3.f181960a;
                String str = this.Y;
                ((w90.e) xVar).getClass();
                charSequenceI = a0.i(context, str);
            }
            this.X = charSequenceI;
        }
    }

    @Override // gl.c1, ht4.f0
    public e0 getDBInfo() {
        e0 info = f424070p0;
        kotlin.jvm.internal.o.f(info, "info");
        return info;
    }

    public String toString() {
        String str = this.Y;
        return str == null ? "" : str;
    }

    public final CharSequence y0() {
        if (this.Z == null) {
            return "";
        }
        Context context = a3.f181960a;
        String str = this.field_editingMsg;
        boolean z16 = true;
        if (!(str == null || wk5.n0.K(str))) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(context.getString(R.string.n41));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.a31)), 0, spannableStringBuilder.length(), 33);
            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) " ");
            x xVar = (x) n0.c(x.class);
            String str2 = this.field_editingMsg;
            ((w90.e) xVar).getClass();
            spannableStringBuilderAppend.append((CharSequence) a0.i(context, str2));
            return spannableStringBuilder;
        }
        if (!kotlin.jvm.internal.o.b(this.field_digestType, "47") && !kotlin.jvm.internal.o.b(this.field_digestType, "1048625")) {
            z16 = false;
        }
        if (z16) {
            String string = context.getString(R.string.tf);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        x xVar2 = (x) n0.c(x.class);
        String str3 = this.field_digest;
        ((w90.e) xVar2).getClass();
        return a0.i(context, str3);
    }

    public e() {
    }
}
