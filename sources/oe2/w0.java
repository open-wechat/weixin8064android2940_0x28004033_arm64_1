package oe2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.io.ByteArrayOutputStream;

/* loaded from: classes12.dex */
public final class w0 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f319142d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f319143e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p4 f319144f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y00.t0 f319145g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderItem f319146h;

    public w0(z0 z0Var, String str, p4 p4Var, y00.t0 t0Var, FinderItem finderItem) {
        this.f319142d = z0Var;
        this.f319143e = str;
        this.f319144f = p4Var;
        this.f319145g = t0Var;
        this.f319146h = finderItem;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        boolean z17 = gVar != null && gVar.field_retCode == -21112;
        FinderItem finderItem = this.f319146h;
        y00.t0 t0Var = this.f319145g;
        z0 z0Var = this.f319142d;
        if (z17) {
            z0.a(t0Var, finderItem, z0Var, mediaId, -11);
            return -1;
        }
        String str = this.f319143e;
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e(z0Var.f319167a, "feedId:" + str + " media is error! startRet=" + i16 + " mediaId=" + mediaId, null);
            if (-21006 != i16) {
                dl2.w.f214876a.n(mediaId, 0L, 0L, -1);
            }
            z0.a(t0Var, finderItem, z0Var, mediaId, -21);
            return -2;
        }
        if (fVar != null) {
            long j16 = fVar.field_toltalLength;
            if (j16 > 0) {
                long j17 = fVar.field_finishedLength;
                int i17 = j17 >= j16 ? 3 : 1;
                dl2.w wVar = dl2.w.f214876a;
                wVar.n(mediaId, j17, j16, i17);
                Integer numValueOf = gVar != null ? Integer.valueOf(gVar.field_videoFormat) : null;
                String strG = gVar != null ? gVar.field_videoFlag : null;
                p4 p4Var = this.f319144f;
                if (strG == null) {
                    strG = p4Var.g();
                }
                wVar.j(mediaId, numValueOf, strG);
                finderItem.getId();
                t0Var.getClass();
                if (j17 >= j16) {
                    com.tencent.mm.sdk.platformtools.m2.j(z0Var.f319167a, "feedId:" + str + " mediaId=" + mediaId + ", success", null);
                    ((zj3.d) t0Var).a(finderItem.getId(), 0, p4Var.j());
                    z0Var.f319168b.remove(mediaId);
                    return 0;
                }
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
