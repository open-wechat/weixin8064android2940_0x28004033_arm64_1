package com.tencent.mm.plugin.appbrand.appstorage;

import android.system.ErrnoException;
import android.system.Os;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public abstract class h1 {
    public static Pair a(String str, String str2) {
        try {
            boolean z16 = x8.f182599a;
            System.currentTimeMillis();
            Os.rename(w6.i(str, true), w6.i(str2, true));
            System.currentTimeMillis();
            return Pair.create(Boolean.TRUE, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.FileMove", "move, os rename exp = %s", c4.c(e16));
            ErrnoException errnoException = e16 instanceof ErrnoException ? (ErrnoException) e16 : null;
            boolean zY = w6.y(str, str2, true);
            if (!zY) {
                zY = l1.a(w6.i(str, true), w6.i(str2, true), true);
            }
            return Pair.create(Boolean.valueOf(zY), errnoException);
        }
    }
}
