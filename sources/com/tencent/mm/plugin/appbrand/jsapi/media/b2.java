package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.pigeon.biz.BizImageSelectInfo;
import com.tencent.pigeon.biz.BizSelectPhotoInfo;
import java.util.List;

/* loaded from: classes8.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f76882d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(c2 c2Var) {
        super(1);
        this.f76882d = c2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        BizImageSelectInfo imageInfo = (BizImageSelectInfo) obj;
        kotlin.jvm.internal.o.g(imageInfo, "imageInfo");
        List<BizSelectPhotoInfo> imgList = imageInfo.getImgList();
        if (imgList == null) {
            imgList = ph5.p0.f327427d;
        }
        boolean zIsEmpty = imgList.isEmpty();
        c2 c2Var = this.f76882d;
        if (zIsEmpty) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JSApiBizChooseImage", "imgInfoList is null", null);
            c2Var.mResult.f76789d = -3;
            c2Var.finishProcess(c2Var.mResult);
        } else {
            ah0.v.J(null, new a2(imgList.size(), imgList, c2Var));
        }
        return oh5.f0.f319900a;
    }
}
