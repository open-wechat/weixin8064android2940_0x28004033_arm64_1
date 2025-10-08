package com.tencent.mm.vfs;

import com.tencent.wcdb.core.Database;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class c5 {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f199556a;

    /* renamed from: b, reason: collision with root package name */
    public final FileLock f199557b;

    /* renamed from: c, reason: collision with root package name */
    public int f199558c;

    public c5(RandomAccessFile randomAccessFile, boolean z16) {
        this.f199558c = z16 ? -1 : 1;
        this.f199557b = randomAccessFile.getChannel().lock(0L, Database.DictDefaultMatchValue, !z16);
    }
}
