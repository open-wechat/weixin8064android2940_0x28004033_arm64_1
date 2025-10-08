package jg1;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.wechat.aff.affroam.e2;
import com.tencent.wechat.aff.affroam.s0;
import jh1.c1;
import jh1.f0;
import yg1.s;

/* loaded from: classes7.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f279809d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f279810e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, f0 f0Var) {
        super(0);
        this.f279809d = qVar;
        this.f279810e = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        s0 s0VarC;
        q qVar = this.f279809d;
        if (qVar.f438414i) {
            f0 f0Var = this.f279810e;
            e2 e2Var = f0Var.f279946e;
            String strB = (e2Var == null || (s0VarC = e2Var.c()) == null) ? "" : s.b(s0VarC);
            if (f0Var instanceof c1) {
                TextView textView = qVar.f279816n;
                if (textView == null) {
                    kotlin.jvm.internal.o.o("titleTv");
                    throw null;
                }
                textView.setText(textView.getContext().getString(R.string.o5_, strB));
            } else {
                TextView textView2 = qVar.f279816n;
                if (textView2 == null) {
                    kotlin.jvm.internal.o.o("titleTv");
                    throw null;
                }
                textView2.setText(textView2.getContext().getString(R.string.o59, strB));
            }
        }
        return oh5.f0.f319900a;
    }
}
