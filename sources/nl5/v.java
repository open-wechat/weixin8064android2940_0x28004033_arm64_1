package nl5;

import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class v extends m0 {

    /* renamed from: f, reason: collision with root package name */
    public int f312704f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f312705g = 0;

    public v() {
        this.f312700e = com.tencent.mm.plugin.appbrand.jsapi.audio.c0.CTRL_INDEX;
    }

    @Override // nl5.m0
    public Boolean h() {
        if (this.f312698c < 2) {
            return Boolean.FALSE;
        }
        int iF = util.f(this.f312699d, 4);
        this.f312704f = iF;
        if (this.f312698c < iF + 2 + 2) {
            return Boolean.FALSE;
        }
        this.f312705g = util.f(this.f312699d, 6 + iF);
        return Boolean.TRUE;
    }
}
