package jg;

import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.handler.fs.IMBFileSystemInner;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class f implements IMBFileSystemInner {

    /* renamed from: a */
    public final kg.a f279779a;

    /* renamed from: b */
    public final MagicBrush f279780b;

    public f(kg.a fs5, MagicBrush mb6) {
        o.g(fs5, "fs");
        o.g(mb6, "mb");
        this.f279779a = fs5;
        this.f279780b = mb6;
    }

    @Override // com.tencent.magicbrush.handler.fs.IMBFileSystemInner
    public void readDataFromURL(String path) {
        o.g(path, "path");
        this.f279779a.a(path, new e(this, path));
    }

    @Override // com.tencent.magicbrush.handler.fs.IMBFileSystemInner
    public byte[] readDataFromURLSync(String path) {
        o.g(path, "path");
        return this.f279779a.readDataFromURLSync(path);
    }
}
