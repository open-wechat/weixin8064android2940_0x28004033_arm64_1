package xb3;

import com.tencent.mm.protobuf.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.kc;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0004\u00a8\u0006\u0005"}, d2 = {"Lxb3/b;", "Lcom/tencent/mm/protobuf/f;", "Request", "Response", "", "plugin-newlife_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public abstract class b<Request extends com.tencent.mm.protobuf.f, Response extends com.tencent.mm.protobuf.f> {

    /* renamed from: a, reason: collision with root package name */
    public final long f422209a;

    /* renamed from: b, reason: collision with root package name */
    public Class f422210b;

    public b(String cmdId) {
        o.g(cmdId, "cmdId");
        this.f422209a = kc.c();
    }

    public abstract h a(com.tencent.mm.protobuf.f fVar);
}
