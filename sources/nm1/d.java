package nm1;

import android.database.Cursor;
import com.tencent.mm.plugin.card.sharecard.model.ShareCardInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import gm1.t0;
import java.util.ArrayList;
import om1.i;
import om1.p;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f312731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q3 f312732e;

    public d(String str, q3 q3Var) {
        this.f312731d = str;
        this.f312732e = q3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList;
        m2.j("MicroMsg.ShareCardDataMgr", "begin to getShareUserInfo()", null);
        i iVarSa = t0.Sa();
        iVarSa.getClass();
        m2.j("MicroMsg.ShareCardInfoStorage", "getShareUserInfo()", null);
        StringBuilder sb6 = new StringBuilder(" where ( status=0) ");
        sb6.append(" AND (card_tp_id = '" + this.f312731d + "' )");
        sb6.append(" order by share_time desc ");
        Cursor cursorA = iVarSa.f320873d.a("select * from ShareCardInfo" + sb6.toString(), null, 2);
        if (cursorA == null) {
            m2.j("MicroMsg.ShareCardInfoStorage", "getShareUserInfo(), cursor == null", null);
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            while (cursorA.moveToNext()) {
                ShareCardInfo shareCardInfo = new ShareCardInfo();
                shareCardInfo.convertFrom(cursorA);
                if (arrayList2.contains(shareCardInfo.field_from_username)) {
                    p pVar = null;
                    int i16 = 0;
                    while (true) {
                        if (i16 >= arrayList.size()) {
                            i16 = 0;
                            break;
                        }
                        pVar = (p) arrayList.get(i16);
                        String str = shareCardInfo.field_from_username;
                        if (str != null && str.equals(pVar.f320894a)) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                    if (pVar != null) {
                        pVar.f320897d.add(0, shareCardInfo.field_card_id);
                        pVar.f320896c++;
                        arrayList.set(i16, pVar);
                    }
                } else {
                    p pVar2 = new p();
                    pVar2.f320895b = shareCardInfo.field_card_tp_id;
                    pVar2.f320894a = shareCardInfo.field_from_username;
                    ArrayList arrayList3 = new ArrayList();
                    pVar2.f320897d = arrayList3;
                    arrayList3.add(shareCardInfo.field_card_id);
                    pVar2.f320896c = 1;
                    arrayList.add(pVar2);
                    arrayList2.add(shareCardInfo.field_from_username);
                }
            }
            cursorA.close();
        }
        m2.j("MicroMsg.ShareCardDataMgr", "end to getShareUserInfo(), 1", null);
        if (arrayList == null || arrayList.size() == 0) {
            m2.e("MicroMsg.ShareCardDataMgr", "getShareUserInfo(), share_user_list is null", null);
            return;
        }
        if (arrayList.get(0) != null) {
            ((p) arrayList.get(0)).f320898e = true;
        }
        m2.j("MicroMsg.ShareCardDataMgr", "end to getShareUserInfo(), 2", null);
        this.f312732e.post(new c(this, arrayList));
    }
}
