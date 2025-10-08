package cc2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.ma;
import com.tencent.mm.plugin.finder.live.widget.oa;
import com.tencent.mm.plugin.finder.live.widget.qa;
import org.json.JSONException;
import wq4.u52;

/* loaded from: classes.dex */
public final class u0 extends dc2.g {

    /* renamed from: h */
    public final int f22666h;

    /* renamed from: i */
    public final String f22667i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22666h = helper.f22514J;
        this.f22667i = "anchorlive.more.extendtrylivetime";
    }

    @Override // dc2.e
    public String g() {
        return this.f22667i;
    }

    @Override // dc2.e
    public boolean l() {
        p8 p8Var = this.f209953a;
        return zd2.g0.D3((zd2.g0) p8Var.c(zd2.g0.class), null, 1, null) && !((zd2.x0) p8Var.c(zd2.x0.class)).N3();
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        o(menu, this.f22666h, R.string.d9a, R.raw.icons_outlined_time);
        c7.a(c7.f22139a, 2, 1, null, 4, null);
    }

    @Override // dc2.g
    public int u() {
        return this.f22666h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException, Resources.NotFoundException {
        qa qaVar;
        int i16;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        e8 e8Var = p8Var.f22525f;
        if (e8Var != null) {
            qa qaVar2 = e8Var.f22209j;
            if (qaVar2 == null) {
                qaVar2 = new qa(p8Var.f22521d, p8Var.f22517b);
            }
            e8Var.f22209j = qaVar2;
        }
        if (e8Var != null && (qaVar = e8Var.f22209j) != null) {
            Context context = qaVar.f112901a;
            com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, 1, 2);
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            h0Var.f292782d = "";
            String string = context.getResources().getString(R.string.d9a);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            tb2.e eVar = qaVar.f112902b;
            u52 u52Var = ((zd2.g0) eVar.a(zd2.g0.class)).f443784m;
            if ((u52Var != null ? u52Var.getInteger(3) : 0) > 0) {
                string = context.getResources().getString(R.string.d9c);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                String string2 = context.getResources().getString(R.string.d_7);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                h0Var.f292782d = string2;
                i16 = 2;
            } else {
                String string3 = context.getResources().getString(R.string.d_6);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                h0Var.f292782d = string3;
                i16 = 1;
            }
            o3Var.q(string);
            o3Var.m(context.getResources().getString(R.string.sg), context.getResources().getString(R.string.x1));
            o3Var.u(context.getResources().getColor(R.color.a0c));
            com.tencent.mm.plugin.finder.live.widget.ja jaVar = new com.tencent.mm.plugin.finder.live.widget.ja(o3Var);
            ma maVar = new ma(qaVar, o3Var);
            o3Var.D = jaVar;
            o3Var.E = maVar;
            zd2.g0 g0Var = (zd2.g0) eVar.a(zd2.g0.class);
            u52 u52Var2 = g0Var.f443784m;
            int iA3 = g0Var.A3((u52Var2 != null ? u52Var2.getInteger(3) : 0) > 0 ? 2 : 1);
            o3Var.i(R.layout.ap5);
            View view = o3Var.f198538g;
            view.findViewById(R.id.i7l).setBackgroundResource(R.drawable.a4l);
            TextView textView = (TextView) view.findViewById(R.id.i7k);
            TextView textView2 = (TextView) view.findViewById(R.id.i7n);
            view.setOnClickListener(new oa(qaVar, iA3, h0Var, textView2, view, i16));
            if (i16 == 2) {
                textView.setText(view.getContext().getResources().getString(R.string.d9d));
                l62.c cVar = l62.c.f296145a;
                Context context2 = view.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                textView2.setText(cVar.a(context2, iA3, 2));
            } else {
                textView.setText(view.getContext().getResources().getString(R.string.d9b));
                l62.c cVar2 = l62.c.f296145a;
                Context context3 = view.getContext();
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                textView2.setText(cVar2.a(context3, iA3, 1));
            }
            o3Var.A();
            qaVar.a().set(0, Integer.valueOf(i16));
        }
        c7.a(c7.f22139a, 2, 2, null, 4, null);
    }
}
