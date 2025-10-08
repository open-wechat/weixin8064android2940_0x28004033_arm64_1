package cy0;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import org.libpag.PAGFile;

/* loaded from: classes9.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m f206772d;

    /* renamed from: e */
    public final /* synthetic */ String f206773e;

    /* renamed from: f */
    public final /* synthetic */ String f206774f;

    /* renamed from: g */
    public final /* synthetic */ String f206775g;

    /* renamed from: h */
    public final /* synthetic */ us4.n f206776h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, String str, String str2, String str3, us4.n nVar) {
        super(1);
        this.f206772d = mVar;
        this.f206773e = str;
        this.f206774f = str2;
        this.f206775g = str3;
        this.f206776h = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m2.j(this.f206772d.f206793a, "[load] finished tag:" + this.f206773e + ", url:" + this.f206774f + ", path:" + this.f206775g + '}', null);
        this.f206776h.a((PAGFile) obj);
        return f0.f319900a;
    }
}
