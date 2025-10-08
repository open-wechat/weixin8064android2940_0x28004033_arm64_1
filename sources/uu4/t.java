package uu4;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;
import wq4.r53;

/* loaded from: classes4.dex */
public class t extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f376150e = {l0.getCreateSQLs(s.f376149r, "EmotionDetailInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f376151d;

    public t(i0 i0Var) {
        super(i0Var, s.f376149r, "EmotionDetailInfo", null);
        this.f376151d = i0Var;
    }

    public void G0(String str, r53 r53Var, String str2) {
        if (x8.K0(str) || r53Var == null) {
            m2.s("MicroMsg.emoji.EmotionDetailInfoStorage", "saveEmotionRewardResponseWithPID failed. productId or response is null.", null);
        }
        try {
            s sVar = new s();
            sVar.field_productID = str;
            sVar.field_content = r53Var.toByteArray();
            sVar.field_lan = str2;
            if (this.f376151d.d("EmotionDetailInfo", "productID", sVar.convertTo()) > 0) {
                m2.j("MicroMsg.emoji.EmotionDetailInfoStorage", "saveEmotionDetailResponseWithPID success. ProductId:%s", str);
            } else {
                m2.j("MicroMsg.emoji.EmotionDetailInfoStorage", "saveEmotionDetailResponseWithPID failed. ProductId:%s", str);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.emoji.EmotionDetailInfoStorage", "saveEmotionRewardResponseWithPID exception:%s", c4.c(e16));
        }
    }

    @Override // ht4.l0
    public String getTableName() {
        return "EmotionDetailInfo";
    }

    public s x0(String str) {
        s sVar = null;
        if (x8.K0(str)) {
            m2.s("MicroMsg.emoji.EmotionDetailInfoStorage", "getEmotionDetailRespnseByPID failed. productID is null.", null);
            return null;
        }
        Cursor cursorK = this.f376151d.k("EmotionDetailInfo", new String[]{"content", "lan"}, "productID=?", new String[]{str}, null, null, null, 2);
        if (cursorK != null && cursorK.moveToFirst()) {
            sVar = new s();
            sVar.field_content = cursorK.getBlob(0);
            sVar.field_lan = cursorK.getString(1);
            sVar.field_productID = str;
        }
        if (cursorK != null) {
            cursorK.close();
        }
        return sVar;
    }
}
