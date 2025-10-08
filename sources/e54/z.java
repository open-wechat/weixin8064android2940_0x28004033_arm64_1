package e54;

import com.tencent.mm.sdk.platformtools.m2;
import e64.b0;
import ja0.i0;

/* loaded from: classes10.dex */
public abstract class z {
    public static final b0 a(b64.f fVar) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        b0 b0Var = new b0();
        b0Var.f219014J = fVar.field_Description;
        b0Var.f219017f = fVar.field_MediaType;
        b0Var.f219019h = fVar.field_MediaUrl;
        b0Var.f219020i = fVar.field_MediaAESKey;
        b0Var.f219021m = fVar.field_MediaThumbUrl;
        b0Var.f219022n = fVar.field_MediaThumbAESKey;
        b0Var.f219027s = fVar.field_PoiID;
        b0Var.f219028t = fVar.field_PoiName;
        b0Var.f219016e = fVar.field_Latitude;
        b0Var.f219015d = fVar.field_Longitude;
        b0Var.f219023o = fVar.field_Visibility;
        b0Var.f219026r = fVar.field_ExpireTime;
        b0Var.f219025q = fVar.field_CreateTime;
        b0Var.f219032x = fVar.field_backgroundId;
        Long field_option = fVar.field_option;
        kotlin.jvm.internal.o.f(field_option, "field_option");
        b0Var.f219029u = field_option.longValue();
        b0Var.f219030v = fVar.field_mediaWidth;
        b0Var.f219031w = fVar.field_mediaHeight;
        b0Var.C = fVar.field_referenceUserName;
        b0Var.D = fVar.field_referenceTextStatusId;
        b0Var.f219018g = i0.x(fVar, false, 1, null);
        b0Var.F = fVar.field_duplicateUserName;
        b0Var.G = fVar.field_duplicateTextStatusId;
        b0Var.E = fVar.field_sceneType;
        b0Var.K = fVar.E0();
        b0Var.T = fVar.field_HasHb == 1;
        b0 b0Var2 = new b0();
        byte[] bArr = fVar.field_statusExtInfoOriBytes;
        if (bArr == null) {
            m2.e("MicroMsg.TextStatus.TextStatusInfoManager", "convertToPb: failed tempExtInfo", null);
        } else {
            b0Var2.parseFrom(bArr);
            b0Var.M = b0Var2.M;
            b0Var.N = b0Var2.N;
        }
        return b0Var;
    }
}
