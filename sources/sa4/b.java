package sa4;

import android.media.AudioAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import eo.h;
import h7.f;
import iw1.d0;
import iw1.e0;
import java.io.File;
import kotlin.jvm.internal.o;
import oy1.e;
import ua4.c;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public c7.a f354271a;

    /* renamed from: b, reason: collision with root package name */
    public Vibrator f354272b;

    /* renamed from: c, reason: collision with root package name */
    public int f354273c;

    public final void a(lm3.a vibrateInfo, ta4.a aVar) {
        boolean zNa;
        o.g(vibrateInfo, "vibrateInfo");
        if (!h.c(26) || vibrateInfo.f298766a == null || vibrateInfo.f298767b == null) {
            return;
        }
        if (c.a()) {
            zNa = false;
        } else {
            zNa = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_ringtone_voip_can_vibrate, true);
        }
        if (zNa) {
            c7.a aVar2 = null;
            m2.j("MircoMsg.VibrateServiceHelper", "init vibrate service use aac haptic" + hashCode(), null);
            c7.a aVarB = c7.a.b(a3.f181960a);
            if (aVarB != null) {
                String str = vibrateInfo.f298766a;
                String str2 = vibrateInfo.f298767b;
                if (str != null && str2 != null) {
                    f fVar = aVarB.f19824b;
                    if (aVar == null) {
                        File file = new File(c.e(str, str2, true));
                        if (fVar != null) {
                            fVar.c(file, 255, 50, null);
                        }
                    } else {
                        File file2 = new File(c.e(str, str2, true));
                        a aVar3 = new a(aVar);
                        if (fVar != null) {
                            fVar.c(file2, 255, 50, aVar3);
                        }
                    }
                }
                aVar2 = aVarB;
            }
            this.f354271a = aVar2;
        }
    }

    public final void b() {
        if (!h.c(26) || this.f354271a == null) {
            m2.j("MircoMsg.VibrateServiceHelper", "start vibrate service use default", null);
            Object systemService = a3.f181960a.getSystemService("vibrator");
            o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            this.f354272b = (Vibrator) systemService;
            if (!h.c(26)) {
                Vibrator vibrator = this.f354272b;
                if (vibrator != null) {
                    vibrator.vibrate(new long[]{1000, 1000, 1000, 1000}, 0);
                    return;
                }
                return;
            }
            AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(6).build();
            Vibrator vibrator2 = this.f354272b;
            if (vibrator2 != null) {
                vibrator2.vibrate(VibrationEffect.createWaveform(new long[]{1000, 1000, 1000, 1000}, 0), audioAttributesBuild);
                return;
            }
            return;
        }
        m2.j("MircoMsg.VibrateServiceHelper", "start vibrate service use aac haptic " + this.f354271a, null);
        try {
            c7.a aVar = this.f354271a;
            if (aVar != null) {
                f fVar = aVar.f19824b;
                m2.j("MircoMsg.VibrateServiceHelper", "do vibrate use aac haptic  " + this.f354271a, null);
                if (fVar != null) {
                    fVar.prepare();
                }
                if (fVar != null) {
                    fVar.a(true);
                }
                if (fVar == null) {
                    return;
                }
                fVar.start();
            }
        } catch (Exception unused) {
            m2.e("MircoMsg.VibrateServiceHelper", "error on haptic vibrate ", null);
        }
    }

    public final void c() {
        m2.j("MircoMsg.VibrateServiceHelper", "do stop vibrate service", null);
        c7.a aVar = this.f354271a;
        if (aVar != null) {
            m2.j("MircoMsg.VibrateServiceHelper", "do stop vibrate service " + aVar, null);
            f fVar = aVar.f19824b;
            if (fVar != null) {
                fVar.pause();
            }
            if (fVar != null) {
                fVar.b();
            }
            if (fVar != null) {
                fVar.release();
            }
        }
        Vibrator vibrator = this.f354272b;
        if (vibrator != null) {
            vibrator.cancel();
        }
    }
}
