package cy0;

import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes9.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m f206782d;

    /* renamed from: e */
    public final /* synthetic */ String f206783e;

    /* renamed from: f */
    public final /* synthetic */ String f206784f;

    /* renamed from: g */
    public final /* synthetic */ String f206785g;

    /* renamed from: h */
    public final /* synthetic */ us4.n f206786h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m mVar, String str, String str2, String str3, us4.n nVar) {
        super(1);
        this.f206782d = mVar;
        this.f206783e = str;
        this.f206784f = str2;
        this.f206785g = str3;
        this.f206786h = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m2.j(this.f206782d.f206793a, "[load] finished tag:" + this.f206783e + ", url:" + this.f206784f + ", path:" + this.f206785g + '}', null);
        this.f206786h.a((RfxPagFile) obj);
        return f0.f319900a;
    }
}
