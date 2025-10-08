package dw0;

import android.media.MediaRecorder;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class f1 implements wk.d {

    /* renamed from: e, reason: collision with root package name */
    public static int f216606e = 100;

    /* renamed from: a, reason: collision with root package name */
    public final wk.t f216607a;

    /* renamed from: b, reason: collision with root package name */
    public String f216608b = "";

    /* renamed from: c, reason: collision with root package name */
    public com.tencent.mm.modelbase.e1 f216609c = null;

    /* renamed from: d, reason: collision with root package name */
    public int f216610d = 0;

    public f1(sn.c cVar) {
        this.f216607a = new wk.t(cVar);
    }

    @Override // wk.d
    public int a() {
        wk.w wVar;
        sn.c cVar = sn.c.PCM;
        wk.t tVar = this.f216607a;
        sn.c cVar2 = tVar.f392662q;
        if ((cVar2 == cVar || cVar2 == sn.c.SILK) && (wVar = tVar.f392661p) != null) {
            return wVar.D;
        }
        return 1;
    }

    @Override // wk.d
    public void b(com.tencent.mm.modelbase.e1 e1Var) {
        this.f216609c = e1Var;
    }

    @Override // wk.d
    public int d() {
        if (this.f216610d != 1) {
            return 0;
        }
        int iA = this.f216607a.a();
        if (iA > f216606e) {
            f216606e = iA;
        }
        return (iA * 100) / f216606e;
    }

    @Override // wk.d
    public int getStatus() {
        return this.f216610d;
    }

    @Override // wk.d
    public boolean startRecord(String str) {
        MediaRecorder mediaRecorder;
        MediaRecorder mediaRecorder2;
        MediaRecorder mediaRecorder3;
        wk.t tVar = this.f216607a;
        Object[] objArr = new Object[2];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(x8.K0(str) ? 0 : str.length());
        m2.j("VoiceRecorder", "[startRecord] fileName:%s size:%s", objArr);
        eo.j jVar = new eo.j();
        if (!x8.K0(this.f216608b) && this.f216608b.length() > 0) {
            m2.e("VoiceRecorder", "Duplicate Call startRecord , maybe Stop Fail Before", null);
            return false;
        }
        this.f216608b = str;
        try {
            tVar.e(new e1(this));
            sn.c cVar = sn.c.AMR;
            sn.c cVar2 = tVar.f392662q;
            if (cVar2 == cVar && (mediaRecorder3 = tVar.f392660o) != null) {
                mediaRecorder3.setAudioSource(1);
            }
            if (cVar2 == cVar && (mediaRecorder2 = tVar.f392660o) != null) {
                mediaRecorder2.setOutputFormat(3);
            }
            if (cVar2 == cVar && (mediaRecorder = tVar.f392660o) != null) {
                mediaRecorder.setAudioEncoder(1);
            }
            tVar.f(this.f216608b);
            if (cVar2 == cVar) {
                MediaRecorder mediaRecorder4 = tVar.f392660o;
                if (mediaRecorder4 != null) {
                    mediaRecorder4.setMaxDuration(70000);
                }
            } else {
                tVar.f392653h = 70000;
            }
            tVar.c();
            tVar.g();
            jVar.a();
            this.f216610d = 1;
            return true;
        } catch (Exception e16) {
            m2.e("VoiceRecorder", "StartRecord File[" + this.f216608b + "] ErrMsg[" + e16.getMessage() + "]", null);
            this.f216610d = -1;
            return false;
        }
    }

    @Override // wk.d
    public boolean stopRecord() {
        wk.t tVar = this.f216607a;
        if (tVar == null) {
            return true;
        }
        try {
            tVar.h();
            tVar.d();
            this.f216608b = "";
            this.f216610d = 0;
            return true;
        } catch (Exception e16) {
            m2.e("VoiceRecorder", "StopRecord File[" + this.f216608b + "] ErrMsg[" + e16.getMessage() + "]", null);
            this.f216610d = -1;
            return false;
        }
    }
}
