package j72;

import android.view.View;
import android.widget.TextView;
import org.json.JSONException;
import wq4.ws1;
import zd2.n4;

/* loaded from: classes3.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f278346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f278347e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f278348f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ws1 f278349g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextView f278350h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f278351i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f278352m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(c2 c2Var, View view, TextView textView, ws1 ws1Var, TextView textView2, View view2, String str) {
        super(3);
        this.f278346d = c2Var;
        this.f278347e = view;
        this.f278348f = textView;
        this.f278349g = ws1Var;
        this.f278350h = textView2;
        this.f278351i = view2;
        this.f278352m = str;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        n4 data = (n4) obj;
        ((Boolean) obj2).booleanValue();
        ((Boolean) obj3).booleanValue();
        kotlin.jvm.internal.o.g(data, "data");
        this.f278346d.b(data, this.f278347e, this.f278348f);
        if (data.f443955a != 1) {
            c2 c2Var = this.f278346d;
            String str = this.f278349g.f413671d;
            if (str == null) {
                str = "";
            }
            TextView voteBtn = this.f278350h;
            kotlin.jvm.internal.o.f(voteBtn, "$voteBtn");
            View voteContainer = this.f278351i;
            kotlin.jvm.internal.o.f(voteContainer, "$voteContainer");
            c2Var.d(str, voteBtn, voteContainer, this.f278352m, false);
        }
        return oh5.f0.f319900a;
    }
}
