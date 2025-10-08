package mv0;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import gl.d4;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class j0 extends ht4.q0 implements dx.p {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f307258e = {"CREATE TABLE IF NOT EXISTS packageinfo ( id int  PRIMARY KEY, version int  , name text  , size int  , packname text  , status int  , reserved1 text  , reserved2 text  , reserved3 int  , reserved4 int  ) ", "CREATE TABLE IF NOT EXISTS packageinfo2 ( localId text  PRIMARY KEY , id int  , version int  , name text  , size int  , packname text  , status int  , type int  , reserved1 text  , reserved2 text  , reserved3 int  , reserved4 int  ) "};

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f307259d;

    public j0(xu4.a0 a0Var) {
        this.f307259d = a0Var;
    }

    public i0 G0(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder("select packageinfo2.localId,packageinfo2.id,packageinfo2.version,packageinfo2.name,packageinfo2.size,packageinfo2.packname,packageinfo2.status,packageinfo2.type,packageinfo2.reserved1,packageinfo2.reserved2,packageinfo2.reserved3,packageinfo2.reserved4 from packageinfo2   where packageinfo2.id = \"");
        String str = "" + i16;
        x8.n(str);
        sb6.append(str);
        sb6.append("\" and packageinfo2.type = \"");
        String str2 = "" + i17;
        x8.n(str2);
        sb6.append(str2);
        sb6.append("\"");
        i0 i0Var = null;
        Cursor cursorA = this.f307259d.a(sb6.toString(), null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            i0Var = new i0();
            i0Var.a(cursorA);
        }
        cursorA.close();
        return i0Var;
    }

    public i0[] O0(int i16) {
        Cursor cursorA = this.f307259d.a("select packageinfo2.localId,packageinfo2.id,packageinfo2.version,packageinfo2.name,packageinfo2.size,packageinfo2.packname,packageinfo2.status,packageinfo2.type,packageinfo2.reserved1,packageinfo2.reserved2,packageinfo2.reserved3,packageinfo2.reserved4 from packageinfo2   where packageinfo2.type=" + i16, null, 2);
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            i0 i0Var = new i0();
            i0Var.a(cursorA);
            arrayList.add(i0Var);
        }
        cursorA.close();
        return (i0[]) arrayList.toArray(new i0[arrayList.size()]);
    }

    public boolean R0(i0 i0Var) {
        if (i0Var == null) {
            return false;
        }
        i0Var.f307254l = -1;
        if (((int) this.f307259d.y("packageinfo2", d4.COL_LOCALID, i0Var.b(), false)) == -1) {
            return false;
        }
        doNotify();
        return true;
    }

    public void S0(int i16, int i17) {
        w6.h(gs1.a.a() + t0(i16, i17));
        i0 i0VarG0 = G0(i16, i17);
        if (i0VarG0 != null) {
            i0VarG0.f307248f = 5;
            r0.fa().d1(i0VarG0);
        }
    }

    public boolean d1(i0 i0Var) {
        nh5.a.g(null, i0Var != null);
        ContentValues contentValuesB = i0Var.b();
        if (contentValuesB.size() > 0) {
            if (this.f307259d.e("packageinfo2", contentValuesB, "id= ? and type =?", new String[]{i0Var.f307243a + "", i0Var.f307249g + ""}) > 0) {
                doNotify();
                return true;
            }
        }
        doNotify();
        return false;
    }

    public boolean e0(int i16) {
        boolean zI = this.f307259d.i("packageinfo2", "update packageinfo2 set status = 2 where status = 1 and type = " + i16 + ";");
        doNotify();
        return zI;
    }

    public boolean q0(int i16) {
        if (this.f307259d.delete("packageinfo2", "type =?", new String[]{"" + i16}) <= 0) {
            return false;
        }
        doNotify();
        return true;
    }

    public String s0(String str, boolean z16) {
        m2.j("MicroMsg.PackageInfoStorage", "genCustomChattingBgPath() called with: username = [" + str + "], portrait = [" + z16 + "]", null);
        if (z16) {
            return gs1.a.a() + str + "_chatting_bg_vertical.jpg";
        }
        return gs1.a.a() + str + "_chatting_bg_horizontal.jpg";
    }

    public String t0(int i16, int i17) {
        if (i17 == 1) {
            return i16 + "_session_bg.zip";
        }
        if (i17 == 2) {
            return i16 + "_emoji_art.temp";
        }
        if (i17 == 5) {
            return "brand_i18n.apk";
        }
        if (i17 == 7) {
            return i16 + "_configlist.cfg";
        }
        if (i17 == 9) {
            return "_speex_upload.cfg";
        }
        if (i17 == 12) {
            return "_rcpt_addr";
        }
        if (i17 == 23) {
            return "permissioncfg.cfg";
        }
        if (i17 == 26) {
            return "ipcallCountryCodeConfig.cfg";
        }
        if (i17 == 36) {
            return i16 + "_sensewhere.xml";
        }
        switch (i17) {
            case 18:
                return G0(i16, i17).f307244b + "_feature.zip";
            case 19:
                return "_report_reason.temp";
            case 20:
                return "_pluginDesc.cfg";
            case 21:
                return "_trace_config.cfg";
            default:
                return "";
        }
    }

    public String x0(int i16, int i17) {
        if (i17 != 1) {
            if (i17 != 18) {
                return "";
            }
            return gs1.a.a() + t0(i16, i17).replace(".zip", "");
        }
        String str = gs1.a.a() + i16 + "_session_bg/";
        try {
            z7 z7VarA = z7.a(str);
            boolean zB = false;
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (z2VarO.a()) {
                zB = z2VarO.f199952a.B(z2VarO.f199953b);
            }
            if (!zB) {
                z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.PackageInfoStorage", "exception:%s", c4.c(e16));
            m2.e("MicroMsg.PackageInfoStorage", "can not create dir, dir = " + str, null);
        }
        return str;
    }
}
