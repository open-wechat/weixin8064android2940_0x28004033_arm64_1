package com.tencent.mm.plugin.ipcall.model;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes8.dex */
public class j {

    /* renamed from: d */
    public static j f134000d;

    /* renamed from: a */
    public ArrayList f134001a = new ArrayList();

    /* renamed from: b */
    public final ArrayList f134002b = new ArrayList();

    /* renamed from: c */
    public boolean f134003c = false;

    public static j a() {
        if (f134000d == null) {
            f134000d = new j();
        }
        return f134000d;
    }

    public void b(boolean z16) {
        z7 z7VarA;
        z2 z2VarO;
        if (!this.f134003c || z16) {
            d();
            InputStream inputStreamE = null;
            try {
                try {
                    z7VarA = z7.a(vj0.b.e() + "ipcallCountryCodeConfig.cfg");
                    String str = z7VarA.f199965f;
                    if (str != null) {
                        String strK = e8.k(str, false, false);
                        if (!str.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    z2VarO = a3.f199467a.o(z7VarA, null);
                } catch (Exception e16) {
                    m2.n("MicroMsg.IPCallCountryCodeConfig", e16, "", new Object[0]);
                    m2.e("MicroMsg.IPCallCountryCodeConfig", "initConfig error: %s", e16.getMessage());
                }
                if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                    this.f134003c = true;
                    Pattern pattern = e8.f199603a;
                    return;
                }
                inputStreamE = w6.E(z7VarA, a3.f199467a.o(z7VarA, z2VarO));
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamE));
                String str2 = "";
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    str2 = str2 + line;
                }
                c(str2);
                this.f134003c = true;
            } finally {
                e8.c(null);
            }
        }
    }

    public final void c(String str) throws JSONException {
        if (x8.K0(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("restriction");
            jSONArray.length();
            ArrayList arrayList = this.f134002b;
            arrayList.clear();
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                arrayList.add(Integer.valueOf(jSONArray.getInt(i16)));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.IPCallCountryCodeConfig", e16, "", new Object[0]);
            m2.e("MicroMsg.IPCallCountryCodeConfig", "initConfigFromContent error: %s", e16.getMessage());
        }
    }

    public final void d() {
        bz2.k kVarYa = r.ya();
        kVarYa.getClass();
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = kVarYa.f18740d.a("SELECT IPCallPopularCountry.countryCode,IPCallPopularCountry.callTimeCount,IPCallPopularCountry.lastCallTime FROM IPCallPopularCountry   ORDER BY IPCallPopularCountry.callTimeCount DESC,IPCallPopularCountry.lastCallTime DESC", null, 2);
        if (cursorA != null && cursorA.moveToFirst()) {
            new ArrayList();
            do {
                bz2.i iVar = new bz2.i();
                iVar.convertFrom(cursorA);
                arrayList.add(Integer.valueOf(iVar.field_countryCode));
            } while (cursorA.moveToNext());
        }
        if (cursorA != null) {
            cursorA.close();
        }
        if (arrayList.size() > 0) {
            this.f134001a = arrayList;
            return;
        }
        this.f134001a.clear();
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("WeChatOutTopCountryCode");
        if (x8.K0(strD)) {
            return;
        }
        String[] strArrSplit = strD.trim().split(",");
        int length = strArrSplit.length;
        try {
            for (String str : strArrSplit) {
                Integer numValueOf = Integer.valueOf(x8.O(str, 0));
                this.f134001a.add(numValueOf);
                r.ya().x0(numValueOf.intValue(), length);
                length--;
            }
        } catch (NumberFormatException e16) {
            m2.e("MicroMsg.IPCallCountryCodeConfig", "initPopularCountryFromDynamicConfig error: %s", e16.getMessage());
        }
    }

    public boolean e(int i16) {
        if (!this.f134003c) {
            b(false);
        }
        ArrayList arrayList = this.f134002b;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        return arrayList.contains(Integer.valueOf(i16));
    }
}
