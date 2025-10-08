package gf5;

/* loaded from: classes12.dex */
public enum j00 implements com.tencent.mm.protobuf.h {
    kMMListenMembershipSchemeGetRequestTypeDefault(0),
    kMMListenMembershipSchemeGetRequestTypeAutoPlayer(1),
    kMMListenMembershipSchemeGetRequestTypeDiscoverTopToast(2),
    kMMListenMembershipSchemeGetRequestTypeMembershipPage(3),
    kMMListenMembershipSchemeGetRequestTypeUserPageDiscover(4),
    kMMListenMembershipSchemeGetRequestTypeVipLimitFreeAuto(5),
    kMMListenMembershipSchemeGetRequestTypeTryWording(6),
    kMMListenMembershipSchemeGetRequestTypeVipLimitFreeAutoAD(7),
    kMMListenMembershipSchemeGetRequestTypeUserPageDiscoverTopToast(8),
    kMMListenMembershipSchemeGetRequestTypeVipLimitFreeAutoBindQQMusic(9),
    kMMListenMembershipSchemeGetRequestTypeUserPageDiscoverGoBindQQMusic(10),
    kMMListenMembershipSchemeGetRequestTypeBindQQMusicRecharge(11),
    kMMListenMembershipSchemeGetRequestTypeVipLimitFreeAutoQQMusicGreenVip(12),
    kMMListenMembershipSchemeGetRequestTypeVipLimitFreeIcon(13);


    /* renamed from: d, reason: collision with root package name */
    public final int f241166d;

    j00(int i16) {
        this.f241166d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f241166d;
    }
}
