package com.tencent.mm.plugin.appbrand.video.player.thumb;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q7;

/* loaded from: classes9.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String f85610a;

    static {
        String str = q7.b("finder") + '/';
        m2.j("MMPMediaFileCachePathRouter", "FINDER_DATA_ROOT=" + str, null);
        m2.j("MMPMediaFileCachePathRouter", "FINDER_LIVE_ROOT=" + (q7.b("live") + '/'), null);
        m2.j("MMPMediaFileCachePathRouter", "FINDER_POSTING_ROOT=" + (q7.b("finderposting") + '/'), null);
        String str2 = str + "video/";
        m2.j("MMPMediaFileCachePathRouter", "FINDER_VIDEO_DIR=" + str2, null);
        f85610a = str2;
    }
}
