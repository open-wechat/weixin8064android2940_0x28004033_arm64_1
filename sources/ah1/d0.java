package ah1;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.f2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.rc;
import kotlin.Result;

/* loaded from: classes7.dex */
public final class d0 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f3336a;

    public d0(di5.l lVar) {
        this.f3336a = lVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        di5.l lVar = this.f3336a;
        if (i16 != -1 || intent == null) {
            StringBuilder sb6 = new StringBuilder("selectConversationByName resultCode=");
            sb6.append(i16);
            sb6.append(", dataIsNull=");
            sb6.append(intent == null);
            m2.s("MicroMsg.RoamBackup.FlutterBackupPlugin", sb6.toString(), null);
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(null)));
            return;
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("Select_Contact");
        if (stringArrayExtra == null) {
            m2.s("MicroMsg.RoamBackup.FlutterBackupPlugin", "selectConversationByName selectedUser is null", null);
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(null)));
        } else {
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(f2.b(stringArrayExtra))));
        }
    }
}
