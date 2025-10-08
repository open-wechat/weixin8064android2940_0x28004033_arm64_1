package bw1;

import bv4.n0;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.udr.e0;
import com.tencent.mm.udr.r0;

/* loaded from: classes10.dex */
public class e implements wv4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18578a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f18579b;

    public e(int i16, f fVar) {
        this.f18578a = i16;
        this.f18579b = fVar;
    }

    @Override // wv4.i
    public void a(int i16, int i17, String str, String str2, int i18) {
        af0.c.b("LibraryHelper", "download fail. projectId:%s, name:%s, version:%s, errNo:%d, errCode:%d", str, str2, Integer.valueOf(i18), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // wv4.i
    public void c(String str, String str2, int i16) {
        af0.c.b("LibraryHelper", "download success. projectId:%s, name:%s, version:%s", str, str2, Integer.valueOf(i16));
        WxUdrResource wxUdrResourceMa = ((r0) ((e0) n0.c(e0.class))).ma(str, str2);
        int i17 = this.f18578a;
        if (wxUdrResourceMa == null || i17 != wxUdrResourceMa.version) {
            af0.c.c("LibraryHelper", "download success, but version doesn't match. projectId:%s, name:%s, version:%s, target version:%s", str, str2, Integer.valueOf(i16), Integer.valueOf(i17));
        } else {
            g.a(str, str2, wxUdrResourceMa.f184884m, this.f18579b);
        }
    }
}
