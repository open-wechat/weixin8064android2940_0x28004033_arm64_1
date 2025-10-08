package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes2.dex */
public final class vo extends Cdo {

    /* renamed from: h, reason: collision with root package name */
    public final String f99104h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo(xn data) {
        super(R.layout.b3t, data);
        kotlin.jvm.internal.o.g(data, "data");
        this.f99104h = "Finder.FinderMsgMentionedConvert";
    }

    @Override // com.tencent.mm.plugin.finder.convert.Cdo
    public void q(c75.s0 holder, sf2.g gVar, int i16, List list) {
        sf2.v3 item = (sf2.v3) gVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder("username ");
        gl.dd ddVar = item.f355358d;
        String str = ddVar.field_username;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(" nickname ");
        String str2 = ddVar.field_nickname;
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append(" url ");
        String str3 = ddVar.field_headUrl;
        if (str3 == null) {
            str3 = "";
        }
        sb6.append(str3);
        sb6.append(" flag ");
        sb6.append(ddVar.field_extFlag);
        sb6.append(" content ");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.G1(ddVar.field_content));
        sb6.append(" id ");
        sb6.append(ddVar.field_id);
        sb6.append(" time ");
        sb6.append(ddVar.field_createTime);
        com.tencent.mm.sdk.platformtools.m2.j(this.f99104h, sb6.toString(), null);
        oe2.w wVar = new oe2.w(ddVar.field_headUrl, null, 2, null);
        int i17 = ddVar.field_extFlag;
        int i18 = i17 & 2;
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (i18 == 0 && (i17 & 1) == 0) {
            fj0.d dVarL = p1Var.l();
            View viewN = holder.n(R.id.a_4);
            kotlin.jvm.internal.o.f(viewN, "getView(...)");
            dVarL.c(wVar, (ImageView) viewN, p1Var.h(oe2.o1.f319033o));
        } else {
            fj0.d dVarA = p1Var.a();
            View viewN2 = holder.n(R.id.a_4);
            kotlin.jvm.internal.o.f(viewN2, "getView(...)");
            dVarA.c(wVar, (ImageView) viewN2, p1Var.h(oe2.o1.f319029h));
        }
        TextView textView = (TextView) holder.n(R.id.f42362jt2);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String field_content = ddVar.field_content;
        kotlin.jvm.internal.o.f(field_content, "field_content");
        String strR = wk5.i0.r(field_content, "@", "", false);
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(holder.f20431e, strR));
        View viewN3 = holder.n(R.id.o78);
        kotlin.jvm.internal.o.f(viewN3, "getView(...)");
        View viewN4 = holder.n(R.id.o48);
        kotlin.jvm.internal.o.f(viewN4, "getView(...)");
        A(ddVar, (ImageView) viewN3, (TextView) viewN4);
    }
}
