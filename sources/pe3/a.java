package pe3;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a implements t6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f326756a;

    public a(long j16) {
        this.f326756a = j16;
    }

    @Override // com.tencent.mm.vfs.t6
    public final boolean accept(r6 f16) {
        o.g(f16, "f");
        return this.f326756a - f16.y() > b.f326757a;
    }
}
