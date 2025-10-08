package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ MultiVideoPluginLayout f335276d;

    /* renamed from: e */
    public final /* synthetic */ di5.q f335277e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(MultiVideoPluginLayout multiVideoPluginLayout, di5.q qVar) {
        super(2);
        this.f335276d = multiVideoPluginLayout;
        this.f335277e = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str = (String) obj2;
        if (((Boolean) obj).booleanValue()) {
            m2.j("MicroMsg.MultiVideoPluginLayout", "download music success, " + str, null);
            int i16 = MultiVideoPluginLayout.F1;
            this.f335276d.y(str, this.f335277e);
        } else {
            m2.e("MicroMsg.MultiVideoPluginLayout", "download music failed", null);
        }
        return oh5.f0.f319900a;
    }
}
