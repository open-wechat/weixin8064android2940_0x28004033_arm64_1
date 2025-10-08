package pu2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* loaded from: classes6.dex */
public final class z extends th5.a implements q0 {
    public z(p0 p0Var) {
        super(p0Var);
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        m2.e("GameChatRoom.ChatroomViewModel", th6.getMessage(), null);
    }
}
