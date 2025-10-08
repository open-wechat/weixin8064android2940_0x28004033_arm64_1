package pm1;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.card.sharecard.model.ShareCardInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.r9;
import gm1.t0;

/* loaded from: classes13.dex */
public class k extends r9 {

    /* renamed from: o */
    public int f328754o;

    /* renamed from: p */
    public cm1.k f328755p;

    /* renamed from: q */
    public int f328756q;

    /* renamed from: r */
    public long f328757r;

    /* renamed from: s */
    public long f328758s;

    public k(Context context) {
        super(context, new ShareCardInfo());
        this.f328754o = 0;
        this.f328756q = -1;
        this.f328757r = 0L;
        this.f328758s = 0L;
        r(true);
        this.f328755p = new u(context, this);
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        ShareCardInfo shareCardInfo = (ShareCardInfo) obj;
        if (shareCardInfo == null) {
            shareCardInfo = new ShareCardInfo();
        }
        if (cursor.isClosed()) {
            m2.e("MicroMsg.ShareCardAdatper", "cursor is closed!", null);
        } else {
            shareCardInfo.convertFrom(cursor);
        }
        return shareCardInfo;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        return this.f328755p.a(i16, view, viewGroup, (ShareCardInfo) getItem(i16));
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        c();
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        String str;
        Cursor cursorJ;
        this.f328757r = System.currentTimeMillis();
        if (this.f328756q == -1) {
            om1.i iVarSa = t0.Sa();
            iVarSa.getClass();
            StringBuilder sb6 = new StringBuilder("select * from ShareCardInfo");
            sb6.append(" where (status=0 OR status=5)");
            sb6.append(" order by status asc , share_time desc");
            cursorJ = iVarSa.f320873d.j(sb6.toString(), null);
        } else {
            om1.i iVarSa2 = t0.Sa();
            int i16 = this.f328756q;
            iVarSa2.getClass();
            StringBuilder sb7 = new StringBuilder(" where ( status=0) ");
            if (i16 == 1) {
                sb7.append(" AND  (");
                sb7.append(iVarSa2.G0(1));
                sb7.append(" categoryType= '10' ) ");
            } else if (i16 == 2) {
                sb7.append(" AND ( (");
                sb7.append(iVarSa2.G0(1));
                sb7.append(" categoryType= '10' )  OR (");
                sb7.append(iVarSa2.G0(2));
                sb7.append(" categoryType= '0' )  )");
            } else if (i16 != 3) {
                if (i16 == 4) {
                    sb7.append(" AND 1 != 1 ");
                }
                str = "";
                cursorJ = iVarSa2.f320873d.j("select * from ShareCardInfo" + sb7.toString() + str, null);
            } else {
                sb7.append(" AND  (");
                sb7.append(iVarSa2.G0(2));
                sb7.append(" categoryType= '0' ) ");
            }
            str = " order by categoryType desc , itemIndex asc";
            cursorJ = iVarSa2.f320873d.j("select * from ShareCardInfo" + sb7.toString() + str, null);
        }
        if (cursorJ != null) {
            this.f328754o = cursorJ.getCount();
            m2.j("MicroMsg.ShareCardAdatper", "resetCursor showType %s, card count:%s", Integer.valueOf(this.f328756q), Integer.valueOf(this.f328754o));
        } else {
            m2.e("MicroMsg.ShareCardAdatper", "resetCursor cursor is null, showType %s", Integer.valueOf(this.f328756q));
        }
        s(cursorJ);
        this.f328758s = System.currentTimeMillis();
        notifyDataSetChanged();
    }
}
