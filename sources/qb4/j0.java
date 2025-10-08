package qb4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;

/* loaded from: classes10.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335310d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout) {
        super(0);
        this.f335310d = multiVideoFullScreenPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        co.a.makeText(this.f335310d.getContext(), R.string.k6v, 0).show();
        return oh5.f0.f319900a;
    }
}
