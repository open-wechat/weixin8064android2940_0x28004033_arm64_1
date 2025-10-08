package i65;

import com.tencent.mm.vfs.FileSystem;
import com.tencent.mm.vfs.VoiceGCFileSystem;

/* loaded from: classes5.dex */
public final class m7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final m7 f267523d = new m7();

    public m7() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FileSystem it = (FileSystem) obj;
        kotlin.jvm.internal.o.g(it, "it");
        VoiceGCFileSystem voiceGCFileSystem = new VoiceGCFileSystem(it);
        voiceGCFileSystem.a("voice", new com.tencent.mm.vfs.j8());
        return voiceGCFileSystem;
    }
}
