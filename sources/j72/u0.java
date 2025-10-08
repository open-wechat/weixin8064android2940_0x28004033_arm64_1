package j72;

import android.view.View;
import android.widget.TextView;
import org.json.JSONException;
import wq4.ws1;
import zd2.n4;

/* loaded from: classes3.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f278355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ws1 f278356e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f278357f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f278358g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f278359h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextView f278360i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f278361m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(v0 v0Var, ws1 ws1Var, View view, TextView textView, View view2, TextView textView2, View view3) {
        super(3);
        this.f278355d = v0Var;
        this.f278356e = ws1Var;
        this.f278357f = view;
        this.f278358g = textView;
        this.f278359h = view2;
        this.f278360i = textView2;
        this.f278361m = view3;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        n4 data = (n4) obj;
        ((Boolean) obj2).booleanValue();
        ((Boolean) obj3).booleanValue();
        kotlin.jvm.internal.o.g(data, "data");
        View view = this.f278357f;
        TextView textView = this.f278358g;
        v0 v0Var = this.f278355d;
        ws1 ws1Var = this.f278356e;
        v0Var.h(ws1Var, data, view, textView);
        if (data.f443955a != 1) {
            v0Var.g(this.f278359h, this.f278360i, this.f278361m, ws1Var);
        }
        return oh5.f0.f319900a;
    }
}
