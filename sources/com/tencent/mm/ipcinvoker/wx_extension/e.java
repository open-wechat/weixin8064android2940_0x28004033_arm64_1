package com.tencent.mm.ipcinvoker.wx_extension;

import android.os.Parcel;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hu;

/* loaded from: classes8.dex */
public final class e implements com.tencent.mm.ipcinvoker.extension.a {
    @Override // com.tencent.mm.ipcinvoker.extension.a
    public boolean a(Object obj) {
        return obj instanceof com.tencent.mm.modelbase.o;
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public Object b(Parcel parcel) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = (com.tencent.mm.protobuf.f) com.tencent.mm.ipcinvoker.extension.c.c("com.tencent.mm.ipcinvoker.wx_extension.MMProtoBufTransfer", parcel);
        if (a3.q()) {
            try {
                lVar.f66575b = (com.tencent.mm.protobuf.f) Class.forName(parcel.readString()).newInstance();
            } catch (Exception e16) {
                m2.e("MicroMsg.XIPC.CommReqRespTransfer", "readFromParcel, mm process initiate resp e = %s", e16);
                lVar.f66575b = new com.tencent.mm.protobuf.f();
            }
        } else {
            com.tencent.mm.protobuf.f fVar = (com.tencent.mm.protobuf.f) com.tencent.mm.ipcinvoker.extension.c.c("com.tencent.mm.ipcinvoker.wx_extension.MMProtoBufTransfer", parcel);
            if (fVar == null) {
                fVar = new com.tencent.mm.protobuf.f();
            }
            lVar.f66575b = fVar;
        }
        lVar.f66576c = parcel.readString();
        lVar.f66577d = parcel.readInt();
        lVar.f66578e = parcel.readInt();
        lVar.f66579f = parcel.readInt();
        lVar.f66582i = parcel.readInt();
        lVar.f66588o = parcel.readInt();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        hu huVar = (hu) com.tencent.mm.ipcinvoker.extension.c.c("com.tencent.mm.ipcinvoker.wx_extension.MMProtoBufTransfer", parcel);
        if (huVar != null) {
            try {
                oVarA.f66621b.setProfile(huVar.toByteArray());
            } catch (Exception unused) {
            }
        }
        return oVarA;
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public void c(Object obj, Parcel parcel) {
        com.tencent.mm.modelbase.o oVar = (com.tencent.mm.modelbase.o) obj;
        com.tencent.mm.ipcinvoker.extension.c.d(oVar.f66620a.f66594a, parcel);
        boolean zQ = a3.q();
        com.tencent.mm.modelbase.n nVar = oVar.f66621b;
        if (zQ) {
            com.tencent.mm.ipcinvoker.extension.c.d(nVar.f66604a, parcel);
        } else {
            parcel.writeString(nVar.f66604a.getClass().getName());
        }
        parcel.writeString(oVar.f66622c);
        parcel.writeInt(oVar.f66623d);
        parcel.writeInt(oVar.f66620a.f66596c);
        parcel.writeInt(nVar.f66605b);
        parcel.writeInt(oVar.f66625f);
        parcel.writeInt(oVar.getNewDNSBusinessType());
        com.tencent.mm.ipcinvoker.extension.c.d(nVar.getProfile(), parcel);
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public String getName() {
        return "com.tencent.mm.ipcinvoker.wx_extension.CommReqRespTransfer";
    }
}
