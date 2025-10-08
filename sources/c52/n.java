package c52;

import android.content.Context;
import com.tencent.mm.ui.widget.dialog.v1;
import oh5.f0;
import ph5.b0;
import wq4.cl4;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f19647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f19648e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f19649f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f19650g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v1 f19651h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, long j16, String str, boolean z16, v1 v1Var) {
        super(1);
        this.f19647d = context;
        this.f19648e = j16;
        this.f19649f = str;
        this.f19650g = z16;
        this.f19651h = v1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        cl4 it = (cl4) obj;
        kotlin.jvm.internal.o.g(it, "it");
        q qVar = q.f19659a;
        qVar.c(this.f19647d, this.f19648e, true);
        qVar.b(this.f19647d, this.f19648e, this.f19649f, Boolean.valueOf(this.f19650g), b0.c(it));
        this.f19651h.o();
        return f0.f319900a;
    }
}
