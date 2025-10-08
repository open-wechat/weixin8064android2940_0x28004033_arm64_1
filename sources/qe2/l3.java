package qe2;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.tools.o3;
import dz0.na;
import g32.i4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;
import md2.k4;
import tw4.u7;
import wq4.al2;
import wq4.pr1;
import wq4.qr1;
import wq4.rr1;
import wq4.s00;
import wq4.tr1;

/* loaded from: classes.dex */
public final class l3 {

    /* renamed from: a */
    public static final l3 f336213a = new l3();

    public static final void b(TextView textView, boolean z16) {
        textView.setEnabled(z16);
        if (z16) {
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.an));
        } else {
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
        }
    }

    public final com.tencent.mm.plugin.finder.view.u0 a(Activity activity, tr1 lotteryInfo, di5.l claimCallback) {
        String string;
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(lotteryInfo, "lotteryInfo");
        kotlin.jvm.internal.o.g(claimCallback, "claimCallback");
        com.tencent.mm.plugin.finder.view.u0 u0Var = new com.tencent.mm.plugin.finder.view.u0(activity);
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.b13, (ViewGroup) new FrameLayout(activity), false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.c_x);
        kotlin.jvm.internal.o.d(textView);
        b(textView, false);
        EditText editText = (EditText) viewInflate.findViewById(R.id.bx0);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.hdg);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = "";
        k4.f304092a.Y2(editText, textView2, 96, 48, (48 & 16) != 0, (48 & 32) != 0 ? o3.MODE_CHINESE_AS_2 : null, new d3(h0Var, editText, textView));
        Resources resources = editText.getContext().getResources();
        Object[] objArr = new Object[1];
        pr1 pr1Var = (pr1) lotteryInfo.getCustom(13);
        if (pr1Var == null || (string = pr1Var.getString(1)) == null) {
            string = "";
        }
        objArr[0] = string;
        editText.setHint(resources.getString(R.string.dpm, objArr));
        ((TextView) viewInflate.findViewById(R.id.b5w)).setOnClickListener(new e3(u0Var));
        textView.setOnClickListener(new f3(u0Var, claimCallback, h0Var));
        u0Var.k(viewInflate);
        u0Var.a();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/LotteryUtil", "claimByCustomize", "(Landroid/app/Activity;Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;Lkotlin/jvm/functions/Function1;)Lcom/tencent/mm/plugin/finder/view/CustomInputBottomPage;", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewInflate.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewInflate, "com/tencent/mm/plugin/finder/lottery/LotteryUtil", "claimByCustomize", "(Landroid/app/Activity;Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;Lkotlin/jvm/functions/Function1;)Lcom/tencent/mm/plugin/finder/view/CustomInputBottomPage;", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewInflate.animate().alpha(1.0f).start();
        u0Var.q();
        viewInflate.postDelayed(new c3(viewInflate), 300L);
        return u0Var;
    }

    public final boolean c(Context context, String finderUsername, int i16, String lotteryId, long j16, al2 al2Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(lotteryId, "lotteryId");
        if (((Number) a20.f118939a.v().p()).intValue() <= 0) {
            u7.makeText(context, context.getResources().getString(R.string.cn9), 0).show();
            return false;
        }
        qr1 qr1Var = new qr1();
        qr1Var.set(0, finderUsername);
        qr1Var.set(5, Boolean.FALSE);
        ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).Ca(context, i16, qr1Var, lotteryId, j16, al2Var, false);
        return true;
    }

    public final String d(q01.b obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        StringBuilder sb6 = new StringBuilder();
        if (!TextUtils.isEmpty(obj.f332030f)) {
            sb6.append(obj.f332030f);
        }
        if (!TextUtils.isEmpty(obj.f332031g)) {
            sb6.append(" ");
            sb6.append(obj.f332031g);
        }
        if (!TextUtils.isEmpty(obj.f332032h)) {
            sb6.append(" ");
            sb6.append(obj.f332032h);
        }
        if (!TextUtils.isEmpty(obj.f332038q)) {
            sb6.append(" ");
            sb6.append(obj.f332038q);
        }
        if (!TextUtils.isEmpty(obj.f332034m)) {
            sb6.append(" ");
            sb6.append(obj.f332034m);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final Object e(long j16, byte[] bArr, Context context, String str, s00 s00Var, String str2, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        com.tencent.mm.sdk.platformtools.m2.j("LotteryUtil", str + " postClaim!", null);
        rr1 rr1Var = new rr1();
        rr1Var.set(1, i4.f235504a.a(11486));
        rr1Var.set(2, Long.valueOf(j16));
        rr1Var.set(3, com.tencent.mm.protobuf.g.b(bArr));
        rr1Var.set(4, str2 == null ? "" : str2);
        rr1Var.set(5, s00Var);
        rr1Var.set(6, Boolean.TRUE);
        qp2.j jVar = (qp2.j) rr1Var.d();
        qp2.j.r(jVar, context, null, 0L, 6, null);
        ma5.g gVarJ = jVar.j();
        if (gVarJ != null) {
            gVarJ.K(new h3(str, nVar, context));
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final void f(TextView tv5) {
        kotlin.jvm.internal.o.g(tv5, "tv");
        try {
            String string = tv5.getContext().getResources().getString(R.string.drt);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String str = tv5.getContext().getResources().getString(R.string.drs) + string;
            int I = wk5.n0.I(str, string, 0, false, 6, null);
            int length = string.length() + I;
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new a3(new WeakReference(tv5.getContext())), I, length, 33);
            tv5.setHighlightColor(tv5.getContext().getResources().getColor(android.R.color.transparent));
            tv5.setMovementMethod(LinkMovementMethod.getInstance());
            tv5.setText(spannableString);
        } catch (Exception e16) {
            j42.c.a(e16, "LotteryUtil-normalLotteryLicense");
        }
    }

    public final void g(TextView tv5, tr1 lotteryInfo) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(tv5, "tv");
        kotlin.jvm.internal.o.g(lotteryInfo, "lotteryInfo");
        String string = lotteryInfo.getString(17);
        if (string == null || string.length() == 0) {
            f(tv5);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("LotteryUtil", "normalLotteryLicense wording:" + string, null);
        try {
            String string2 = tv5.getContext().getResources().getString(R.string.drt);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String strT = wk5.i0.t(string, "%@", string2, false, 4, null);
            int I = wk5.n0.I(strT, string2, 0, false, 6, null);
            int length = string2.length() + I;
            SpannableString spannableString = new SpannableString(strT);
            spannableString.setSpan(new a3(new WeakReference(tv5.getContext())), I, length, 33);
            tv5.setHighlightColor(tv5.getContext().getResources().getColor(android.R.color.transparent));
            tv5.setMovementMethod(LinkMovementMethod.getInstance());
            tv5.setText(spannableString);
        } catch (Exception e16) {
            j42.c.a(e16, "LotteryUtil-normalLotteryLicense");
        }
    }

    public final Object h(long j16, byte[] bArr, Context context, String str, s00 s00Var, tr1 tr1Var, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        com.tencent.mm.sdk.platformtools.m2.j("LotteryUtil", str + " postClaim!", null);
        rr1 rr1Var = new rr1();
        rr1Var.set(1, i4.f235504a.a(11486));
        rr1Var.set(2, Long.valueOf(j16));
        rr1Var.set(3, com.tencent.mm.protobuf.g.b(bArr));
        rr1Var.set(4, tr1Var.getString(0));
        rr1Var.set(5, s00Var);
        ma5.g gVarJ = ((qp2.j) rr1Var.d()).j();
        if (gVarJ != null) {
            gVarJ.K(new j3(str, nVar, context));
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }
}
