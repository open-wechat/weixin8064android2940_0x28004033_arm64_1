package com.tencent.mm.vfs;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import java.util.Map;

/* loaded from: classes5.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public final int f199876a;

    public u(int i16) {
        this.f199876a = i16;
    }

    public di5.l a() {
        return null;
    }

    public Map b(String name, String dir) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(dir, "dir");
        return ph5.c1.j(new oh5.l(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, name), new oh5.l(SharePatchInfo.OAT_DIR, dir));
    }
}
