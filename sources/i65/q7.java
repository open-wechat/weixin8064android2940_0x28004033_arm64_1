package i65;

import com.tencent.mm.vfs.FileSystem;
import com.tencent.mm.vfs.RecordAndExtraGCFileSystem;

/* loaded from: classes5.dex */
public final class q7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final q7 f267563d = new q7();

    public q7() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FileSystem it = (FileSystem) obj;
        kotlin.jvm.internal.o.g(it, "it");
        RecordAndExtraGCFileSystem recordAndExtraGCFileSystem = new RecordAndExtraGCFileSystem(it);
        recordAndExtraGCFileSystem.a("record", new com.tencent.mm.vfs.y4());
        return recordAndExtraGCFileSystem;
    }
}
