package xi0;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import wq4.dd1;
import wq4.fd1;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public interface g {
    default void jumpPayEvaluate(FinderJumpInfo jumpInfo) {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
    }

    void onAcceptLiveMic(a aVar);

    void onAnchorCallInterruption(boolean z16);

    void onAnchorConnectionChange(boolean z16);

    void onBattleApply();

    void onBattleClose();

    void onBattleDismiss();

    void onBattleEnd();

    void onBattleStart();

    void onCloseLiveMic(f fVar);

    default void onCloseLiveMicNotify() {
    }

    default void onPayCloseCheck() {
    }

    void onPkMicLiveRoomImgChanged(th1 th1Var);

    default void onRandomMicAccept(xa1 appMsg, dd1 info) {
        kotlin.jvm.internal.o.g(appMsg, "appMsg");
        kotlin.jvm.internal.o.g(info, "info");
    }

    default void onRandomMicApply(fd1 info) {
        kotlin.jvm.internal.o.g(info, "info");
    }
}
