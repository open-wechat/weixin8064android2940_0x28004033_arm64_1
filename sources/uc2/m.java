package uc2;

import android.content.Context;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.pluginsdk.ui.span.w0;
import md2.t4;
import md2.y4;
import oh5.f0;
import org.json.JSONException;
import wq4.q02;
import x90.x;
import zd2.k5;
import zd2.l5;
import zd2.q5;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k5 f372101d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f372102e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(k5 k5Var, r rVar) {
        super(3);
        this.f372101d = k5Var;
        this.f372102e = rVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        String string;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String verifyId = (String) obj2;
        String url = (String) obj3;
        kotlin.jvm.internal.o.g(verifyId, "verifyId");
        kotlin.jvm.internal.o.g(url, "url");
        r rVar = this.f372102e;
        k5 k5Var = this.f372101d;
        if (zBooleanValue) {
            k5Var.getClass();
            k5Var.f443887c = verifyId;
            k5Var.f443888d = url;
            wc2.q qVar = (wc2.q) ((oh5.n) rVar.f372113r).getValue();
            String id6 = k5Var.f443887c;
            String url2 = k5Var.f443888d;
            q02 q02Var = ((q5) rVar.P0(q5.class)).f444024i;
            if (q02Var == null || (string = q02Var.getString(5)) == null) {
                string = "";
            }
            String str = string;
            qVar.getClass();
            kotlin.jvm.internal.o.g(id6, "id");
            kotlin.jvm.internal.o.g(url2, "url");
            long j16 = k5Var.f443886b;
            qVar.f390511n = j16;
            qVar.f390512o = id6;
            qVar.f390513p = url2;
            qVar.u();
            s.f372115a.b(t4.f304214r, j16);
            TextView textView = qVar.f390509i;
            if (textView == null) {
                kotlin.jvm.internal.o.o("titleText");
                throw null;
            }
            textView.setOnTouchListener(new w0());
            TextView textView2 = qVar.f390509i;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("titleText");
                throw null;
            }
            x xVar = (x) n0.c(x.class);
            Context context = qVar.f111732d;
            TextView textView3 = qVar.f390509i;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("titleText");
                throw null;
            }
            textView2.setText(((w90.e) xVar).Na(context, str, (int) textView3.getTextSize(), 1, null));
        } else {
            y4.f304305a.e(k5Var.f443886b);
            ((q5) rVar.P0(q5.class)).f444026n.postValue(l5.f443934a);
        }
        return f0.f319900a;
    }
}
