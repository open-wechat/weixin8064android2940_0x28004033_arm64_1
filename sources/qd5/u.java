package qd5;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f335793d;

    public u(x xVar) {
        this.f335793d = xVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        nd5.d dVar = this.f335793d.f335798c.f335804h;
        if (dVar != null) {
            g14.g gVar = (g14.g) dVar;
            gVar.getClass();
            m2.j("MicroMsg.SoterControllerFingerprint", "hy: mp on authen success", null);
            g14.m mVar = gVar.f235118a;
            mVar.f235125j = false;
            mVar.f235126k = null;
            if (mVar.f235134a.f266239d.booleanValue()) {
                return;
            }
            mVar.f235129n.removeCallbacks(mVar.f235133r);
            mVar.f235128m.setImageResource(R.drawable.c5q);
            TextView textView = mVar.f235129n;
            textView.setTextColor(textView.getResources().getColor(R.color.a83));
            TextView textView2 = mVar.f235129n;
            textView2.setText(textView2.getResources().getString(R.string.jiu));
        }
    }
}
