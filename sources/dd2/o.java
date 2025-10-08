package dd2;

import gl.m4;

/* loaded from: classes7.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f210259d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str) {
        super(1);
        this.f210259d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(kotlin.jvm.internal.o.b(((m4) obj).field_hostRoomId, this.f210259d));
    }
}
