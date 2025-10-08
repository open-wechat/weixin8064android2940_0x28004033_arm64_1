package t32;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.d3;
import gl.v3;
import r53.i3;

/* loaded from: classes9.dex */
public final class t extends v3 {
    public static final ht4.e0 A1 = v3.initAutoDBInfo(t.class);

    /* renamed from: v1 */
    public s f360515v1;

    /* renamed from: w1 */
    public d3 f360516w1;

    /* renamed from: x1 */
    public CharSequence f360517x1;

    /* renamed from: y1 */
    public String f360518y1;

    /* renamed from: z1 */
    public String f360519z1;

    public t(s opDelegator) {
        kotlin.jvm.internal.o.g(opDelegator, "opDelegator");
        this.f360515v1 = opDelegator;
    }

    public final void D0() {
        CharSequence charSequenceBa;
        if (this.f360515v1 != null) {
            String str = this.field_sessionId;
            if (kotlin.jvm.internal.o.b(str, "findersayhisessionholder")) {
                String string = a3.f181960a.getString(R.string.eo7);
                this.f360518y1 = string;
                this.f360517x1 = string;
            } else {
                if (kotlin.jvm.internal.o.b(str, "finderaliassessionholder")) {
                    String string2 = a3.f181960a.getString(R.string.enm, b32.h.f11556a.f().G0());
                    this.f360518y1 = string2;
                    this.f360517x1 = string2;
                    return;
                }
                d3 d3VarM = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().m(this.field_sessionId);
                this.f360516w1 = d3VarM;
                this.f360518y1 = d3VarM != null ? d3VarM.l2() : null;
                d3 d3Var = this.f360516w1;
                if (d3Var == null || (charSequenceBa = d3Var.C2) == null) {
                    charSequenceBa = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ba(a3.f181960a, this.f360518y1);
                }
                this.f360517x1 = charSequenceBa;
            }
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof t) && ((t) obj).systemRowid == this.systemRowid;
    }

    @Override // gl.v3, ht4.f0
    public ht4.e0 getDBInfo() {
        ht4.e0 info = A1;
        kotlin.jvm.internal.o.f(info, "info");
        return info;
    }

    public int hashCode() {
        return (int) this.systemRowid;
    }

    public final CharSequence y0() {
        if (this.f360515v1 == null) {
            return "";
        }
        Context context = a3.f181960a;
        String str = this.field_editingMsg;
        if (str == null || wk5.n0.K(str)) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str2 = this.field_digest;
            ((w90.e) xVar).getClass();
            return com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(context.getString(R.string.enp));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.a31)), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) " ");
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        String str3 = this.field_editingMsg;
        ((w90.e) xVar2).getClass();
        spannableStringBuilderAppend.append((CharSequence) com.tencent.mm.pluginsdk.ui.span.a0.i(context, str3));
        return spannableStringBuilder;
    }

    public t() {
    }
}
