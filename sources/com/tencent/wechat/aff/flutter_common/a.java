package com.tencent.wechat.aff.flutter_common;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes14.dex */
public class a extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final a f202771b = new a();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_B1wKktOZSK f202772a;

    public a() {
        ZIDL_B1wKktOZSK zIDL_B1wKktOZSK = new ZIDL_B1wKktOZSK();
        this.f202772a = zIDL_B1wKktOZSK;
        this.zidlCreateName = "flutter_common.FlutterCommonManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("feat_flutter_common", "aff_biz");
        zIDL_B1wKktOZSK.ZIDL_B1wKktOZSC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public long a() {
        return this.f202772a.ZIDL_A(this.nativeHandler);
    }
}
