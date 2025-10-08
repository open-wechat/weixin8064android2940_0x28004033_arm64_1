package jl4;

import android.content.res.Resources;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.a7;
import ht4.e0;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class a extends a7 {

    /* renamed from: m2, reason: collision with root package name */
    public static final e0 f280922m2 = a7.initAutoDBInfo(a.class);

    /* renamed from: n2, reason: collision with root package name */
    public static final List f280923n2 = Arrays.asList("_cn", "_hk", "_tw", "_en");

    /* renamed from: l2, reason: collision with root package name */
    public final Map f280924l2 = new HashMap();

    public final String D0(String str) throws NoSuchFieldException, Resources.NotFoundException {
        String strY0 = y0(str + "Key_android");
        if (!TextUtils.isEmpty(strY0)) {
            String string = a3.f181964e.getString(a3.f181964e.getIdentifier(strY0, "string", a3.f181961b));
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        }
        String strF = k2.f(a3.f181960a);
        return k2.l() ? E0(str, "_cn") : "zh_HK".equals(strF) ? E0(str, "_hk") : "zh_TW".equals(strF) ? E0(str, "_tw") : E0(str, "_en");
    }

    public final String E0(String str, String str2) throws NoSuchFieldException {
        String strY0 = y0(str + str2);
        if (!TextUtils.isEmpty(strY0)) {
            return strY0;
        }
        Iterator it = f280923n2.iterator();
        while (it.hasNext()) {
            String strY02 = y0(str + ((String) it.next()));
            if (!TextUtils.isEmpty(strY02)) {
                return strY02;
            }
        }
        return "";
    }

    public boolean F0() {
        return isValid() && System.currentTimeMillis() / 1000 >= this.field_endtime;
    }

    public boolean G0() {
        int i16;
        return I0() && ((i16 = this.field_Switch) == 2 || i16 == 1);
    }

    public boolean I0() {
        return isValid() && System.currentTimeMillis() / 1000 >= this.field_starttime && System.currentTimeMillis() / 1000 < this.field_endtime;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return ((a) obj).field_LabsAppId.equals(this.field_LabsAppId);
        }
        return false;
    }

    @Override // gl.a7, ht4.f0
    public e0 getDBInfo() {
        return f280922m2;
    }

    public int hashCode() {
        return this.field_LabsAppId.hashCode();
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.field_LabsAppId) || this.field_LabsAppId.equals("labs1de6f3")) ? false : true;
    }

    public String toString() {
        return "[appid " + this.field_LabsAppId + ",title " + this.field_Title_cn + ", exptId " + this.field_expId + "]";
    }

    public final String y0(String str) throws NoSuchFieldException {
        Map map = this.f280924l2;
        Field field = (Field) ((HashMap) map).get(str);
        if (field == null) {
            try {
                field = a.class.getField(str);
                ((HashMap) map).put(str, field);
            } catch (NoSuchFieldException e16) {
                boolean z16 = x8.f182599a;
                m2.s("LabAppInfo", c4.c(e16), null);
            }
        }
        if (field == null) {
            return "";
        }
        try {
            return (String) field.get(this);
        } catch (IllegalAccessException e17) {
            boolean z17 = x8.f182599a;
            m2.s("LabAppInfo", c4.c(e17), null);
            return "";
        }
    }
}
