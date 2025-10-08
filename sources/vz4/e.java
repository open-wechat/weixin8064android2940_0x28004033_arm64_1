package vz4;

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelmulti.WxaInfo;
import com.tencent.mm.pluginsdk.ui.chat.o8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.l5;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f387640d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f387641e;

    /* renamed from: f */
    public final /* synthetic */ i8 f387642f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(kotlin.jvm.internal.h0 h0Var, nx4.c cVar, i8 i8Var) {
        super(1);
        this.f387640d = h0Var;
        this.f387641e = cVar;
        this.f387642f = i8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        b holder = (b) obj;
        kotlin.jvm.internal.o.g(holder, "holder");
        WxaInfo wxaInfoE = pz4.x0.e((rn0.q) this.f387640d.f292782d);
        o8 o8Var = new o8();
        o8Var.f180160a = wxaInfoE;
        nx4.c cVar = this.f387641e;
        o8Var.f180161b = cVar.v();
        o8Var.f180162c = pz4.x0.b(this.f387642f);
        l5.n(cVar, holder.f387599c, o8Var);
        LinearLayout linearLayout = holder.f387599c;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        TextView textView = holder.f387600d;
        if (textView != null) {
            Activity activityG = cVar.g();
            Object[] objArr = new Object[1];
            if (wxaInfoE == null || (str = wxaInfoE.f67121e) == null) {
                str = "";
            }
            objArr[0] = str;
            textView.setText(activityG.getString(R.string.epp, objArr));
        }
        WeImageView weImageView = holder.f387601e;
        if (weImageView != null) {
            weImageView.setImageResource(R.raw.app_brand_source_view_icon);
        }
        return oh5.f0.f319900a;
    }
}
