package y31;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class j1 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public static final j1 f428990a = new j1();

    @Override // e65.e
    public final void a(Object obj) {
        if (obj instanceof Exception) {
            m2.e("MicroMsg.ReportUserCheckPhonePrivacy", "CgiCheckVerifyCodeWxaPhone " + ((Exception) obj).getMessage(), null);
        }
    }
}
