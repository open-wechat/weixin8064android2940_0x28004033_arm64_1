package tz4;

import android.text.SpannableString;
import com.tencent.mm.pluginsdk.ui.span.x0;
import com.tencent.mm.ui.chatting.viewitems.cq;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0[] f368507d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f368508e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f368509f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(x0[] x0VarArr, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2) {
        super(1);
        this.f368507d = x0VarArr;
        this.f368508e = h0Var;
        this.f368509f = h0Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        cq it = (cq) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ArrayList arrayList = it.f190758l;
        arrayList.clear();
        x0[] textSpans = this.f368507d;
        kotlin.jvm.internal.o.f(textSpans, "$textSpans");
        for (x0 x0Var : textSpans) {
            kotlin.jvm.internal.h0 h0Var = this.f368508e;
            int[] iArr = {((SpannableString) h0Var.f292782d).getSpanStart(x0Var), ((SpannableString) h0Var.f292782d).getSpanEnd(x0Var), com.tencent.mm.ui.chatting.viewitems.a0.u(x0Var)};
            if (iArr[1] - iArr[0] < ((String) this.f368509f.f292782d).length()) {
                arrayList.add(iArr);
            }
        }
        return oh5.f0.f319900a;
    }
}
