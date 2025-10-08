package om0;

import android.media.MediaFormat;
import android.os.SystemClock;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r0 f320837d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(r0 r0Var) {
        super(0);
        this.f320837d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("runAudioMix, mixType:");
        r0 r0Var = this.f320837d;
        int i16 = r0Var.f320770c;
        sb6.append(i16);
        String string = sb6.toString();
        String str = r0Var.f320795t;
        m2.j(str, string, null);
        km0.a aVar = r0Var.f320765J;
        if (aVar != null) {
            aVar.f();
        }
        if (i16 == 1) {
            b1.d(r0Var.H, r0Var.f320765J, 0L, 0L, 6, null);
            r0Var.g(false);
        } else if (ph5.c0.i(2, 3).contains(Integer.valueOf(i16))) {
            try {
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                gm0.d0 d0Var = new gm0.d0(i16, r0Var.f320782i, r0Var.f320784j, new o0(r0Var));
                r0Var.E = d0Var;
                km0.a aVar2 = r0Var.f320765J;
                km0.a aVar3 = r0Var.I;
                b1 b1Var = r0Var.H;
                d0Var.j(aVar2, aVar3, b1Var.f320679a, b1Var.f320680b);
                km0.a aVar4 = r0Var.I;
                MediaFormat mediaFormat = aVar4 != null ? aVar4.f291471f : null;
                kotlin.jvm.internal.o.d(mediaFormat);
                if (!mediaFormat.containsKey(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE)) {
                    mediaFormat.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, r0Var.f320780h);
                }
                mediaFormat.setInteger("channel-count", r0Var.f320784j);
                gm0.d0 d0Var2 = r0Var.E;
                if (d0Var2 != null) {
                    d0Var2.k(mediaFormat);
                }
                gm0.d0 d0Var3 = r0Var.E;
                if (d0Var3 != null) {
                    d0Var3.m(new p0(r0Var, jElapsedRealtime));
                }
            } catch (Exception e16) {
                m2.n(str, e16, "mix audio error: " + e16.getMessage(), new Object[0]);
                r0Var.g(false);
            }
        } else if (i16 == 0) {
            r0Var.g(false);
        }
        return oh5.f0.f319900a;
    }
}
