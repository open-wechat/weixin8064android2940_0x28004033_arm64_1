package gq3;

import android.database.Cursor;
import com.tencent.mm.autogen.events.MusicActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.fk;
import dl.gk;
import eq3.h0;
import java.util.ArrayList;
import jq3.v;

/* loaded from: classes9.dex */
public class m extends com.tencent.mm.sdk.event.n {
    public m() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        MusicActionEvent musicActionEvent = (MusicActionEvent) iEvent;
        if (!(musicActionEvent instanceof MusicActionEvent)) {
            return false;
        }
        fk fkVar = musicActionEvent.f51854g;
        int i16 = fkVar.f212806a;
        gk gkVar = musicActionEvent.f51855h;
        if (i16 != -4) {
            if (i16 != 12) {
                return false;
            }
            gkVar.f212936e = kq3.d.b(fkVar.f212812g);
            return false;
        }
        Cursor cursorRawQuery = h0.ma().rawQuery("select shakeitem1.shakeItemID,shakeitem1.username,shakeitem1.nickname,shakeitem1.province,shakeitem1.city,shakeitem1.signature,shakeitem1.distance,shakeitem1.sex,shakeitem1.imgstatus,shakeitem1.hasHDImg,shakeitem1.insertBatch,shakeitem1.reserved1,shakeitem1.reserved2,shakeitem1.reserved3,shakeitem1.reserved4,shakeitem1.type,shakeitem1.lvbuffer,shakeitem1.regionCode,shakeitem1.snsFlag,shakeitem1.sns_bgurl from shakeitem1   where type = ? order by shakeItemID desc ", "4");
        gkVar.f212934c = new ArrayList();
        while (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
            eq3.r rVar = new eq3.r();
            rVar.convertFrom(cursorRawQuery);
            ((ArrayList) gkVar.f212934c).add(v.b(rVar.field_lvbuffer, 0L));
        }
        if (cursorRawQuery == null) {
            return false;
        }
        cursorRawQuery.close();
        return false;
    }
}
