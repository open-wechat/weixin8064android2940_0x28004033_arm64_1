package n11;

import com.tencent.mm.sdk.platformtools.m2;
import h21.h4;
import h21.i4;

/* loaded from: classes8.dex */
public class d implements i4 {

    /* renamed from: a */
    public final /* synthetic */ String f308159a;

    /* renamed from: b */
    public final /* synthetic */ e65.b f308160b;

    /* renamed from: c */
    public final /* synthetic */ int f308161c;

    public d(f fVar, String str, e65.b bVar, int i16) {
        this.f308159a = str;
        this.f308160b = bVar;
        this.f308161c = i16;
    }

    @Override // h21.i4
    public void a(h4 h4Var, Object obj) {
        m2.j("MicroMsg.AppBrand.Predownload.CmdGetContact", "onGetContact with username[%s] result[%s]", this.f308159a, h4Var);
        this.f308160b.c(Boolean.FALSE);
        int iOrdinal = h4Var.ordinal();
        int i16 = this.f308161c;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                o11.f.INSTANCE.b(i16, 25);
                return;
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    return;
                }
                o11.f.INSTANCE.b(i16, 26);
                return;
            }
        }
        o11.f.INSTANCE.b(i16, 27);
    }
}
