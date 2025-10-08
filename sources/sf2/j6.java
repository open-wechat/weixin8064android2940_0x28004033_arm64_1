package sf2;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.xd2;

/* loaded from: classes2.dex */
public final class j6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m6 f355429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f355430e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f355431f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f355432g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f355433h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f355434i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ xd2 f355435m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(m6 m6Var, TextView textView, Context context, String str, boolean z16, int i16, xd2 xd2Var, Continuation continuation) {
        super(2, continuation);
        this.f355429d = m6Var;
        this.f355430e = textView;
        this.f355431f = context;
        this.f355432g = str;
        this.f355433h = z16;
        this.f355434i = i16;
        this.f355435m = xd2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j6(this.f355429d, this.f355430e, this.f355431f, this.f355432g, this.f355433h, this.f355434i, this.f355435m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        j6 j6Var = (j6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        String string;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m6 m6Var = this.f355429d;
        TextView textView = this.f355430e;
        Context context = this.f355431f;
        String str = this.f355432g;
        boolean z16 = this.f355433h;
        int i16 = this.f355434i;
        xd2 xd2Var = this.f355435m;
        Object objG3 = m6Var.G3(textView, context, str, z16, i16, 0, m6.A3(m6Var, xd2Var), false, 3, false, 0);
        Context context2 = this.f355431f;
        boolean z17 = this.f355433h;
        m6 m6Var2 = this.f355429d;
        m6Var2.getClass();
        boolean z18 = objG3 instanceof String;
        TextView textView2 = this.f355430e;
        if (z18) {
            bv4.m mVarC = bv4.n0.c(pp2.w5.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            StringBuilder sb6 = new StringBuilder();
            String str2 = this.f355432g;
            sb6.append(str2);
            sb6.append(objG3);
            CharSequence charSequenceHa = pp2.w5.ha((pp2.w5) mVarC, 0, sb6.toString(), context2, z17, m6Var2.f355474e, 0, false, 96, null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SyncGetImageModel", "setDefaultDrawerText String type match prefixText:" + str2 + ' ' + objG3 + " recommendDesc:" + ((Object) charSequenceHa) + " hashCode:" + m6Var2.hashCode(), null);
            if (!z17) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(str2);
                if (xd2Var == null || (string = xd2Var.getString(3)) == null) {
                    string = "";
                }
                sb7.append(string);
                charSequenceHa = sb7.toString();
            }
            textView2.setText(charSequenceHa);
        } else if (objG3 instanceof SpannableStringBuilder) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SyncGetImageModel", "setDefaultDrawerText SpannableStringBuilder type match " + objG3 + " hashCode:" + m6Var2.hashCode(), null);
            textView2.setText((CharSequence) objG3);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.SyncGetImageModel", "setDefaultDrawerText desc type match nothing !" + objG3 + " hashCode:" + m6Var2.hashCode(), null);
        }
        return oh5.f0.f319900a;
    }
}
