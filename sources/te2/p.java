package te2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f364026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f364027e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f364028f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f364029g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(w wVar, View view, View view2, List list) {
        super(0);
        this.f364026d = wVar;
        this.f364027e = view;
        this.f364028f = view2;
        this.f364029g = list;
    }

    @Override // di5.a
    public Object invoke() {
        w wVar = this.f364026d;
        View doneBtn = this.f364027e;
        kotlin.jvm.internal.o.f(doneBtn, "$doneBtn");
        View view = this.f364028f;
        View viewFindViewById = view.findViewById(R.id.q5g);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = view.findViewById(R.id.q5n);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = view.findViewById(R.id.ohp);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        w.a(wVar, doneBtn, (TextView) viewFindViewById, viewFindViewById2, (TextView) viewFindViewById3, this.f364029g);
        return oh5.f0.f319900a;
    }
}
