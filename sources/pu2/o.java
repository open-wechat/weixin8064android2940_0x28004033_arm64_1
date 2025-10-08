package pu2;

import com.tencent.stubs.logger.Log;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* loaded from: classes11.dex */
public final class o extends th5.a implements q0 {
    public o(p0 p0Var) {
        super(p0Var);
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        Log.e("GameChatRoom.ChatroomMemberViewModel", th6, th6.getMessage());
    }
}
