package kr2;

import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import pp2.f5;

/* loaded from: classes9.dex */
public final class k implements d {

    /* renamed from: a */
    public final String f293758a = "MicroMsg.flutter.TingListenVideoCdnTaskFactory." + hashCode();

    @Override // kr2.d
    public Object a(byte[] bArr, Continuation continuation) {
        String str = this.f293758a;
        try {
            FinderObject finderObjectCreate = FinderObject.create();
            finderObjectCreate.parseFrom(bArr);
            r64.a aVarLb = ((w6) ((f5) n0.c(f5.class))).lb(finderObjectCreate);
            if (aVarLb == null) {
                m2.e(str, "createMediaInfo from FinderObject failed", null);
                return null;
            }
            q64.c cVar = q64.c.f333499a;
            String mediaId = aVarLb.f342883s;
            o.f(mediaId, "mediaId");
            String url = aVarLb.f342885u;
            o.f(url, "url");
            String path = aVarLb.f342884t;
            o.f(path, "path");
            int i16 = aVarLb.f342865a;
            String fileFormat = aVarLb.f342866b;
            o.f(fileFormat, "fileFormat");
            String urlToken = aVarLb.f342867c;
            o.f(urlToken, "urlToken");
            q64.b bVarB = cVar.b(mediaId, url, path, i16, fileFormat, urlToken, aVarLb.f342868d, aVarLb.f342882r, null, this.f293758a);
            m2.j(str, "cdnTask url:" + bVarB.f214975z + ',' + bVarB.D1 + ", format:" + bVarB.field_requestVideoFormat + ", flag:" + bVarB.O1, null);
            return bVarB;
        } catch (IOException e16) {
            m2.e(str, "parse proto failed, " + e16.getMessage(), null);
            return null;
        }
    }

    @Override // kr2.d
    public a b() {
        return a.f293748g;
    }
}
