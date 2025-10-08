package om1;

import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.plugin.card.sharecard.model.ShareCardInfo;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class i extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f320872e = {l0.getCreateSQLs(ShareCardInfo.f89311l1, "ShareCardInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f320873d;

    public i(i0 i0Var) {
        super(i0Var, ShareCardInfo.f89311l1, "ShareCardInfo", null);
        this.f320873d = i0Var;
    }

    public final String G0(int i16) {
        StringBuilder sb6 = new StringBuilder();
        ArrayList arrayListE = nm1.f.e(i16);
        if (arrayListE == null || arrayListE.size() <= 0) {
            return "";
        }
        sb6.append(" (");
        for (int i17 = 0; i17 < arrayListE.size(); i17++) {
            if (i17 != 0) {
                sb6.append(" OR ");
            }
            sb6.append("card_id");
            sb6.append(" = '" + ((String) arrayListE.get(i17)) + "' ");
        }
        sb6.append(") AND ");
        return sb6.toString();
    }

    public int O0(String str) {
        m2.j("MicroMsg.ShareCardInfoStorage", "getNormalCount()", null);
        StringBuilder sb6 = new StringBuilder(" where ( status=0) ");
        sb6.append(" AND (card_tp_id = '" + str + "' )");
        StringBuilder sb7 = new StringBuilder("select count(*) from ShareCardInfo");
        sb7.append(sb6.toString());
        Cursor cursorA = this.f320873d.a(sb7.toString(), null, 2);
        if (cursorA == null) {
            m2.j("MicroMsg.ShareCardInfoStorage", "getNormalCount(), cursor == null", null);
            return 0;
        }
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public String R0(String str) {
        m2.j("MicroMsg.ShareCardInfoStorage", "queryCardIdByCardtpId()", null);
        StringBuilder sb6 = new StringBuilder(" where ( status=0) ");
        sb6.append(" AND (card_tp_id = '" + str + "' )");
        sb6.append(" order by share_time desc  limit 1");
        Cursor cursorA = this.f320873d.a("select ShareCardInfo.card_id from ShareCardInfo" + sb6.toString(), null, 2);
        if (cursorA == null) {
            m2.j("MicroMsg.ShareCardInfoStorage", "queryCardIdByCardtpId(), cursor == null", null);
            return "";
        }
        int columnIndex = cursorA.getColumnIndex("card_id");
        if (columnIndex == -1) {
            m2.j("MicroMsg.ShareCardInfoStorage", "queryCardIdByCardtpId(), index is wrong", null);
            cursorA.close();
            return "";
        }
        String string = cursorA.moveToFirst() ? cursorA.getString(columnIndex) : "";
        cursorA.close();
        return string;
    }

    public ArrayList S0(String str, int i16) {
        m2.j("MicroMsg.ShareCardInfoStorage", "queryNameByCardtpId(), limit is " + i16, null);
        StringBuilder sb6 = new StringBuilder(" where ( status=0) ");
        sb6.append(" AND (card_tp_id = '" + str + "' )");
        sb6.append(" order by share_time desc ");
        sb6.append(" limit " + i16);
        Cursor cursorA = this.f320873d.a("select ShareCardInfo.from_username from ShareCardInfo" + sb6.toString(), null, 2);
        if (cursorA == null) {
            m2.j("MicroMsg.ShareCardInfoStorage", "queryNameByCardtpId(), cursor == null", null);
            return null;
        }
        int columnIndex = cursorA.getColumnIndex("from_username");
        if (columnIndex == -1) {
            m2.j("MicroMsg.ShareCardInfoStorage", "queryNameByCardtpId(), index is wrong", null);
            cursorA.close();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            String string = cursorA.getString(columnIndex);
            if (TextUtils.isEmpty(string) || arrayList.contains(string)) {
                m2.e("MicroMsg.ShareCardInfoStorage", "the field_from_username is empty or username is added!, the card id is " + str, null);
            } else {
                arrayList.add(string);
            }
            if (arrayList.size() >= i16) {
                break;
            }
        }
        cursorA.close();
        return arrayList;
    }

    public String d1(String str, String str2) {
        m2.j("MicroMsg.ShareCardInfoStorage", "queryNewCardIdByCardtpId()", null);
        StringBuilder sb6 = new StringBuilder(" where ( status=0) ");
        sb6.append(" AND (card_tp_id = '" + str2 + "' )");
        sb6.append(" order by share_time desc  limit 2");
        Cursor cursorA = this.f320873d.a("select ShareCardInfo.card_id from ShareCardInfo" + sb6.toString(), null, 2);
        String string = "";
        if (cursorA == null) {
            m2.j("MicroMsg.ShareCardInfoStorage", "queryNewCardIdByCardtpId(), cursor == null", null);
            return "";
        }
        int columnIndex = cursorA.getColumnIndex("card_id");
        if (columnIndex == -1) {
            m2.j("MicroMsg.ShareCardInfoStorage", "queryNewCardIdByCardtpId(), index is wrong", null);
            cursorA.close();
            return "";
        }
        while (cursorA.moveToNext()) {
            string = cursorA.getString(columnIndex);
            if (str != null && !str.equals(string)) {
                break;
            }
        }
        cursorA.close();
        return string;
    }

    public boolean e1(ArrayList arrayList, int i16) {
        StringBuilder sb6 = new StringBuilder(" where ( status=0)  AND (");
        if (arrayList != null && arrayList.size() > 0) {
            for (int i17 = 0; i17 < arrayList.size(); i17++) {
                if (i17 != 0) {
                    sb6.append(" OR ");
                }
                sb6.append("card_tp_id");
                sb6.append(" = '" + ((String) arrayList.get(i17)) + "' ");
            }
            sb6.append(") AND (");
        }
        sb6.append("categoryType");
        sb6.append(" = '" + i16 + "'");
        sb6.append(")");
        boolean zI = this.f320873d.i("ShareCardInfo", "update ShareCardInfo set categoryType = '0' , itemIndex = '0' " + sb6.toString());
        m2.j("MicroMsg.ShareCardInfoStorage", "resetCategoryInfo updateRet is " + (zI ? 1 : 0), null);
        return zI;
    }

    public boolean g1(String str, int i16, int i17) {
        StringBuilder sb6 = new StringBuilder(" where ( status=0) ");
        sb6.append(" AND (card_tp_id = '" + str + "' )");
        boolean zI = this.f320873d.i("ShareCardInfo", "update ShareCardInfo set categoryType = '" + i16 + "', itemIndex = '" + i17 + "' " + sb6.toString());
        StringBuilder sb7 = new StringBuilder("updateCategoryInfo updateRet is ");
        sb7.append(zI ? 1 : 0);
        m2.j("MicroMsg.ShareCardInfoStorage", sb7.toString(), null);
        return zI;
    }

    public ShareCardInfo x0(String str) {
        ShareCardInfo shareCardInfo = new ShareCardInfo();
        shareCardInfo.field_card_id = str;
        if (super.get(shareCardInfo, new String[0])) {
            return shareCardInfo;
        }
        return null;
    }
}
