package jl;

import ah0.v;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.r4;
import oh5.n;
import ug0.o;

/* loaded from: classes7.dex */
public final class j extends ug0.g {

    /* renamed from: g */
    public static final g f280842g = new g(null);

    /* renamed from: f */
    public final oh5.g f280843f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f280843f = oh5.h.a(i.f280841d);
    }

    @Override // ug0.g
    public void E3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        v.N("Update_AppMsgAsyncSendFSC", new h(this));
    }

    public final r4 I3() {
        return (r4) ((n) this.f280843f).getValue();
    }
}
