package gm1;

import android.database.Cursor;
import com.tencent.mm.plugin.card.model.CardInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes8.dex */
public class e extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f254397e = {ht4.l0.getCreateSQLs(CardInfo.f89305u1, "UserCardInfo"), "CREATE INDEX IF NOT EXISTS  stickyIndexIndex ON UserCardInfo ( stickyIndex ) "};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f254398d;

    public e(ht4.i0 i0Var) {
        super(i0Var, CardInfo.f89305u1, "UserCardInfo", null);
        this.f254398d = i0Var;
    }

    public CardInfo G0(String str) {
        CardInfo cardInfo = new CardInfo();
        cardInfo.field_card_id = str;
        if (super.get(cardInfo, new String[0])) {
            return cardInfo;
        }
        return null;
    }

    public Cursor x0(r rVar) {
        String str = "update UserCardInfo set stickyIndex=0, stickyEndTime=0 where stickyIndex>0 and (" + x8.i1() + ">stickyEndTime and stickyEndTime<>0)";
        ht4.i0 i0Var = this.f254398d;
        i0Var.i("UserCardInfo", str);
        StringBuilder sb6 = new StringBuilder("select * from UserCardInfo");
        switch (rVar) {
            case NORMAL_TYPE:
                sb6.append(" where (status=0 OR status=5)");
                break;
            case INVALID_TYPE:
                sb6.append(" where (status=1 OR status=2 OR status=3 OR status=4 OR status=6)");
                break;
            case CAN_GIFT_TYPE:
                sb6.append(" where (status=0 OR status=5) and (block_mask= '1' OR block_mask= '0' )");
                break;
            case GENERAL_TYPE:
                sb6.append(" where (status=0 OR status=5) AND card_type!=10");
                break;
            case MEMBER_CARD_TYPE:
            case HOME_MEMBER_CARD_TYPE:
                sb6.append(" where (status=0 OR status=5) AND card_type=10");
                break;
            case GENERAL_WITHOUT_INVOICE_TYPE:
                sb6.append(" where (status=0 OR status=5) AND card_type!=10 AND card_type!=30");
                break;
        }
        sb6.append(" order by stickyIndex desc, status asc , updateTime desc");
        if (rVar == r.HOME_MEMBER_CARD_TYPE) {
            int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_CARD_HOME_PAGE_CARD_NUM_INT_SYNC, 3)).intValue();
            sb6.append(" LIMIT ");
            sb6.append(iIntValue);
        }
        return i0Var.j(sb6.toString(), null);
    }
}
