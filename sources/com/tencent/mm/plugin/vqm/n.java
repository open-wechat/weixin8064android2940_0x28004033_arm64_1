package com.tencent.mm.plugin.vqm;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes14.dex */
public enum n implements com.tencent.mm.protobuf.h {
    VQMProfileInfoCommonOpenFromNull(0),
    VQMProfileInfoCommonOpenFromUnknown(10000),
    VQMProfileInfoCommonOpenFromBubble(10001),
    VQMProfileInfoCommonOpenFromContact(10002),
    VQMProfileInfoCommonOpenFromInputTool(CodecError.CONFIG_SURFACE_NULL),
    VQMProfileInfoCommonOpenFromSignal(CodecError.CONFIG_SURFACE_NOT_VALID),
    VQMProfileInfoCommonOpenFromExceptionTip(10005),
    VQMProfileInfoCommonOpenFromInviteWhenCalling(CdnLogic.kMediaTypeFavoriteBigFile),
    VQMProfileInfoCommonOpenFromIosApns(10100),
    VQMProfileInfoCommonOpenFromIosPushKit(10101),
    VQMProfileInfoCommonOpenFromIosCallKit(10102),
    VQMProfileInfoCommonOpenFromIosOpenIm(10103),
    VQMProfileInfoCommonOpenFromIosRightMenu(10104),
    VQMProfileInfoCommonOpenFromIosWidgetQuickCall(10105),
    VQMProfileInfoCommonOpenFromIosCarPlay(10106);


    /* renamed from: d, reason: collision with root package name */
    public final int f167404d;

    n(int i16) {
        this.f167404d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f167404d;
    }
}
