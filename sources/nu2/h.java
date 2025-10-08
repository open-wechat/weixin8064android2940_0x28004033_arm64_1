package nu2;

import bu2.k;
import com.tencent.mm.autogen.events.UploadImgResultEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.j00;
import du2.j;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public class h implements j {
    public void a(boolean z16, int i16, String str, dm.g gVar) {
        m2.j("MicroMsg.SendImgUtil", "onFinish, success = %b, errCode = %d, mediaId = %s", Boolean.valueOf(z16), Integer.valueOf(i16), str);
        UploadImgResultEvent uploadImgResultEvent = new UploadImgResultEvent();
        j00 j00Var = uploadImgResultEvent.f52272g;
        j00Var.f213208a = str;
        j00Var.f213209b = z16;
        Map map = g.f314754a;
        k kVar = (k) ((HashMap) map).get(str);
        if (kVar != null) {
            ((HashMap) map).put(str, kVar);
        }
        if (gVar == null || kVar == null) {
            return;
        }
        j00Var.f213210c = gVar.field_aesKey;
        j00Var.f213211d = gVar.field_fileId;
        j00Var.f213212e = kVar.f18064b;
        j00Var.f213213f = kVar.f18065c;
        uploadImgResultEvent.e();
    }
}
