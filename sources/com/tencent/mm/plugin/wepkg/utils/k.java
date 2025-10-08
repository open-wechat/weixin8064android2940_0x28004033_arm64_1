package com.tencent.mm.plugin.wepkg.utils;

import android.os.Parcel;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;

/* loaded from: classes12.dex */
public abstract class k {
    public static void a(o oVar, Parcel parcel) {
        com.tencent.mm.modelbase.m mVar = oVar.f66620a;
        parcel.writeString(mVar.f66594a.getClass().getName());
        byte[] byteArray = new byte[0];
        try {
            byteArray = mVar.f66594a.toByteArray();
        } catch (Exception unused) {
        }
        parcel.writeInt(byteArray.length);
        parcel.writeByteArray(byteArray);
        com.tencent.mm.modelbase.n nVar = oVar.f66621b;
        parcel.writeString(nVar.f66604a.getClass().getName());
        byte[] byteArray2 = new byte[0];
        try {
            byteArray2 = nVar.f66604a.toByteArray();
        } catch (Exception unused2) {
        }
        parcel.writeInt(byteArray2.length);
        parcel.writeByteArray(byteArray2);
        parcel.writeString(oVar.f66622c);
        parcel.writeInt(oVar.f66623d);
        parcel.writeInt(mVar.f66596c);
        parcel.writeInt(nVar.f66605b);
    }

    public static o b(Parcel parcel) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        String string = parcel.readString();
        byte[] bArr = new byte[parcel.readInt()];
        parcel.readByteArray(bArr);
        try {
            lVar.f66574a = ((com.tencent.mm.protobuf.f) Class.forName(string).newInstance()).parseFrom(bArr);
        } catch (Exception unused) {
        }
        String string2 = parcel.readString();
        byte[] bArr2 = new byte[parcel.readInt()];
        parcel.readByteArray(bArr2);
        try {
            lVar.f66575b = ((com.tencent.mm.protobuf.f) Class.forName(string2).newInstance()).parseFrom(bArr2);
        } catch (Exception e16) {
            if (e16 instanceof gl5.b) {
                try {
                    lVar.f66575b = (com.tencent.mm.protobuf.f) Class.forName(string2).newInstance();
                } catch (Exception e17) {
                    boolean z16 = x8.f182599a;
                    m2.e("MicroMsg.Wepkg.WepkgRunCgi", "readCommReqRespFromParcel, resp fields not ready, re-create one but exp = %s", c4.c(e17));
                }
            }
        }
        lVar.f66576c = parcel.readString();
        lVar.f66577d = parcel.readInt();
        lVar.f66578e = parcel.readInt();
        lVar.f66579f = parcel.readInt();
        return lVar.a();
    }

    public static void c(o oVar, i iVar) {
        if (a3.q()) {
            c3.d(oVar, new h(iVar), false);
            return;
        }
        WepkgRunCgi$RemoteCgiTask wepkgRunCgi$RemoteCgiTask = new WepkgRunCgi$RemoteCgiTask();
        ((HashSet) n.f178287c).add(wepkgRunCgi$RemoteCgiTask);
        wepkgRunCgi$RemoteCgiTask.f178273n = oVar;
        wepkgRunCgi$RemoteCgiTask.f178274o = iVar;
        wepkgRunCgi$RemoteCgiTask.f178268f = 1;
        wepkgRunCgi$RemoteCgiTask.d();
    }
}
