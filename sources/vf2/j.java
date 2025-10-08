package vf2;

import android.view.ViewGroup;
import wq4.jp1;

/* loaded from: classes12.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f381331d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jp1 f381332e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f381333f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f381334g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ViewGroup viewGroup, jp1 jp1Var, String str, long j16) {
        super(1);
        this.f381331d = viewGroup;
        this.f381332e = jp1Var;
        this.f381333f = str;
        this.f381334g = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qg2.a config = (qg2.a) obj;
        kotlin.jvm.internal.o.g(config, "$this$config");
        ViewGroup viewGroup = this.f381331d;
        kotlin.jvm.internal.o.g(viewGroup, "<set-?>");
        config.f336890a = viewGroup;
        jp1 jp1Var = this.f381332e;
        config.f336894e = jp1Var;
        String string = jp1Var != null ? jp1Var.getString(3) : null;
        if (string == null) {
            string = "";
        }
        config.f336891b = string;
        String str = this.f381333f;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        config.f336892c = str;
        config.f336893d = this.f381334g;
        return oh5.f0.f319900a;
    }
}
