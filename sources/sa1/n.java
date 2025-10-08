package sa1;

import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import kotlin.jvm.internal.q;
import oh5.f0;
import ra1.a1;
import wq4.d93;

/* loaded from: classes6.dex */
public final class n extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f354232d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d93 f354233e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f354234f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MaterialModel f354235g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(a1 a1Var, d93 d93Var, long j16, MaterialModel materialModel) {
        super(0);
        this.f354232d = a1Var;
        this.f354233e = d93Var;
        this.f354234f = j16;
        this.f354235g = materialModel;
    }

    @Override // di5.a
    public Object invoke() {
        this.f354232d.a(true, p.f354237b.d(this.f354233e, this.f354234f, this.f354235g));
        return f0.f319900a;
    }
}
