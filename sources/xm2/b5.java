package xm2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderRecordPluginLayout;

/* loaded from: classes13.dex */
public final class b5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xi3.b f424829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderRecordPluginLayout f424830e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(xi3.b bVar, FinderRecordPluginLayout finderRecordPluginLayout) {
        super(0);
        this.f424829d = bVar;
        this.f424830e = finderRecordPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        wm4.k4 k4Var = this.f424829d.f424026v;
        if (kotlin.jvm.internal.o.b(k4Var != null ? Boolean.valueOf(k4Var.f393838w) : null, Boolean.FALSE)) {
            co.a.makeText(this.f424830e.f122850h.getContext(), R.string.hu9, 0).show();
        }
        return oh5.f0.f319900a;
    }
}
