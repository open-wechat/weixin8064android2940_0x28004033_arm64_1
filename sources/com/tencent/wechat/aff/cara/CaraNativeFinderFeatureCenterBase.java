package com.tencent.wechat.aff.cara;

import com.tencent.wechat.aff.cara.CaraFeatureProto;

/* loaded from: classes14.dex */
public interface CaraNativeFinderFeatureCenterBase {
    CaraFeatureProto.CaraFinderContactAuthType authIconType();

    int fansCount();

    boolean hasFinderAccount();

    boolean isRealName();

    int postFeedCount();

    boolean wxPayAuthorization();
}
