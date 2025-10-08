package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager;
import com.tencent.pigeon.biz.BizPhotoExtInfo;
import com.tencent.pigeon.biz.BizSelectPhotoInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f76862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f76863e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c2 f76864f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(int i16, List list, c2 c2Var) {
        super(0);
        this.f76862d = i16;
        this.f76863e = list;
        this.f76864f = c2Var;
    }

    @Override // di5.a
    public Object invoke() {
        String livePhotoVideoPath;
        Double latitude;
        Double longitude;
        Boolean boolIsLivePhoto;
        int i16 = this.f76862d;
        ArrayList arrayList = new ArrayList(i16);
        ArrayList arrayList2 = new ArrayList(i16);
        ArrayList arrayList3 = new ArrayList(i16);
        ArrayList arrayList4 = new ArrayList(i16);
        ArrayList arrayList5 = new ArrayList(i16);
        ArrayList arrayList6 = new ArrayList(i16);
        ArrayList arrayList7 = new ArrayList(i16);
        Iterator it = this.f76863e.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c2 c2Var = this.f76864f;
            if (!zHasNext) {
                if (arrayList2.size() == 0) {
                    c2Var.mResult.f76789d = -3;
                    c2Var.finishProcess(c2Var.mResult);
                } else {
                    ah0.v.V(new z1(this.f76864f, arrayList2, arrayList, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7));
                }
                return oh5.f0.f319900a;
            }
            BizSelectPhotoInfo bizSelectPhotoInfo = (BizSelectPhotoInfo) it.next();
            if (bizSelectPhotoInfo != null) {
                String path = bizSelectPhotoInfo.getPath();
                if (path == null || path.length() == 0) {
                    continue;
                } else {
                    BizPhotoExtInfo photoExtInfo = bizSelectPhotoInfo.getPhotoExtInfo();
                    boolean zBooleanValue = (photoExtInfo == null || (boolIsLivePhoto = photoExtInfo.isLivePhoto()) == null) ? false : boolIsLivePhoto.booleanValue();
                    JSApiBizChooseImage$ChooseTaskRequest jSApiBizChooseImage$ChooseTaskRequest = c2Var.mRequest;
                    if (jSApiBizChooseImage$ChooseTaskRequest == null) {
                        kotlin.jvm.internal.o.o("mRequest");
                        throw null;
                    }
                    AppBrandLocalMediaObject appBrandLocalMediaObjectB = AppBrandLocalMediaObjectManager.b(jSApiBizChooseImage$ChooseTaskRequest.getAppId(), path, "", false);
                    if (appBrandLocalMediaObjectB != null) {
                        arrayList.add(Long.valueOf(appBrandLocalMediaObjectB.f71705i));
                        arrayList2.add(appBrandLocalMediaObjectB.f71700d);
                        double dDoubleValue = 0.0d;
                        arrayList6.add(Double.valueOf((photoExtInfo == null || (longitude = photoExtInfo.getLongitude()) == null) ? 0.0d : longitude.doubleValue()));
                        if (photoExtInfo != null && (latitude = photoExtInfo.getLatitude()) != null) {
                            dDoubleValue = latitude.doubleValue();
                        }
                        arrayList7.add(Double.valueOf(dDoubleValue));
                        JSApiBizChooseImage$ChooseTaskRequest jSApiBizChooseImage$ChooseTaskRequest2 = c2Var.mRequest;
                        if (jSApiBizChooseImage$ChooseTaskRequest2 == null) {
                            kotlin.jvm.internal.o.o("mRequest");
                            throw null;
                        }
                        if (jSApiBizChooseImage$ChooseTaskRequest2.getSupportLivePhoto()) {
                            this.f76864f.l(path, zBooleanValue, (photoExtInfo == null || (livePhotoVideoPath = photoExtInfo.getLivePhotoVideoPath()) == null) ? "" : livePhotoVideoPath, arrayList5, arrayList3, arrayList4);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JSApiBizChooseImage", "get null mediaObj from path: %s", path);
                    }
                }
            }
        }
    }
}
