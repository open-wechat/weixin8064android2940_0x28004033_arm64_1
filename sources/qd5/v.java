package qd5;

import android.os.Handler;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes15.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f335794d;

    public v(x xVar) {
        this.f335794d = xVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        nd5.d dVar = this.f335794d.f335798c.f335804h;
        if (dVar != null) {
            g14.g gVar = (g14.g) dVar;
            gVar.getClass();
            m2.s("MicroMsg.SoterControllerFingerprint", "hy: mp user trying failed", null);
            g14.m mVar = gVar.f235118a;
            if (mVar.f235134a.f266240e.booleanValue()) {
                i14.d0 d0Var = mVar.f235135b;
                d0Var.f266243a = CodecError.RELEASEOUTPUTBUFFER_ILLEGAL;
                Handler handler = mVar.f235137d;
                if (handler != null) {
                    handler.obtainMessage(7, d0Var).sendToTarget();
                    return;
                } else {
                    m2.e("MicroMsg.SoterMpBaseController", "hy: handler not bind", null);
                    return;
                }
            }
            String string = a3.f181960a.getString(R.string.jis);
            if (!mVar.f235134a.f266239d.booleanValue()) {
                if (mVar.f235130o == null) {
                    mVar.f235130o = g14.m.i(mVar.f235128m.getContext(), -1L);
                }
                if (mVar.f235131p == null) {
                    mVar.f235131p = g14.m.i(mVar.f235128m.getContext(), -1L);
                }
                mVar.f235130o.setAnimationListener(new g14.k(mVar, string));
                mVar.f235129n.startAnimation(mVar.f235130o);
                mVar.f235128m.startAnimation(mVar.f235131p);
            }
            mVar.f235132q.postDelayed(new g14.f(gVar), 500L);
        }
    }
}
