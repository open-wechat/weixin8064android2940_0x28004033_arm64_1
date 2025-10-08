package vb5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ m[] f380890d;

    static {
        m[] mVarArr = {new m("MMLiveRoomMsgOpenType_Unknown", 0), new m("MMLiveRoomMsgOpenType_Anchor_Notice", 1), new m("MMLiveRoomMsgOpenType_Audience_Comment", 2), new m("MMLiveRoomMsgOpenType_Audience_Join", 3), new m("MMLiveRoomMsgOpenType_Top", 4), new m("MMLiveRoomMsgOpenType_Official", 5), new m("MMLiveRoomMsgOpenType_Official_BanComment", 6), new m("MMLiveRoomMsgOpenType_Official_OpenComment", 7), new m("MMLiveRoomMsgOpenType_Official_ConnectMic", 8), new m("MMLiveRoomMsgOpenType_Official_LiveRewardEnable", 9), new m("MMLiveRoomMsgOpenType_ComboLiveReward", 10), new m("MMLiveRoomMsgOpenType_RewardRankingNotice", 11), new m("MMLiveRoomMsgOpenType_Official_Location", 12), new m("MMLiveRoomMsgOpenType_RedPacket_Sent", 13), new m("MMLiveRoomMsgOpenType_RedPacket_Received", 14), new m("MMLiveRoomMsgOpenType_Official_PureAudioMode", 15), new m("MMLiveRoomMsgOpenType_Official_SetCommentManager", 16)};
        f380890d = mVarArr;
        wh5.b.a(mVarArr);
    }

    public m(String str, int i16) {
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f380890d.clone();
    }
}
