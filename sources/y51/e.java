package y51;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class e implements ue.k {
    public e(i iVar) {
    }

    @Override // ue.k
    public void onResult(int i16, Intent intent) {
        i iVar = i.f430018l;
        iVar.getClass();
        m2.j("MicroMsg.HCEActivityMgr", "back from REQUEST_JUMP_NFC_SETTING", null);
        iVar.f430021c = true;
    }
}
