package st1;

import com.tencent.mm.vfs.w6;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class b extends a {

    /* renamed from: e, reason: collision with root package name */
    public final String f358856e;

    /* renamed from: f, reason: collision with root package name */
    public final String f358857f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String inputPath, String outputPath) {
        super(inputPath, outputPath);
        o.g(inputPath, "inputPath");
        o.g(outputPath, "outputPath");
        this.f358856e = inputPath;
        this.f358857f = outputPath;
    }

    @Override // st1.a
    public Object b(Continuation continuation) {
        String str = this.f358857f;
        if (w6.k(str)) {
            w6.h(str);
        }
        w6.c(this.f358856e, str);
        return Boolean.TRUE;
    }
}
