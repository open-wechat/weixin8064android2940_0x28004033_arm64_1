package gw0;

import com.google.android.gms.common.util.GmsVersion;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import vn.v1;

/* loaded from: classes13.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f256559d;

    public n(p pVar) {
        this.f256559d = pVar;
    }

    public void a() {
        int i16;
        p pVar = this.f256559d;
        m2.j("MicroMsg.SceneVoiceAddr", "initDeviceInLock", null);
        try {
            z7 z7VarA = z7.a(p.a(pVar));
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (z2VarO.a()) {
                z2VarO.f199952a.e(z2VarO.f199953b);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.SceneVoiceAddr", "delete file failed, " + p.a(pVar), e16);
        }
        pVar.f256570n = new wk.w(pVar.f256568i ? 8000 : 16000, 1, 3);
        wk.w wVar = pVar.f256570n;
        wVar.f392685m = -19;
        wVar.i(false);
        if (!pVar.f256568i) {
            pVar.f256571o = new bl.g();
            if (!pVar.f256571o.b(p.a(pVar))) {
                m2.e("MicroMsg.SceneVoiceAddr", "init speex writer failed", null);
                pVar.f256571o.d();
                pVar.f256571o = null;
            }
        }
        if (pVar.f256568i || (i16 = v1.f384945m.f384863i) <= 0) {
            pVar.f256570n.h(5, false);
        } else {
            pVar.f256570n.h(i16, true);
        }
        pVar.f256570n.j(false);
        pVar.f256572p = new com.tencent.qqpinyin.voicerecoapi.d(pVar.f256567h, GmsVersion.VERSION_LONGHORN);
        int iB = pVar.f256572p.b();
        if (iB != 0) {
            m2.e("MicroMsg.SceneVoiceAddr", "init VoiceDetectAPI failed :" + iB, null);
            pVar.c();
            return;
        }
        wk.w wVar2 = pVar.f256570n;
        wVar2.f392697y = pVar.f256574r;
        if (wVar2.k()) {
            return;
        }
        m2.e("MicroMsg.SceneVoiceAddr", "start record failed", null);
        pVar.c();
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f256559d) {
            a();
        }
    }
}
