package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import nt0.x1;
import r53.i3;

/* loaded from: classes7.dex */
public final class m extends a {
    public final boolean B;
    public final oh5.g C;
    public final oh5.g D;
    public fs2.k E;
    public CharSequence F;

    public m(int i16, boolean z16) {
        super(8, i16);
        this.B = z16;
        this.C = oh5.h.a(new l(this));
        this.D = oh5.h.a(new k(this));
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public void a(Context context, b bVar) {
        TextPaint paint;
        if (bVar instanceof i) {
            fs2.k kVar = this.E;
            String str = kVar != null ? kVar.f233084e : null;
            if (kVar == null || str == null) {
                return;
            }
            this.f193896y = kVar.f233084e;
            d3 d3VarL = ((u1) ((i3) rg0.j1.s(i3.class))).fa().L(str);
            if (d3VarL == null) {
                d3VarL = ((u1) ((i3) rg0.j1.s(i3.class))).fa().f0(str);
            }
            f(d3VarL);
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String strH1 = this.A.h1();
            String str2 = this.f193926q;
            ((o53.a) u0Var).getClass();
            String strD = x1.d(strH1, str2);
            if (kotlin.jvm.internal.o.b(strD, kVar.f233085f)) {
                this.f193895x = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(context, strD, is4.a.h(context, R.dimen.f36708ia));
                fs2.i iVar = new fs2.i();
                iVar.f233066a = this.f193895x;
                iVar.f233067b = this.f193897z;
                iVar.f233068c = kVar.f233088i;
                iVar.f233069d = kVar.f233089j;
                TextView textView = ((i) bVar).f193958e;
                iVar.f233073h = textView != null ? textView.getPaint() : null;
                this.f193895x = es2.q.d(iVar).f233078a;
                return;
            }
            this.f193895x = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(context, strD, is4.a.h(context, R.dimen.f36708ia));
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str3 = kVar.f233085f;
            i iVar2 = (i) bVar;
            TextView textView2 = iVar2.f193958e;
            float textSize = (textView2 == null || (paint = textView2.getPaint()) == null) ? 0.0f : paint.getTextSize();
            ((w90.e) xVar).getClass();
            SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context, str3, textSize);
            kotlin.jvm.internal.o.f(spannableStringJ, "spanForSmiley(...)");
            fs2.i iVar3 = new fs2.i();
            iVar3.f233066a = spannableStringJ;
            iVar3.f233067b = this.f193897z;
            iVar3.f233068c = kVar.f233088i;
            iVar3.f233069d = kVar.f233089j;
            TextView textView3 = iVar2.f193958e;
            iVar3.f233073h = textView3 != null ? textView3.getPaint() : null;
            this.F = es2.q.d(iVar3).f233078a;
        }
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public c b() {
        return (j) ((oh5.n) this.C).getValue();
    }
}
