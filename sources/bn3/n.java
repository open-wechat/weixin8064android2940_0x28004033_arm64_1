package bn3;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.qc;
import rd5.t0;

/* loaded from: classes.dex */
public final class n implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f17137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f17138e;

    public n(o oVar, gj4.j jVar) {
        this.f17137d = oVar;
        this.f17138e = jVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = Boolean.valueOf(intent != null);
        m2.j("MicroMsg.JsApiSend", "ScanJsApi-Call:send requestCode with MMFragmentActivity: %s, resultCode: %s, data != null: %s", objArr);
        if (i16 == (this.f17137d.hashCode() & 65535) && i17 == -1 && intent != null && intent.getIntExtra("sendResult", -1) == 0) {
            ((t0) t0.f344539d).B(new m(this.f17138e));
        }
    }
}
