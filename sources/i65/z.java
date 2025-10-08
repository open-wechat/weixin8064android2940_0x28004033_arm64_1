package i65;

import com.tencent.mm.vfs.CleanExpireFileSystem;
import com.tencent.mm.vfs.FileSystem;

/* loaded from: classes5.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.vfs.f6 f267636d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(com.tencent.mm.vfs.f6 f6Var) {
        super(1);
        this.f267636d = f6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FileSystem it = (FileSystem) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f267636d.getClass();
        return new CleanExpireFileSystem(it, 7 * 86400000, true);
    }
}
