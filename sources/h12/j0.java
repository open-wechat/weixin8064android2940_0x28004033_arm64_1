package h12;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.type.ViewType;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public final class j0 extends i12.b implements o2 {

    /* renamed from: e, reason: collision with root package name */
    public static final u f258004e = new u(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        Context context = a3.f181960a;
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.dz5);
        configHelperRoot.view(R.id.dzo).clickAs(R.id.a_4).disableChildren().desc(new v(context));
        configHelperRoot.view(R.id.a8p).disable();
        root(R.id.lkf).view(R.id.lkg).desc(b0.f257977d);
        root(R.id.gbz).view(R.id.a_x).desc(c0.f257981d);
        root(R.id.gbz).view(R.id.msw).desc(d0.f257985d);
        root(R.id.gbz).view(R.id.c79).desc(e0.f257989d);
        root(R.id.gbz).view(R.id.f43303ng5).desc(f0.f257992d);
        root(R.id.chy).view(R.id.f43463o45).desc(g0.f257995d);
        root(R.id.ggw).view(R.id.iqi).desc(R.string.egx);
        root(R.id.efq).view(R.id.efy).desc(h0.f257997d);
        root(R.id.efq).view(R.id.efv).desc(i0.f258000d);
        root(R.id.efq).view(R.id.f41063rl5).desc(w.f258036d);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(((Boolean) a20.f118939a.W().p()).booleanValue() ? R.layout.f43949bl0 : R.layout.f43948r);
        configHelperRoot2.disable(R.id.ggw);
        configHelperRoot2.view(R.id.iqp).desc(new x(context));
        configHelperRoot2.view(R.id.f42655kx4).desc(R.string.guf).type(ViewType.Button).expand(is4.a.c(context, is4.a.f(context, R.dimen.f36490c9)), is4.a.c(context, is4.a.f(context, R.dimen.f36550dv)), is4.a.c(context, is4.a.f(context, R.dimen.f36550dv)), is4.a.c(context, is4.a.f(context, R.dimen.f36550dv)));
        configHelperRoot2.view(R.id.g4n).expand(0, is4.a.c(context, is4.a.f(context, R.dimen.f36464bn)), is4.a.c(context, is4.a.f(context, R.dimen.f36506cn)), is4.a.c(context, is4.a.f(context, R.dimen.f36464bn)));
        root(R.id.jdk).view(R.id.g99).desc(R.string.mgh);
        root(R.id.ehc).view(R.id.ehd).desc(new y(context));
        root(R.id.g4q).view(R.id.e_x).desc(new z(context));
        root(R.id.g4q).view(R.id.g4v).desc(new a0(context));
    }
}
