package wq4;

/* loaded from: classes12.dex */
public enum hr0 implements com.tencent.mm.protobuf.h {
    /* JADX INFO: Fake field, exist only in values array */
    kFinderBgmListTypeRecommend(1),
    /* JADX INFO: Fake field, exist only in values array */
    kFinderBgmListTypeLikedVideoBgm(3),
    /* JADX INFO: Fake field, exist only in values array */
    kFinderBgmListTypeRecommendFeedCard(12),
    kFinderBgmListTypeSearchFeedCard(13),
    kFinderBgmListTypeSearch(101),
    /* JADX INFO: Fake field, exist only in values array */
    kFinderBgmListTypePicFeedRecommend(102),
    /* JADX INFO: Fake field, exist only in values array */
    kFinderBgmListTypeNewLifeRecommend(103),
    kFinderBgmListTypeNewLifeSearch(104);


    /* renamed from: d, reason: collision with root package name */
    public final int f400982d;

    hr0(int i16) {
        this.f400982d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f400982d;
    }
}
