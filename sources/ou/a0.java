package ou;

import com.tencent.mm.magicbrush.plugin.scl.reporter.MagicSclBrandReporter$PreloadScene;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f322363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f322364e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f322365f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f322366g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f322367h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(int i16, c0 c0Var, String str, String str2, String str3) {
        super(0);
        this.f322363d = i16;
        this.f322364e = c0Var;
        this.f322365f = str;
        this.f322366g = str2;
        this.f322367h = str3;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        MagicSclBrandReporter$PreloadScene magicSclBrandReporter$PreloadScene = this.f322363d == 3 ? MagicSclBrandReporter$PreloadScene.Expose : com.tencent.mm.storage.i1.f183474d ? MagicSclBrandReporter$PreloadScene.InBox : MagicSclBrandReporter$PreloadScene.OutBox;
        c0 c0Var = this.f322364e;
        pk0.f0 f0Var = (pk0.f0) c0Var.A.get("frames");
        if (f0Var != null) {
            String str = this.f322365f;
            String str2 = this.f322367h;
            StringBuilder sb6 = new StringBuilder("preLayout from native ");
            sb6.append(f0Var);
            sb6.append(".id frameSet:");
            sb6.append(str);
            sb6.append(" data:");
            String str3 = this.f322366g;
            sb6.append(str3.length());
            sb6.append(" ext:");
            sb6.append(str2);
            sb6.append(" reportScene:");
            sb6.append(magicSclBrandReporter$PreloadScene);
            m2.j("MicroMsg.MagicEcsTLBaseBiz", sb6.toString(), null);
            c0Var.f322371x.f(f0Var.f327876e, str, str3, magicSclBrandReporter$PreloadScene, str2, z.f322460d);
        }
        return oh5.f0.f319900a;
    }
}
