package gv;

import com.tencent.mm.magicbrush.plugin.scl.reporter.MagicSclBrandReporter$PreloadScene;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f256325d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f256326e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f256327f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f256328g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f256329h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(int i16, v0 v0Var, String str, String str2, String str3) {
        super(0);
        this.f256325d = i16;
        this.f256326e = v0Var;
        this.f256327f = str;
        this.f256328g = str2;
        this.f256329h = str3;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        MagicSclBrandReporter$PreloadScene magicSclBrandReporter$PreloadScene = this.f256325d == 3 ? MagicSclBrandReporter$PreloadScene.Expose : com.tencent.mm.storage.i1.f183474d ? MagicSclBrandReporter$PreloadScene.InBox : MagicSclBrandReporter$PreloadScene.OutBox;
        v0 v0Var = this.f256326e;
        pk0.f0 f0Var = (pk0.f0) v0Var.A.get("frames");
        if (f0Var != null) {
            String str = this.f256327f;
            String str2 = this.f256329h;
            StringBuilder sb6 = new StringBuilder("preLayout from native ");
            sb6.append(f0Var);
            sb6.append(".id frameSet:");
            sb6.append(str);
            sb6.append(" data:");
            String str3 = this.f256328g;
            sb6.append(str3.length());
            sb6.append(" ext:");
            sb6.append(str2);
            sb6.append(" reportScene:");
            sb6.append(magicSclBrandReporter$PreloadScene);
            m2.j("MicroMsg.MagicBrandBaseBiz", sb6.toString(), null);
            v0Var.f256342x.f(f0Var.f327876e, str, str3, magicSclBrandReporter$PreloadScene, str2, r0.f256323d);
        }
        return oh5.f0.f319900a;
    }
}
