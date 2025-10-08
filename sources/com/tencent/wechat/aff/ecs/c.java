package com.tencent.wechat.aff.ecs;

import com.tencent.wechat.zidl2.ZidlBaseCaller;
import com.tencent.wechat.zidl2.ZidlLibraryLoader;

/* loaded from: classes7.dex */
public class c extends ZidlBaseCaller {

    /* renamed from: b, reason: collision with root package name */
    public static final c f202694b = new c();

    /* renamed from: a, reason: collision with root package name */
    public final ZIDL_ymGvF5OPgK f202695a;

    public c() {
        ZIDL_ymGvF5OPgK zIDL_ymGvF5OPgK = new ZIDL_ymGvF5OPgK();
        this.f202695a = zIDL_ymGvF5OPgK;
        this.zidlCreateName = "ecs.EcsChatTicketManager@Get";
        ZidlLibraryLoader.getInstance().loadLibrary("iam_feat_ecs", "aff_biz");
        zIDL_ymGvF5OPgK.ZIDL_ymGvF5OPgC(this, this.zidlCreateName, this.zidlSvrIdentity);
    }

    public String a(int i16, String str) {
        return this.f202695a.ZIDL_C(this.nativeHandler, i16, str);
    }

    public void b() {
        this.f202695a.ZIDL_A(this.nativeHandler);
    }

    public void c(int i16, String str, b bVar) {
        this.f202695a.ZIDL_BV(this.nativeHandler, bVar, i16, str);
    }
}
