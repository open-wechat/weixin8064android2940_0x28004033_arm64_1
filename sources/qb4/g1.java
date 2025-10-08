package qb4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;

/* loaded from: classes10.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiVideoPluginLayout f335286d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(MultiVideoPluginLayout multiVideoPluginLayout) {
        super(0);
        this.f335286d = multiVideoPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        co.a.makeText(this.f335286d.getContext(), R.string.k6v, 0).show();
        return oh5.f0.f319900a;
    }
}
