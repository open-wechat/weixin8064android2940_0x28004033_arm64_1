package m52;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.rc;
import com.tencent.pigeon.live_multiplatform.LiveSelectNoticeAction;
import di5.p;
import wq4.rv1;

/* loaded from: classes.dex */
public final class d implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f302683a;

    public d(p pVar) {
        this.f302683a = pVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        p pVar = this.f302683a;
        if (i16 != -1) {
            pVar.invoke(LiveSelectNoticeAction.NONE, null);
            return;
        }
        byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("KEY_FINDER_LIVE_NOTICE_INFO") : null;
        if (byteArrayExtra == null) {
            pVar.invoke(LiveSelectNoticeAction.NONE, null);
            return;
        }
        rv1 rv1Var = new rv1();
        try {
            rv1Var.parseFrom(byteArrayExtra);
        } catch (Exception e16) {
            m2.m("safeParser", "", e16);
            rv1Var = null;
        }
        String string = rv1Var != null ? rv1Var.getString(4) : null;
        if (string == null || string.length() == 0) {
            pVar.invoke(LiveSelectNoticeAction.NONE, null);
        } else {
            pVar.invoke(LiveSelectNoticeAction.CREATE, rv1Var);
        }
    }
}
