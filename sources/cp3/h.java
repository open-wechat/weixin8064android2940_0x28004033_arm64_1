package cp3;

import com.tencent.mm.autogen.mmdata.rpt.ShareRoomHistoryRevokeStruct;

/* loaded from: classes15.dex */
public abstract class h {
    public static void a(String str, int i16, int i17, int i18, int i19, int i26, long j16, String str2) {
        ShareRoomHistoryRevokeStruct shareRoomHistoryRevokeStruct = new ShareRoomHistoryRevokeStruct();
        shareRoomHistoryRevokeStruct.f57431d = shareRoomHistoryRevokeStruct.b("RoomId", str, true);
        shareRoomHistoryRevokeStruct.f57432e = i16;
        shareRoomHistoryRevokeStruct.f57433f = i17;
        shareRoomHistoryRevokeStruct.f57434g = i18;
        shareRoomHistoryRevokeStruct.f57435h = i19;
        shareRoomHistoryRevokeStruct.f57436i = i26;
        shareRoomHistoryRevokeStruct.f57437j = j16;
        shareRoomHistoryRevokeStruct.f57438k = shareRoomHistoryRevokeStruct.b("ToUsers", str2, true);
        shareRoomHistoryRevokeStruct.n();
        shareRoomHistoryRevokeStruct.k();
    }
}
