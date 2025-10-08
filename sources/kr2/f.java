package kr2;

import bv4.n0;
import cl2.z;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import pp2.f5;

/* loaded from: classes9.dex */
public final class f implements d {
    @Override // kr2.d
    public Object a(byte[] bArr, Continuation continuation) {
        String strG;
        LinkedList<FinderMedia> media;
        FinderObject finderObject = new FinderObject();
        if (bArr == null) {
            finderObject = null;
        } else {
            try {
                finderObject.parseFrom(bArr);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (finderObject == null) {
            m2.j("MicroMsg.NewLifeVideoCdnTaskFactory", "media pb is null", null);
            return null;
        }
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        FinderMedia first = (objectDesc == null || (media = objectDesc.getMedia()) == null) ? null : media.getFirst();
        if (first == null) {
            m2.s("MicroMsg.NewLifeVideoCdnTaskFactory", "finder media is null", null);
            return null;
        }
        r64.a aVarLb = ((w6) ((f5) n0.c(f5.class))).lb(finderObject);
        if (aVarLb == null) {
            return null;
        }
        q64.c cVar = q64.c.f333499a;
        String str = aVarLb.f342883s;
        String str2 = str == null ? "" : str;
        String str3 = aVarLb.f342885u;
        String str4 = str3 == null ? "" : str3;
        String str5 = aVarLb.f342884t;
        String str6 = str5 == null ? "" : str5;
        int i16 = aVarLb.f342865a;
        String str7 = aVarLb.f342866b;
        if (str7 == null) {
            str7 = "xV2";
        }
        String str8 = str7;
        String str9 = aVarLb.f342867c;
        String str10 = str9 == null ? "" : str9;
        String str11 = aVarLb.f342868d;
        String str12 = str11 == null ? "" : str11;
        String str13 = aVarLb.f342882r;
        if (str13 == null) {
            f5 f5Var = (f5) n0.c(f5.class);
            long id6 = finderObject.getId();
            ((w6) f5Var).getClass();
            strG = ej2.h.f221756a.c(id6, z.i(first), false).g();
        } else {
            strG = str13;
        }
        return cVar.b(str2, str4, str6, i16, str8, str10, str12, strG, null, "MicroMsg.NewLifeVideoCdnTaskFactory");
    }

    @Override // kr2.d
    public a b() {
        return a.f293749h;
    }
}
