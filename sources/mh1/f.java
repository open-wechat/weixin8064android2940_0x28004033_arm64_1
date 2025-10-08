package mh1;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.rc;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class f implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yg1.p f304945a;

    public f(yg1.p pVar) {
        this.f304945a = pVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        yg1.o oVar;
        if (i16 != -1 || intent == null) {
            StringBuilder sb6 = new StringBuilder("[permissionRegain] resultCode is ");
            sb6.append(i16);
            sb6.append(", dataIsNull=");
            sb6.append(intent == null);
            m2.j("MicroMsg.SAFUDiskDevice", sb6.toString(), null);
            oVar = yg1.o.f436619h;
        } else {
            Serializable serializableExtra = intent.getSerializableExtra(OpenSDKTool4Assistant.EXTRA_ERROR_CODE);
            m2.j("MicroMsg.SAFUDiskDevice", "[permissionRegain] errorCode = " + serializableExtra, null);
            oVar = serializableExtra instanceof yg1.o ? (yg1.o) serializableExtra : null;
            if (oVar == null) {
                oVar = yg1.o.f436619h;
            }
        }
        this.f304945a.a(oVar);
    }
}
