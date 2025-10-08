package nl5;

import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class x extends m0 {

    /* renamed from: f, reason: collision with root package name */
    public int f312707f = 0;

    public x() {
        this.f312700e = ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET;
    }

    @Override // nl5.m0
    public Boolean h() {
        if (this.f312698c < 2) {
            return Boolean.FALSE;
        }
        int iF = util.f(this.f312699d, 4);
        this.f312707f = iF;
        return iF + 2 > this.f312698c ? Boolean.FALSE : Boolean.TRUE;
    }
}
