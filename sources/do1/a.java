package do1;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.v9;
import ln.j;

/* loaded from: classes13.dex */
public class a implements v9 {

    /* renamed from: d */
    public final /* synthetic */ j f215163d;

    public a(d dVar, j jVar) {
        this.f215163d = jVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.ChooseMsgFileService", "requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        go1.d.b(i16, i17, intent, this.f215163d);
    }
}
