package com.tencent.mm.vfs;

import com.tencent.stubs.logger.Log;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes10.dex */
public abstract class e4 implements Iterable, j65.j, j65.k {

    /* renamed from: d, reason: collision with root package name */
    public DirectoryStream f199592d;

    /* renamed from: e, reason: collision with root package name */
    public final Path f199593e;

    /* renamed from: f, reason: collision with root package name */
    public final h4 f199594f;

    public e4(Path path, h4 h4Var) {
        this.f199593e = path;
        this.f199594f = h4Var;
    }

    @Override // j65.k
    public void e() {
        e8.c(this.f199592d);
        this.f199592d = null;
    }

    public void finalize() {
        e();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Path path = this.f199593e;
        e8.c(this.f199592d);
        try {
            this.f199592d = Files.newDirectoryStream(path);
            return new d4(this);
        } catch (Exception e16) {
            Log.w("VFS.NativeFileSystem", e16, "Cannot list directory '" + path + "'");
            this.f199592d = null;
            return Collections.emptyIterator();
        }
    }
}
