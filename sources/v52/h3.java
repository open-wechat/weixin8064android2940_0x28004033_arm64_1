package v52;

import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.notice.BigGreenNoticeStatusView;
import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import dz0.qa;
import pp2.h7;
import wq4.rv1;
import wq4.xu4;
import wq4.ym2;

/* loaded from: classes3.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rv1 f378495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f378496e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f378497f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f378498g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BigGreenNoticeStatusView f378499h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(rv1 rv1Var, Context context, y42.l0 l0Var, String str, BigGreenNoticeStatusView bigGreenNoticeStatusView) {
        super(2);
        this.f378495d = rv1Var;
        this.f378496e = context;
        this.f378497f = l0Var;
        this.f378498g = str;
        this.f378499h = bigGreenNoticeStatusView;
    }

    public static final void a(String str, Context context, rv1 rv1Var, BigGreenNoticeStatusView bigGreenNoticeStatusView, rv1 rv1Var2, int i16) throws Resources.NotFoundException {
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        String string = rv1Var2.getString(4);
        kotlin.jvm.internal.o.d(string);
        rg0.j1.d().g(qa.wg((qa) mVarC, str, string, i16, null, null, 11, null, null, null, null, null, null, 4048, null));
        qa qaVar = (qa) bv4.n0.c(qa.class);
        String string2 = rv1Var2.getString(4);
        if (string2 == null) {
            string2 = "";
        }
        if (((f12.a1) qaVar).Ia(str, string2) == null) {
            qa qaVar2 = (qa) bv4.n0.c(qa.class);
            String string3 = rv1Var2.getString(4);
            ((f12.a1) qaVar2).da(str, string3 != null ? string3 : "", rv1Var2);
        } else {
            qa qaVar3 = (qa) bv4.n0.c(qa.class);
            String string4 = rv1Var2.getString(4);
            rv1 rv1VarIa = ((f12.a1) qaVar3).Ia(str, string4 != null ? string4 : "");
            if (rv1VarIa != null) {
                rv1VarIa.set(1, Integer.valueOf(rv1Var2.getInteger(1)));
            }
        }
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((p62.b4) ((h7) zVar.a((AppCompatActivity) context).c(h7.class))).f324651d.v0(str);
        if (rv1Var != null) {
            kotlin.jvm.internal.o.d(bigGreenNoticeStatusView);
            NoticeStatusView.g(bigGreenNoticeStatusView, str, false, new e3(rv1Var), 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void d(wq4.rv1 r28, java.lang.String r29, android.content.Context r30, y42.l0 r31, com.tencent.mm.plugin.finder.view.notice.BigGreenNoticeStatusView r32) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v52.h3.d(wq4.rv1, java.lang.String, android.content.Context, y42.l0, com.tencent.mm.plugin.finder.view.notice.BigGreenNoticeStatusView):void");
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        ym2 ym2VarA;
        String string;
        xu4 xu4Var;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        y42.l0 l0Var = this.f378497f;
        Context context = this.f378496e;
        rv1 rv1Var = this.f378495d;
        if (iIntValue != -1) {
            boolean z16 = false;
            if (rv1Var != null) {
                rv1Var.set(1, 0);
            }
            if (iIntValue == 1) {
                ((d10.i) ((e10.o) bv4.n0.c(e10.o.class))).aa(context, 2, false, new c3(rv1Var, context));
                lf0.g gVar = new lf0.g();
                gVar.s("pay_type", Integer.valueOf((rv1Var == null || (xu4Var = (xu4) rv1Var.getCustom(10)) == null || !xu4Var.getBoolean(0)) ? 0 : 1));
                if (rv1Var != null && (string = rv1Var.getString(8)) != null) {
                    if (string.length() > 0) {
                        z16 = true;
                    }
                }
                gVar.s("page_type", z16 ? "get_ticket" : "");
                lf0.g gVar2 = new lf0.g();
                gVar2.h("coupon_id", (rv1Var == null || (ym2VarA = md2.o.a(rv1Var)) == null) ? null : ym2VarA.getString(1));
                gVar2.o("ui_position", 1);
                y00.w0 w0Var = (y00.w0) bv4.n0.c(y00.w0.class);
                yc2.n4 n4Var = yc2.n4.f434173f;
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                String strValueOf = String.valueOf(((jz) zVar.a((AppCompatActivity) context).a(jz.class)).f126830m);
                String string2 = rv1Var.getString(3);
                String str = string2 == null ? "" : string2;
                String string3 = gVar.toString();
                String string4 = rv1Var.getString(4);
                BaseFinderFeed baseFinderFeed = l0Var.f429616f;
                long itemId = baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L;
                int integer = ((jz) zVar.a((MMActivity) context).a(jz.class)).J3().getInteger(5);
                String string5 = gVar2.toString();
                kotlin.jvm.internal.o.d(w0Var);
                y00.w0.f4(w0Var, n4Var, this.f378498g, 0L, 0, strValueOf, null, null, null, null, str, string3, string4, string5, itemId, integer, null, 33248, null);
                if (rv1Var != null) {
                    a(this.f378498g, this.f378496e, rv1Var, this.f378499h, rv1Var, 1);
                }
            }
        } else if (iIntValue2 != 0) {
            d(rv1Var, this.f378498g, context, l0Var, this.f378499h);
        } else if (rv1Var != null) {
            d3 d3Var = new d3(rv1Var, this.f378498g, context, l0Var, this.f378499h);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
            i1Var.f198461i = new f3(context);
            i1Var.f198469q = new g3(d3Var);
            i1Var.u();
        }
        return oh5.f0.f319900a;
    }
}
