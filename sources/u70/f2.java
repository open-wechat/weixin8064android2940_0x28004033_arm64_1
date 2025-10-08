package u70;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.d5;
import wq4.i95;

/* loaded from: classes3.dex */
public final class f2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f370470d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f370471e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f370472f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f370473g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i95 f370474h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k2 f370475i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f370476m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f370477n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f370478o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(ImageView imageView, Bitmap bitmap, View view, View view2, i95 i95Var, k2 k2Var, String str, di5.l lVar, String str2, Continuation continuation) {
        super(2, continuation);
        this.f370470d = imageView;
        this.f370471e = bitmap;
        this.f370472f = view;
        this.f370473g = view2;
        this.f370474h = i95Var;
        this.f370475i = k2Var;
        this.f370476m = str;
        this.f370477n = lVar;
        this.f370478o = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f2(this.f370470d, this.f370471e, this.f370472f, this.f370473g, this.f370474h, this.f370475i, this.f370476m, this.f370477n, this.f370478o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f2 f2Var = (f2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        f2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f370470d.setImageBitmap(this.f370471e);
        View contentView = this.f370472f;
        d5 d5Var = new d5(contentView, -2, -2, false);
        d5Var.setOutsideTouchable(false);
        View view = this.f370473g;
        d5Var.showAsDropDown(view);
        di5.l lVar = this.f370477n;
        String str = this.f370478o;
        k2 k2Var = this.f370475i;
        contentView.setOnClickListener(new c2(lVar, str, k2Var, d5Var));
        i95 i95Var = this.f370474h;
        if (i95Var != null) {
            kotlin.jvm.internal.o.f(contentView, "$contentView");
            k2.B3(k2Var, i95Var, contentView, 3, this.f370476m);
        }
        k2Var.f370515d = new d2(d5Var);
        k2Var.f370516e = new e2(d5Var, view);
        return oh5.f0.f319900a;
    }
}
