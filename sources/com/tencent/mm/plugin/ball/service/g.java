package com.tencent.mm.plugin.ball.service;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.vfs.w6;
import java.io.IOException;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a */
    public static final g f87734a = new g();

    /* renamed from: b */
    public static final oh5.g f87735b;

    /* renamed from: c */
    public static final oh5.g f87736c;

    static {
        oh5.g gVarA = oh5.h.a(e.f87728d);
        f87735b = gVarA;
        f87736c = oh5.h.a(f.f87732d);
        if (w6.k((String) ((oh5.n) gVarA).getValue())) {
            return;
        }
        w6.v((String) ((oh5.n) gVarA).getValue());
    }

    public final String a(String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append((String) ((oh5.n) f87735b).getValue());
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        sb6.append(com.tencent.mm.sdk.platformtools.z2.b(str.getBytes()));
        return sb6.toString();
    }

    public final String b(BallInfo ballInfo) {
        return ((String) ((oh5.n) f87736c).getValue()) + com.tencent.mm.sdk.platformtools.z2.a(ballInfo.e());
    }

    public final void c(Bitmap bitmap, String str) {
        if (bitmap != null) {
            if (w6.k(str)) {
                w6.h(str);
            }
            try {
                com.tencent.mm.sdk.platformtools.x.z0(bitmap, 70, Bitmap.CompressFormat.JPEG, str, false);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FloatBallImageStorage", e16, "", new Object[0]);
            }
        }
    }
}
