package h43;

import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVPlayer;

/* loaded from: classes7.dex */
public class z extends ht4.q0 {

    /* renamed from: e */
    public static final String[] f259067e = {"CREATE TABLE IF NOT EXISTS massendinfo ( clientid text  PRIMARY KEY , status int  , createtime long  , lastmodifytime long  , filename text  , thumbfilename text  , tolist text  , tolistcount int  , msgtype int  , mediatime int  , datanetoffset int  , datalen int  , thumbnetoffset int  , thumbtotallen int  , reserved1 int  , reserved2 int  , reserved3 text  , reserved4 text  ) ", "CREATE INDEX IF NOT EXISTS  massendinfostatus_index ON massendinfo ( status )"};

    /* renamed from: d */
    public final xu4.a0 f259068d;

    public z(xu4.a0 a0Var) {
        this.f259068d = a0Var;
    }

    public int G0(long j16) {
        Cursor cursorA = this.f259068d.a("SELECT count(*) FROM massendinfo WHERE createtime >= " + j16, null, 0);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        m2.j("MicroMsg.MasSendInfoStorage", "getMoreThanCreateTimeCount %s return %s ", Long.valueOf(j16), Integer.valueOf(i16));
        cursorA.close();
        return i16;
    }

    public y e0(String str, String str2, int i16, int i17) {
        if (!w6.k(str)) {
            return null;
        }
        String strA = f0.a();
        int iA = com.tencent.mm.sdk.platformtools.l.a(str);
        String strG = rj.k.g((str + System.currentTimeMillis()).getBytes());
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str);
        if (i17 != 0 || (com.tencent.mm.modelimage.f.a(str) && (optionsJ0 == null || (optionsJ0.outHeight <= 960 && optionsJ0.outWidth <= 960)))) {
            w6.a(strA + strG + ResourcesUtils.JPG, w6.O(str, 0, -1));
        } else {
            if (!com.tencent.mm.sdk.platformtools.x.t(str, TAVPlayer.VIDEO_PLAYER_HEIGHT, TAVPlayer.VIDEO_PLAYER_HEIGHT, Bitmap.CompressFormat.JPEG, 70, strA, strG)) {
                return null;
            }
            w6.Q(strA, strG, strG + ResourcesUtils.JPG);
        }
        String str3 = strG + ResourcesUtils.JPG;
        if (i17 == 0 && iA != 0) {
            if (!com.tencent.mm.sdk.platformtools.x.u0(strA + str3, iA, Bitmap.CompressFormat.JPEG, 90, strA + (strG + ResourcesUtils.JPG))) {
                return null;
            }
        }
        String strG2 = rj.k.g((str3 + System.currentTimeMillis()).getBytes());
        if (!com.tencent.mm.sdk.platformtools.x.t(strA + str3, 120, 120, Bitmap.CompressFormat.JPEG, 90, strA, strG2)) {
            return null;
        }
        y yVar = new y();
        yVar.f259055o = 3;
        yVar.f259053m = str2;
        yVar.f259054n = i16;
        yVar.f259052i = strG2;
        yVar.f259051h = str3;
        return yVar;
    }

    public y q0(String str) {
        StringBuilder sb6 = new StringBuilder("select massendinfo.clientid,massendinfo.status,massendinfo.createtime,massendinfo.lastmodifytime,massendinfo.filename,massendinfo.thumbfilename,massendinfo.tolist,massendinfo.tolistcount,massendinfo.msgtype,massendinfo.mediatime,massendinfo.datanetoffset,massendinfo.datalen,massendinfo.thumbnetoffset,massendinfo.thumbtotallen,massendinfo.reserved1,massendinfo.reserved2,massendinfo.reserved3,massendinfo.reserved4 from massendinfo   where massendinfo.clientid = \"");
        String str2 = "" + str;
        x8.n(str2);
        sb6.append(str2);
        sb6.append("\"");
        y yVar = null;
        Cursor cursorA = this.f259068d.a(sb6.toString(), null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            yVar = new y();
            yVar.b(cursorA);
        }
        cursorA.close();
        return yVar;
    }

    public y s0(String str) {
        StringBuilder sb6 = new StringBuilder("select massendinfo.clientid,massendinfo.status,massendinfo.createtime,massendinfo.lastmodifytime,massendinfo.filename,massendinfo.thumbfilename,massendinfo.tolist,massendinfo.tolistcount,massendinfo.msgtype,massendinfo.mediatime,massendinfo.datanetoffset,massendinfo.datalen,massendinfo.thumbnetoffset,massendinfo.thumbtotallen,massendinfo.reserved1,massendinfo.reserved2,massendinfo.reserved3,massendinfo.reserved4 from massendinfo   where massendinfo.reserved3 = \"");
        String str2 = "" + str;
        x8.n(str2);
        sb6.append(str2);
        sb6.append("\"");
        y yVar = null;
        Cursor cursorA = this.f259068d.a(sb6.toString(), null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            yVar = new y();
            yVar.b(cursorA);
        }
        cursorA.close();
        return yVar;
    }

    public Cursor t0(int i16) {
        return this.f259068d.a("select massendinfo.clientid,massendinfo.status,massendinfo.createtime,massendinfo.lastmodifytime,massendinfo.filename,massendinfo.thumbfilename,massendinfo.tolist,massendinfo.tolistcount,massendinfo.msgtype,massendinfo.mediatime,massendinfo.datanetoffset,massendinfo.datalen,massendinfo.thumbnetoffset,massendinfo.thumbtotallen,massendinfo.reserved1,massendinfo.reserved2,massendinfo.reserved3,massendinfo.reserved4 from massendinfo   ORDER BY createtime ASC  LIMIT " + i16 + " offset (SELECT count(*) FROM massendinfo ) -" + i16, null, 0);
    }

    public String x0(y yVar) {
        int i16 = yVar.f259055o;
        if (i16 == 1) {
            return yVar.d();
        }
        if (i16 == 3) {
            return a3.f181960a.getResources().getString(R.string.xd);
        }
        if (i16 == 34) {
            return a3.f181960a.getResources().getString(R.string.zm);
        }
        if (i16 == 43) {
            return a3.f181960a.getResources().getString(R.string.zi);
        }
        if (i16 == 47) {
            return a3.f181960a.getResources().getString(R.string.tf);
        }
        if (i16 != 49) {
            return a3.f181960a.getResources().getString(R.string.bex);
        }
        int i17 = rn0.q.u(yVar.d()).f347435i;
        return (i17 == 51 || i17 == 129) ? a3.f181960a.getResources().getString(R.string.ux) : yVar.d();
    }
}
