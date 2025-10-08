package com.tencent.mm.plugin.mmsight.ui;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes13.dex */
public class e2 {

    /* renamed from: a */
    public e4 f140516a;

    /* renamed from: b */
    public final float f140517b;

    /* renamed from: c */
    public final float f140518c;

    /* renamed from: d */
    public long f140519d;

    /* renamed from: e */
    public float f140520e;

    /* renamed from: f */
    public final int f140521f;

    /* renamed from: g */
    public boolean f140522g;

    /* renamed from: h */
    public d2 f140523h;

    public e2(float f16, float f17, int i16) {
        this.f140516a = null;
        this.f140517b = f16;
        this.f140518c = f17;
        this.f140521f = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProgressHandlerAnimator", "create ProgressHandlerAnimator, start: %s, end: %s, duration: %s, updateStep: %s", Float.valueOf(f16), Float.valueOf(f17), Integer.valueOf(i16), Float.valueOf((100.0f / i16) * 20.0f));
        this.f140522g = false;
        this.f140519d = 0L;
        this.f140516a = new e4(Looper.getMainLooper(), (d4) new c2(this), true);
    }
}
