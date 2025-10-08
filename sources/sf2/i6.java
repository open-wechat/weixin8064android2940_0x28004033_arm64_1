package sf2;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.xd2;

/* loaded from: classes2.dex */
public final class i6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m6 f355405d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f355406e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f355407f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f355408g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f355409h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f355410i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f355411m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f355412n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ xd2 f355413o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f355414p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f355415q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f355416r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(m6 m6Var, TextView textView, Context context, String str, boolean z16, int i16, int i17, boolean z17, xd2 xd2Var, int i18, boolean z18, int i19, Continuation continuation) {
        super(2, continuation);
        this.f355405d = m6Var;
        this.f355406e = textView;
        this.f355407f = context;
        this.f355408g = str;
        this.f355409h = z16;
        this.f355410i = i16;
        this.f355411m = i17;
        this.f355412n = z17;
        this.f355413o = xd2Var;
        this.f355414p = i18;
        this.f355415q = z18;
        this.f355416r = i19;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i6(this.f355405d, this.f355406e, this.f355407f, this.f355408g, this.f355409h, this.f355410i, this.f355411m, this.f355412n, this.f355413o, this.f355414p, this.f355415q, this.f355416r, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        i6 i6Var = (i6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        String str;
        String str2;
        String str3;
        Object[] objArr;
        SpannableStringBuilder spannableStringBuilderG7;
        String str4;
        String str5;
        String str6;
        Object[] objArr2;
        CharSequence charSequenceG7;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m6 m6Var = this.f355405d;
        TextView textView = this.f355406e;
        Context context = this.f355407f;
        String str7 = this.f355408g;
        boolean z16 = this.f355409h;
        int i16 = this.f355410i;
        boolean z17 = this.f355412n;
        int i17 = this.f355411m;
        int i18 = (i17 <= 0 || !z17) ? 0 : i17;
        xd2 xd2Var = this.f355413o;
        Object objG3 = m6Var.G3(textView, context, str7, z16, i16, i18, m6.A3(m6Var, xd2Var), this.f355412n, this.f355414p, this.f355415q, this.f355416r);
        Context context2 = this.f355407f;
        boolean z18 = this.f355409h;
        m6 m6Var2 = this.f355405d;
        m6Var2.getClass();
        boolean z19 = objG3 instanceof String;
        TextView textView2 = this.f355406e;
        String str8 = this.f355408g;
        if (z19) {
            bv4.m mVarC = bv4.n0.c(pp2.w5.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            SpannableStringBuilder spannableStringBuilderHa = pp2.w5.ha((pp2.w5) mVarC, (i17 <= 0 || !z17) ? 0 : i17, str8 + ' ' + objG3, context2, z18, 0, 0, false, 112, null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SyncGetImageModel", "String type match prefixText:" + str8 + ' ' + objG3 + " recommendDesc:" + ((Object) spannableStringBuilderHa) + " pos:" + m6Var2.f355476g + " hashCode:" + m6Var2.hashCode(), null);
            textView2.setText(spannableStringBuilderHa);
        } else if (objG3 instanceof SpannableString) {
            if (xd2Var == null) {
                bv4.m mVarC2 = bv4.n0.c(pp2.w5.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                pp2.w5 w5Var = (pp2.w5) mVarC2;
                int i19 = (i17 <= 0 || !z17) ? 0 : i17;
                SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(str8).append(' ').append((CharSequence) objG3);
                kotlin.jvm.internal.o.f(spannableStringBuilderAppend, "append(...)");
                int i26 = i19;
                str4 = " hashCode:";
                str5 = "Finder.SyncGetImageModel";
                str6 = " pos:";
                charSequenceG7 = pp2.w5.G7(w5Var, i26, spannableStringBuilderAppend, context2, z18, 0, 0, false, 112, null);
                objArr2 = null;
            } else {
                str4 = " hashCode:";
                str5 = "Finder.SyncGetImageModel";
                str6 = " pos:";
                objArr2 = null;
                charSequenceG7 = (CharSequence) objG3;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str5, "SpannableString type match " + ((Object) charSequenceG7) + str6 + m6Var2.f355476g + str4 + m6Var2.hashCode(), objArr2);
            textView2.setText(charSequenceG7);
        } else if (objG3 instanceof SpannableStringBuilder) {
            if (xd2Var == null) {
                bv4.m mVarC3 = bv4.n0.c(pp2.w5.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                pp2.w5 w5Var2 = (pp2.w5) mVarC3;
                int i27 = (i17 <= 0 || !z17) ? 0 : i17;
                SpannableStringBuilder spannableStringBuilderAppend2 = new SpannableStringBuilder(str8).append(' ').append((CharSequence) objG3);
                kotlin.jvm.internal.o.f(spannableStringBuilderAppend2, "append(...)");
                int i28 = i27;
                str = " pos:";
                str3 = "Finder.SyncGetImageModel";
                objArr = null;
                str2 = " hashCode:";
                spannableStringBuilderG7 = pp2.w5.G7(w5Var2, i28, spannableStringBuilderAppend2, context2, z18, 0, 0, false, 112, null);
            } else {
                str = " pos:";
                str2 = " hashCode:";
                str3 = "Finder.SyncGetImageModel";
                objArr = null;
                spannableStringBuilderG7 = (SpannableStringBuilder) objG3;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str3, "SpannableStringBuilder type match " + ((Object) spannableStringBuilderG7) + str + m6Var2.f355476g + str2 + m6Var2.hashCode(), objArr);
            textView2.setText(spannableStringBuilderG7);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.SyncGetImageModel", "desc type match nothing !" + objG3 + " pos:" + m6Var2.f355476g + " hashCode:" + m6Var2.hashCode(), null);
        }
        return oh5.f0.f319900a;
    }
}
