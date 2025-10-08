package com.tencent.mm.plugin.game.commlib.util;

import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f130995a;

    /* renamed from: b, reason: collision with root package name */
    public static b f130996b;

    public static boolean a() {
        PowerManager powerManager = (PowerManager) a3.f181960a.getSystemService("power");
        if (powerManager != null) {
            return powerManager.isPowerSaveMode();
        }
        return false;
    }
}
