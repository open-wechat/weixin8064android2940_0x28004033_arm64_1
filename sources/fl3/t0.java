package fl3;

import android.content.Intent;
import com.tencent.mm.ui.rc;
import wq4.ay4;

/* loaded from: classes.dex */
public final class t0 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public static final t0 f231481a = new t0();

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        byte[] byteArrayExtra;
        ay4 ay4Var = new ay4();
        if (intent != null && (byteArrayExtra = intent.getByteArrayExtra("KSelectUserList")) != null) {
            try {
                ay4Var.parseFrom(byteArrayExtra);
            } catch (Throwable unused) {
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RepairerChooseChatroomMemberUI", "resultCode: " + i16 + " pojoContactList:" + ay4Var.toJSON(), null);
    }
}
