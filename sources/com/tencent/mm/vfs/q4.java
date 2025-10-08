package com.tencent.mm.vfs;

import android.os.CancellationSignal;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class q4 extends m0 {

    /* renamed from: e */
    public final q2 f199821e;

    /* renamed from: f */
    public final List f199822f;

    /* renamed from: g */
    public final /* synthetic */ QQMusicCacheCleanupFileSystem f199823g;

    public q4(QQMusicCacheCleanupFileSystem qQMusicCacheCleanupFileSystem, q2 q2Var) {
        this.f199823g = qQMusicCacheCleanupFileSystem;
        this.f199821e = q2Var;
        this.f199822f = Collections.singletonList(q2Var);
    }

    @Override // com.tencent.mm.vfs.m0
    public List H() {
        return this.f199822f;
    }

    @Override // com.tencent.mm.vfs.m0
    public q2 I(String str, int i16) {
        return this.f199821e;
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public void r(CancellationSignal cancellationSignal) throws IOException {
        long jR = e8.r("qq-music-cache-clean");
        if (jR < 1209600000) {
            com.tencent.mm.sdk.platformtools.m2.j("VFS.QQMusicCacheCleanupFileSystem", "Image cleanup interval not match, skip cleanup. %d / %d", Long.valueOf(jR), 1209600000L);
        } else {
            Iterable<x1> list = list("");
            if (list == null) {
                list = Collections.emptyList();
            }
            Pattern patternCompile = Pattern.compile("mediaHttpCommonPlayer[0-9]+tmp");
            int i16 = 0;
            long j16 = 0;
            long j17 = 0;
            int i17 = 0;
            for (x1 x1Var : list) {
                if (!x1Var.f199922f) {
                    boolean zMatches = patternCompile.matcher(x1Var.f199918b).matches();
                    long j18 = x1Var.f199920d;
                    if (zMatches) {
                        x1Var.a();
                        i16++;
                        j16 += j18;
                    } else {
                        i17++;
                        j17 += j18;
                    }
                    cancellationSignal.throwIfCanceled();
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("VFS.QQMusicCacheCleanupFileSystem", " > deletedFiles: %d, deletedSize: %d\n > keptFiles: %d, keptSize: %d", Integer.valueOf(i16), Long.valueOf(j16), Integer.valueOf(i17), Long.valueOf(j17));
            G(2, "deletedFiles", Integer.valueOf(i16), "deletedSize", Long.valueOf(j16), "keptFiles", Integer.valueOf(i17), "keptSize", Long.valueOf(j17));
            e8.s("qq-music-cache-clean");
        }
        cancellationSignal.throwIfCanceled();
        super.r(cancellationSignal);
    }

    @Override // com.tencent.mm.vfs.a
    public String toString() {
        return "qqMusicCacheGC <- " + this.f199821e;
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199823g;
    }
}
