package wk;

import android.media.MediaRecorder;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class y0 implements jt.x0 {

    /* renamed from: f */
    public static int f392712f = 100;

    /* renamed from: c */
    public String f392715c = "";

    /* renamed from: d */
    public jt.w0 f392716d = null;

    /* renamed from: e */
    public int f392717e = 0;

    /* renamed from: b */
    public final t f392714b = new t(sn.c.AMR);

    /* renamed from: a */
    public final eo.e f392713a = new eo.e(a3.f181960a);

    public boolean a(String str, int i16) throws IllegalStateException, IllegalArgumentException {
        MediaRecorder mediaRecorder;
        MediaRecorder mediaRecorder2;
        MediaRecorder mediaRecorder3;
        eo.e eVar = this.f392713a;
        t tVar = this.f392714b;
        eo.j jVar = new eo.j();
        if (this.f392715c.length() > 0) {
            m2.e("MicroMsg.SimpleVoiceRecorder", "Duplicate Call startRecord , maybe Stop Fail Before", null);
            return false;
        }
        this.f392715c = str;
        try {
            eVar.b();
            tVar.e(new x0(this));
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
            tVar.f(this.f392715c);
            if (cVar2 == cVar) {
                MediaRecorder mediaRecorder4 = tVar.f392660o;
                if (mediaRecorder4 != null) {
                    mediaRecorder4.setMaxDuration(i16);
                }
            } else {
                tVar.f392653h = i16;
            }
            tVar.c();
            tVar.g();
            jVar.a();
            this.f392717e = 1;
            return true;
        } catch (Exception e16) {
            eVar.a();
            m2.e("MicroMsg.SimpleVoiceRecorder", "StartRecord File[" + this.f392715c + "] ErrMsg[" + e16.getMessage() + "]", null);
            this.f392717e = -1;
            return false;
        }
    }

    public boolean b() {
        this.f392713a.a();
        t tVar = this.f392714b;
        if (tVar == null) {
            return true;
        }
        try {
            tVar.h();
            tVar.d();
            this.f392715c = "";
            this.f392717e = 0;
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.SimpleVoiceRecorder", "StopRecord File[" + this.f392715c + "] ErrMsg[" + e16.getMessage() + "]", null);
            this.f392717e = -1;
            return false;
        }
    }
}
