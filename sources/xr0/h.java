package xr0;

import di5.l;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.b0;
import ph5.n0;
import wr0.n;
import wr0.p;
import wr0.v;

/* loaded from: classes6.dex */
public final class h extends v {

    /* renamed from: c */
    public final byte[] f427215c;

    /* renamed from: d */
    public final f f427216d;

    /* renamed from: e */
    public final p f427217e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String imagePath, byte[] bArr, f aiScene) {
        super(b0.c(imagePath));
        o.g(imagePath, "imagePath");
        o.g(aiScene, "aiScene");
        this.f427215c = bArr;
        this.f427216d = aiScene;
        this.f427217e = p.f416760d;
    }

    @Override // wr0.v
    public n a(List imageUrls, l rawCompletionCallback) {
        o.g(imageUrls, "imageUrls");
        o.g(rawCompletionCallback, "rawCompletionCallback");
        return new e(imageUrls, this.f427215c, this.f427216d.f427212d, null, rawCompletionCallback, null);
    }

    @Override // wr0.v
    public p d() {
        return this.f427217e;
    }

    @Override // wr0.v
    public Object e(String taskId, List generatedImagePath) {
        o.g(taskId, "taskId");
        o.g(generatedImagePath, "generatedImagePath");
        return new g(taskId, (String) n0.V(generatedImagePath));
    }
}
