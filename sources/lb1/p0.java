package lb1;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.widget.MMFormVerifyCodeInputView;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import wq4.jn5;
import wq4.kn5;

/* loaded from: classes8.dex */
public final class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f297241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f297242e;

    public p0(b1 b1Var, String str) {
        this.f297241d = b1Var;
        this.f297242e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        MMFormVerifyCodeInputView mMFormVerifyCodeInputView;
        StringBuilder sb6 = new StringBuilder("sendSms appId:");
        b1 b1Var = this.f297241d;
        String str = b1Var.f297090b;
        sb6.append(str);
        sb6.append(", mobile:");
        String mobile = this.f297242e;
        sb6.append(mobile);
        com.tencent.mm.sdk.platformtools.m2.j("PhoneNumberAddLogic", sb6.toString(), null);
        e0 e0Var = b1Var.f297092d;
        if (e0Var != null && (mMFormVerifyCodeInputView = ((j1) e0Var).f297164d) != null) {
            mMFormVerifyCodeInputView.f82316h.setVisibility(8);
            mMFormVerifyCodeInputView.f82315g.setVisibility(0);
            mMFormVerifyCodeInputView.f82315g.setText(mMFormVerifyCodeInputView.getContext().getString(R.string.f46609a30, Integer.valueOf(mMFormVerifyCodeInputView.f82320o)));
            e4 e4Var = mMFormVerifyCodeInputView.f82322q;
            if (e4Var != null) {
                e4Var.d();
                mMFormVerifyCodeInputView.f82322q.c(1000L, 1000L);
            } else if (mMFormVerifyCodeInputView.getContext() != null) {
                e4 e4Var2 = new e4(mMFormVerifyCodeInputView.getContext().getMainLooper(), (d4) new mb1.c(mMFormVerifyCodeInputView), true);
                mMFormVerifyCodeInputView.f82322q = e4Var2;
                e4Var2.c(1000L, 1000L);
            } else {
                e4 e4Var3 = mMFormVerifyCodeInputView.f82322q;
                if (e4Var3 != null) {
                    e4Var3.d();
                }
            }
        }
        Context context = b1Var.f297089a;
        com.tencent.mm.ui.widget.dialog.d4 d4VarD = com.tencent.mm.ui.widget.dialog.d4.d(context, context.getString(R.string.a3u), true, null);
        l2 l2Var = l2.f297218a;
        j2 j2VarA = l2Var.a(str);
        if (j2VarA != null) {
            j2 j2VarA2 = l2Var.a(str);
            Long lValueOf = j2VarA2 != null ? Long.valueOf(j2VarA2.f297180l) : null;
            kotlin.jvm.internal.o.d(lValueOf);
            j2VarA.f297180l = lValueOf.longValue() + 1;
        }
        kotlin.jvm.internal.o.g(mobile, "mobile");
        u0 u0Var = new u0(b1Var, d4VarD);
        jn5 jn5Var = new jn5();
        jn5Var.f402577d = str;
        jn5Var.f402578e = mobile;
        ((e65.q) ((com.tencent.mm.plugin.appbrand.networking.c0) uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/customphone/sendverifycode", str, jn5Var, kn5.class).u(new n(u0Var))).p(new o(u0Var));
    }
}
