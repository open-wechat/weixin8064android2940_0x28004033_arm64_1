package x2;

import android.os.Build;
import android.text.StaticLayout;

/* loaded from: classes12.dex */
public final class l implements p {
    @Override // x2.p
    public StaticLayout a(q params) {
        kotlin.jvm.internal.o.g(params, "params");
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(params.f419490a, params.f419491b, params.f419492c, params.f419493d, params.f419494e);
        builderObtain.setTextDirection(params.f419495f);
        builderObtain.setAlignment(params.f419496g);
        builderObtain.setMaxLines(params.f419497h);
        builderObtain.setEllipsize(params.f419498i);
        builderObtain.setEllipsizedWidth(params.f419499j);
        builderObtain.setLineSpacing(params.f419501l, params.f419500k);
        builderObtain.setIncludePad(params.f419503n);
        builderObtain.setBreakStrategy(params.f419505p);
        builderObtain.setHyphenationFrequency(params.f419506q);
        builderObtain.setIndents(params.f419507r, params.f419508s);
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 26) {
            m.f419487a.a(builderObtain, params.f419502m);
        }
        if (i16 >= 28) {
            n.f419488a.a(builderObtain, params.f419504o);
        }
        StaticLayout staticLayoutBuild = builderObtain.build();
        kotlin.jvm.internal.o.f(staticLayoutBuild, "obtain(params.text, para\u2026  }\n            }.build()");
        return staticLayoutBuild;
    }
}
