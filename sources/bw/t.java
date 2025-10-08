package bw;

import android.content.Context;
import android.text.Spannable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.feature.chatbot.IChatBotAgreement$AgreementInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.k3;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.dialog.x3;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.b2;

/* loaded from: classes7.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f18530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f18531e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f18532f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f18533g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f18534h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f18535i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d0 f18536m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ i1 f18537n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ f1 f18538o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context context, List list, String str, int i16, String str2, d0 d0Var, i1 i1Var, f1 f1Var, Continuation continuation) {
        super(2, continuation);
        this.f18531e = context;
        this.f18532f = list;
        this.f18533g = str;
        this.f18534h = i16;
        this.f18535i = str2;
        this.f18536m = d0Var;
        this.f18537n = i1Var;
        this.f18538o = f1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f18531e, this.f18532f, this.f18533g, this.f18534h, this.f18535i, this.f18536m, this.f18537n, this.f18538o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar;
        gw.a[] aVarArr;
        uh5.a aVar2;
        String str;
        Object objI;
        t tVar;
        uh5.a aVar3 = uh5.a.f373049d;
        int i16 = this.f18530d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            gw.l lVar = new gw.l(this.f18531e, this.f18532f, this.f18533g, this.f18534h, this.f18535i);
            Boolean bool = Boolean.FALSE;
            this.f18530d = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            Context context = (Context) lVar.f256436a.get();
            if (context == null) {
                rVar.resumeWith(Result.m311constructorimpl(bool));
                aVar = aVar3;
            } else {
                lVar.f256437b = false;
                o3 o3Var = new o3(context, 1, 0);
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.dyv, (ViewGroup) null, false);
                TextView textView = (TextView) viewInflate.findViewById(R.id.oqh);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.olw);
                boolean zN = wk5.i0.n("HK", b2.q(), true);
                textView.setText(context.getString(zN ? R.string.n5z : R.string.n5y));
                LinkedHashMap linkedHashMap = (LinkedHashMap) lVar.f256461f;
                IChatBotAgreement$AgreementInfo iChatBotAgreement$AgreementInfo = (IChatBotAgreement$AgreementInfo) linkedHashMap.get(2);
                String string = context.getString(zN ? R.string.f46811n61 : R.string.f46810n60);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                IChatBotAgreement$AgreementInfo iChatBotAgreement$AgreementInfo2 = (IChatBotAgreement$AgreementInfo) linkedHashMap.get(1);
                String string2 = context.getString(zN ? R.string.n5w : R.string.n5v);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                String string3 = context.getString(zN ? R.string.n5t : R.string.n5s, string, string2);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                m1 m1Var = (m1) bv4.n0.c(m1.class);
                gw.a[] aVarArr2 = {new gw.a(string, new gw.j(iChatBotAgreement$AgreementInfo, context, m1Var, lVar), R.color.f36140vr, 0, 8, null), new gw.a(string2, new gw.k(iChatBotAgreement$AgreementInfo2, context, m1Var, lVar), R.color.f36140vr, 0, 8, null)};
                Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(string3);
                int i17 = 0;
                while (i17 < 2) {
                    gw.a aVar4 = aVarArr2[i17];
                    int I = wk5.n0.I(string3, aVar4.f256426a, 0, false, 6, null);
                    if (I >= 0) {
                        aVarArr = aVarArr2;
                        str = string3;
                        aVar2 = aVar3;
                        spannableNewSpannable.setSpan(new gw.f(context.getColor(aVar4.f256428c), context.getColor(R.color.BW_0_Alpha_0_1), false, new gw.b(aVar4)), I, aVar4.f256426a.length() + I, aVar4.f256429d);
                    } else {
                        aVarArr = aVarArr2;
                        aVar2 = aVar3;
                        str = string3;
                    }
                    i17++;
                    aVarArr2 = aVarArr;
                    string3 = str;
                    aVar3 = aVar2;
                }
                aVar = aVar3;
                kotlin.jvm.internal.o.d(spannableNewSpannable);
                textView2.setText(spannableNewSpannable);
                textView2.setMovementMethod(new fw.d());
                o3Var.m(context.getString(R.string.n5u), context.getString(R.string.n5r));
                o3Var.n(1);
                o3Var.o(0);
                gw.g gVar = new gw.g(lVar, o3Var, rVar);
                gw.h hVar = new gw.h(lVar, o3Var, rVar);
                o3Var.D = gVar;
                o3Var.E = hVar;
                o3Var.j(viewInflate);
                m2.j("MicroMsg.PrivacyAgreementDialog", "gonna show dialog for " + lVar.f256458c + ", " + lVar.f256459d + ", " + lVar.f256460e, null);
                gw.i iVar = new gw.i(lVar);
                x3 x3Var = o3Var.f198535d;
                if (x3Var != null) {
                    x3Var.setOnShowListener(iVar);
                }
                k3 k3Var = o3Var.f198536e;
                if (k3Var != null) {
                    k3Var.f198504b.f198392k = iVar;
                }
                o3Var.l(new gw.c(lVar, o3Var.f198534J, rVar, bool));
                o3Var.A();
                rVar.l(new gw.d(o3Var));
            }
            objI = rVar.i();
            uh5.a aVar5 = uh5.a.f373049d;
            uh5.a aVar6 = aVar;
            if (objI == aVar6) {
                return aVar6;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objI = obj;
        }
        Boolean bool2 = (Boolean) objI;
        m2.j("MicroMsg.ChatBotRoutineService", "[+] privacy tos dialog was shown, ret:" + bool2, null);
        if (kotlin.jvm.internal.o.b(bool2, Boolean.TRUE)) {
            tVar = this;
            kotlinx.coroutines.l.d(tVar.f18536m.f18459e, null, null, new s(tVar.f18538o, tVar.f18533g, tVar.f18532f, null), 3, null);
        } else {
            tVar = this;
        }
        i1 i1Var = tVar.f18537n;
        if (i1Var != null) {
            i1Var.onResult(bool2);
        }
        return oh5.f0.f319900a;
    }
}
