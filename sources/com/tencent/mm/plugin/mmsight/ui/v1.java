package com.tencent.mm.plugin.mmsight.ui;

import android.os.Looper;
import com.tencent.mm.plugin.mmsight.segment.RecyclerThumbSeekBar;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class v1 implements com.tencent.mm.plugin.mmsight.segment.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a2 f140637a;

    public v1(a2 a2Var) {
        this.f140637a = a2Var;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.g
    public void a(boolean z16) {
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSightVideoEditor", "Not Supported init SegmentSeekBar failed.", null);
            x3.h(new u1(this));
            return;
        }
        a2 a2Var = this.f140637a;
        RecyclerThumbSeekBar recyclerThumbSeekBar = a2Var.f140468a;
        if (recyclerThumbSeekBar != null) {
            a2Var.f140470c = recyclerThumbSeekBar.getDurationMs();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightVideoEditor", "thumbSeekBar onPrepared success %d", Integer.valueOf(a2Var.f140470c));
            try {
                if (a2Var.f140475h != null) {
                    a2Var.f140471d = Math.round(a2Var.f140470c * a2Var.f140468a.c());
                    a2Var.f140472e = Math.round(a2Var.f140470c * a2Var.f140468a.b());
                    if (a2Var.f140472e <= 0) {
                        int i16 = a2Var.f140470c;
                        int i17 = a2Var.f140486s.f66757h;
                        if (i16 <= (i17 * 1000) + 500) {
                            a2Var.f140472e = i16;
                        } else {
                            a2Var.f140472e = i17 * 1000;
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightVideoEditor", "thumbSeekBar onPrepared, start: %s, end: %s, duration: %s", Integer.valueOf(a2Var.f140471d), Integer.valueOf(a2Var.f140472e), Integer.valueOf(a2Var.f140470c));
                }
                a2Var.getClass();
                e4 e4Var = new e4(Looper.getMainLooper(), (d4) new y1(a2Var), true);
                a2Var.f140474g = e4Var;
                e4Var.c(20L, 20L);
            } catch (Exception unused) {
            }
        }
    }
}
