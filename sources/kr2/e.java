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
import kotlin.jvm.internal.o;
import pp2.f5;

/* loaded from: classes9.dex */
public final class e implements d {
    @Override // kr2.d
    public Object a(byte[] bArr, Continuation continuation) {
        LinkedList<FinderMedia> media;
        LinkedList<FinderMedia> media2;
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
            m2.j("MicroMsg.LongVideoCdnTaskFactory", "media pb is null", null);
            return null;
        }
        StringBuilder sb6 = new StringBuilder("finder media id:");
        sb6.append(finderObject.getId());
        sb6.append(", mediaSize:");
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        sb6.append((objectDesc == null || (media2 = objectDesc.getMedia()) == null) ? null : new Integer(media2.size()));
        m2.s("MicroMsg.LongVideoCdnTaskFactory", sb6.toString(), null);
        FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
        FinderMedia first = (objectDesc2 == null || (media = objectDesc2.getMedia()) == null) ? null : media.getFirst();
        if (first == null) {
            m2.s("MicroMsg.LongVideoCdnTaskFactory", "finder media is null", null);
            return null;
        }
        r64.a aVarLb = ((w6) ((f5) n0.c(f5.class))).lb(finderObject);
        if (aVarLb == null) {
            return null;
        }
        q64.c cVar = q64.c.f333499a;
        String str = aVarLb.f342883s;
        if (str == null) {
            str = "";
        }
        String str2 = aVarLb.f342885u;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = aVarLb.f342884t;
        if (str3 == null) {
            str3 = "";
        }
        int i16 = aVarLb.f342865a;
        String str4 = aVarLb.f342866b;
        if (str4 == null) {
            str4 = "xV2";
        }
        String str5 = aVarLb.f342867c;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = aVarLb.f342868d;
        if (str6 == null) {
            str6 = "";
        }
        String strG = aVarLb.f342882r;
        if (strG == null) {
            f5 f5Var = (f5) n0.c(f5.class);
            long id6 = finderObject.getId();
            ((w6) f5Var).getClass();
            strG = ej2.h.f221756a.c(id6, z.i(first), false).g();
        }
        q64.b bVarB = cVar.b(str, str2, str3, i16, str4, str5, str6, strG, null, "MicroMsg.LongVideoCdnTaskFactory");
        bVarB.U1 = finderObject.getId();
        bVarB.Y1 = aVarLb.f342886v;
        bVarB.Z1 = aVarLb.f342887w;
        bVarB.f333491a2 = aVarLb.f342871g * 1000;
        bVarB.f333492b2 = aVarLb.f342888x;
        String nickname = finderObject.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        bVarB.f333493c2 = nickname;
        FinderObjectDesc objectDesc3 = finderObject.getObjectDesc();
        String description = objectDesc3 != null ? objectDesc3.getDescription() : null;
        String str7 = description != null ? description : "";
        bVarB.f333494d2 = str7;
        int length = str7.length();
        if (4 <= length) {
            length = 4;
        }
        String strSubstring = str7.substring(0, length);
        o.f(strSubstring, "substring(...)");
        bVarB.f333495e2 = strSubstring;
        return bVarB;
    }

    @Override // kr2.d
    public a b() {
        return a.f293750i;
    }
}
