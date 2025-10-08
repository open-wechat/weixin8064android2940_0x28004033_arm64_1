package oe2;

import java.io.ByteArrayOutputStream;

/* loaded from: classes10.dex */
public final class q0 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q3 f319088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jj0.b f319089e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f319090f;

    public q0(q3 q3Var, jj0.b bVar, String str) {
        this.f319088d = q3Var;
        this.f319089e = bVar;
        this.f319090f = str;
    }

    @Override // dm.j
    public void N(String mediaId, ByteArrayOutputStream buff) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(buff, "buff");
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        StringBuilder sb6 = new StringBuilder("mediaId ");
        sb6.append(mediaId);
        sb6.append(" startRet ");
        sb6.append(i16);
        sb6.append(" sceneResult ");
        sb6.append(gVar);
        sb6.append(" onlyCheckExist ");
        sb6.append(z16);
        sb6.append(" retCode ");
        sb6.append(gVar != null ? Integer.valueOf(gVar.field_retCode) : "");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCdnDownloader", sb6.toString(), null);
        jj0.b bVar = this.f319089e;
        if (gVar != null) {
            if (this.f319088d == null) {
                return 0;
            }
            if (gVar.field_retCode != 0) {
                bVar.a();
            } else {
                String str = this.f319090f;
                bVar.b(new rj0.b(str, "", new rj0.a(str)));
            }
        } else if (i16 != 0) {
            bVar.a();
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String mediaId, byte[] inbuf) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(inbuf, "inbuf");
        return new byte[0];
    }
}
