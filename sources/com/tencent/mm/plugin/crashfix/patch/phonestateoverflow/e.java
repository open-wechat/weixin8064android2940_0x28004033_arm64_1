package com.tencent.mm.plugin.crashfix.patch.phonestateoverflow;

import android.os.Handler;
import android.os.Looper;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.sdk.platformtools.a3;
import dq1.f;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class e implements f {

    /* renamed from: a */
    public final List f91260a = new ArrayList();

    /* renamed from: b */
    public final List f91261b = new ArrayList();

    /* renamed from: c */
    public final Handler f91262c = new Handler(Looper.getMainLooper());

    @Override // dq1.f
    public boolean a(int i16) {
        if (i16 < 30 || (i16 >= 31 && a3.f181960a.getApplicationInfo().targetSdkVersion >= 31)) {
            return false;
        }
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_r_phonestate_overflow_v2, 1) == 1;
    }

    @Override // dq1.f
    public boolean b() {
        new PhoneStateOverflow$1(this, b0.f50648d).alive();
        return true;
    }
}
