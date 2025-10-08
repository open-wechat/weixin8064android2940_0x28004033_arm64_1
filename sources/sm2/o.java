package sm2;

import ah0.b0;
import bv4.n0;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z2;
import d80.f2;
import e80.x0;
import e80.y0;
import g32.i4;
import im2.r0;
import java.util.Iterator;
import java.util.LinkedList;
import qp2.u;
import wq4.al2;
import wq4.mh2;
import wq4.nh2;
import wq4.q04;
import wq4.v04;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class o extends u {

    /* renamed from: g, reason: collision with root package name */
    public final e30 f357484g;

    /* renamed from: h, reason: collision with root package name */
    public final String f357485h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f357486i;

    /* renamed from: m, reason: collision with root package name */
    public u0 f357487m;

    /* renamed from: n, reason: collision with root package name */
    public final mh2 f357488n;

    /* renamed from: o, reason: collision with root package name */
    public final FinderObject f357489o;

    /* renamed from: p, reason: collision with root package name */
    public final FinderItem f357490p;

    /* JADX WARN: Illegal instructions before constructor call */
    public o(e30 draftItem, String clientId, al2 al2Var, byte[] bArr, int i16, kotlin.jvm.internal.i iVar) {
        int i17;
        al2 al2Var2 = (i16 & 4) != 0 ? null : al2Var;
        byte[] bArr2 = (i16 & 8) != 0 ? null : bArr;
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        kotlin.jvm.internal.o.g(clientId, "clientId");
        super(al2Var2);
        this.f357484g = draftItem;
        this.f357485h = clientId;
        FinderObject feedObject = draftItem.y0().getFeedObject();
        this.f357489o = feedObject;
        FinderItem finderItemY0 = draftItem.y0();
        this.f357490p = finderItemY0;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6649;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpostdraft";
        mh2 mh2Var = new mh2();
        this.f357488n = mh2Var;
        String clientId2 = finderItemY0.getClientId();
        int i18 = 0;
        if (clientId2 == null || clientId2.length() == 0) {
            clientId2 = "FinderLocal_feed_" + System.nanoTime();
        }
        mh2Var.set(2, finderItemY0.field_username);
        mh2Var.set(5, clientId2);
        FinderObjectDesc finderObjectDesc = new FinderObjectDesc();
        FinderObjectDesc objectDesc = feedObject.getObjectDesc();
        byte[] byteArray = objectDesc != null ? objectDesc.toByteArray() : null;
        if (byteArray == null) {
            finderObjectDesc = null;
        } else {
            try {
                finderObjectDesc.parseFrom(byteArray);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        kotlin.jvm.internal.o.d(finderObjectDesc);
        LinkedList<FinderMedia> media = finderObjectDesc.getMedia();
        kotlin.jvm.internal.o.f(media, "getMedia(...)");
        Iterator<T> it = media.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            FinderMedia finderMedia = (FinderMedia) it.next();
            String strA = z2.a(finderMedia.getUrl());
            kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
            q04 q04VarMediaExt = this.f357490p.mediaExt(strA);
            if (q04VarMediaExt != null) {
                r0.f271021a.a(finderMedia, q04VarMediaExt);
                if (finderMedia.getMediaType() == 4 && (finderMedia.getVideoDuration() <= 0 || finderMedia.getVideoDuration() > 2000)) {
                    y0 y0Var = (y0) n0.c(y0.class);
                    String string = q04VarMediaExt.getString(i18);
                    x0 x0VarAa = ((f2) y0Var).aa(string == null ? "" : string);
                    finderMedia.setVideoDuration((x0VarAa != null ? (int) x0VarAa.f219713d : 0) / 1000);
                    if (finderMedia.getVideoDuration() <= 0 || finderMedia.getVideoDuration() > 2000) {
                        m2.e("Finder.NetSceneFinderDraftPost2", "NetSceneFinderDraftPost2 videoDuration invalid:" + q04VarMediaExt.getInteger(3), null);
                        String str = z.f182616a;
                    }
                }
            }
            i18 = 0;
        }
        if (finderObjectDesc.getMediaType() == 8) {
            i17 = 0;
            finderObjectDesc.setMediaType(0);
        } else {
            i17 = 0;
        }
        mh2Var.set(3, finderObjectDesc);
        this.f357488n.set(4, Integer.valueOf((this.f357484g.field_objectType == 2 ? 1 : i17) != 0 ? 2 : i17));
        this.f357488n.set(1, i4.f235504a.a(6649));
        this.f357488n.set(6, Integer.valueOf((this.f357484g.field_objectType != 2 ? i17 : 1) != 0 ? 2 : 3));
        this.f357488n.set(7, Long.valueOf(this.f357484g.field_objectId));
        this.f357488n.set(8, this.f357484g.y0().getFeedObject().getAttachmentList());
        if (this.f357490p.isLongVideo()) {
            this.f357488n.set(9, 2);
        }
        if (this.f357489o.getShowOriginal()) {
            mh2 mh2Var2 = this.f357488n;
            mh2Var2.set(10, Long.valueOf(mh2Var2.getLong(10) | 1));
        }
        zd2 object_extend = this.f357489o.getObject_extend();
        if (((object_extend != null ? object_extend.getInteger(2) : i17) & 4) > 0) {
            mh2 mh2Var3 = this.f357488n;
            mh2Var3.set(10, Long.valueOf(mh2Var3.getLong(10) | 2));
        }
        if (bArr2 != null) {
            this.f357488n.set(11, b0.h(bArr2));
        }
        mh2 mh2Var4 = this.f357488n;
        v04 v04Var = this.f357490p.field_postinfo;
        mh2Var4.set(12, v04Var != null ? v04Var.getByteString(25) : null);
        lVar.f66574a = this.f357488n;
        lVar.f66575b = new nh2();
        this.f357486i = lVar.a();
        StringBuilder sb6 = new StringBuilder("NetSceneFinderDraftPost2 init ");
        sb6.append(this.f357484g.field_localId);
        sb6.append(", ");
        sb6.append(this.f357484g.field_objectId);
        sb6.append(" localClipNonceId:");
        sb6.append(this.f357490p.getObjectNonceId());
        sb6.append(" mediaFeature:");
        sb6.append(bArr2 != null ? Integer.valueOf(bArr2.length) : null);
        sb6.append(" finder_secret_data:");
        com.tencent.mm.protobuf.g byteString = this.f357488n.getByteString(12);
        sb6.append(byteString != null ? byteString.i() : null);
        m2.j("Finder.NetSceneFinderDraftPost2", sb6.toString(), null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("Finder.NetSceneFinderDraftPost2", "errType %d, errCode %d, errMsg %s, localId:" + this.f357484g.field_localId, Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f357487m;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        xp2.d.f425846a.h(i17, i18, str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f357487m = u0Var;
        return dispatch(sVar, this.f357486i, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6649;
    }

    @Override // qp2.u, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        m2.j("Finder.NetSceneFinderDraftPost2", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        u0 u0Var = this.f357487m;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
