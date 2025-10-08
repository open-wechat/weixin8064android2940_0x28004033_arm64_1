package lz1;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import vn.v1;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final Runnable f301473d;

    /* renamed from: e */
    public final /* synthetic */ f f301474e;

    public d(f fVar, Runnable runnable, a aVar) {
        this.f301474e = fVar;
        this.f301473d = null;
        this.f301473d = runnable;
    }

    public void a() {
        m2.j("MicroMsg.FaceVoiceRecordLogic", "hy: initDeviceInLock", null);
        String str = f.f301475l + SystemClock.elapsedRealtime() + ".spx";
        f fVar = this.f301474e;
        fVar.f301478c = str;
        m2.j("MicroMsg.FaceVoiceRecordLogic", "generateVoiceFilePath: %s", str);
        try {
            w6.h(fVar.f301478c);
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceVoiceRecordLogic", e16, "hy: delete file failed", new Object[0]);
        }
        fVar.f301479d = new wk.w(16000, 1, 3);
        wk.w wVar = fVar.f301479d;
        wVar.f392685m = -19;
        wVar.i(false);
        fVar.f301480e = new bl.g();
        if (!fVar.f301480e.b(fVar.f301478c)) {
            m2.e("MicroMsg.FaceVoiceRecordLogic", "hy: init speex writer failed", null);
            fVar.f301480e.d();
            fVar.f301480e = null;
            e eVar = fVar.f301476a;
            if (eVar != null) {
                ((v) eVar).a(5);
                return;
            }
            return;
        }
        int i16 = v1.f384945m.f384863i;
        if (i16 > 0) {
            fVar.f301479d.h(i16, true);
        } else {
            fVar.f301479d.h(5, false);
        }
        fVar.f301479d.g(50);
        fVar.f301479d.j(false);
        try {
            SharedPreferences sharedPreferences = hw0.d.f265378n;
            fVar.f301481f = new hw0.d(5000, 16000, sharedPreferences.getInt("sil_time", 200), sharedPreferences.getFloat("s_n_ration", 2.5f), sharedPreferences.getInt("s_window", 50), sharedPreferences.getInt("s_length", 35), sharedPreferences.getInt("s_delay_time", 20), 4000, false, false);
            fVar.f301481f.f265390l = fVar.f301486k;
        } catch (Throwable th6) {
            m2.e("MicroMsg.FaceVoiceRecordLogic", "hy: init VoiceDetectAPI failed :" + th6.getMessage(), null);
            e eVar2 = fVar.f301476a;
            if (eVar2 != null) {
                ((v) eVar2).a(6);
            }
        }
        fVar.f301479d.f392697y = fVar.f301484i;
        fVar.a(fVar.f301485j);
        if (fVar.f301479d.k()) {
            Runnable runnable = this.f301473d;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        m2.e("MicroMsg.FaceVoiceRecordLogic", "hy: start record failed", null);
        e eVar3 = fVar.f301476a;
        if (eVar3 != null) {
            ((v) eVar3).a(7);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f301474e) {
            if (this.f301474e.f301477b) {
                m2.s("MicroMsg.FaceVoiceRecordLogic", "hy: already called stop. should not start record", null);
            } else {
                a();
            }
        }
    }
}
