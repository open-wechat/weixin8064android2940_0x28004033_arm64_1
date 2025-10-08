package vj;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.Calendar;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o extends gl.f1 implements yt.t2 {

    /* renamed from: p0 */
    public List f383249p0;

    /* renamed from: x0 */
    public n f383250x0;

    /* renamed from: y0 */
    public static final ht4.e0 f383248y0 = gl.f1.initAutoDBInfo(o.class);

    /* renamed from: l1 */
    public static int f383246l1 = 0;

    /* renamed from: p1 */
    public static n f383247p1 = null;

    public boolean D0() {
        return (this.field_brandFlag & 4) != 0;
    }

    public List E0() {
        List list = this.f383249p0;
        if (list != null) {
            return list;
        }
        this.f383249p0 = new LinkedList();
        String str = this.field_brandInfo;
        if (str == null || str.length() == 0) {
            return this.f383249p0;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(this.field_brandInfo).optJSONArray("urls");
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                d dVar = new d();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                dVar.f382991a = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                dVar.f382993c = jSONObjectOptJSONObject.optString("url");
                dVar.f382992b = jSONObjectOptJSONObject.optString("title_key");
                dVar.f382994d = jSONObjectOptJSONObject.optString("description");
                this.f383249p0.add(dVar);
            }
        } catch (Exception e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizInfo", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
        }
        return this.f383249p0;
    }

    public long F0() {
        g gVarD;
        J0();
        n nVar = this.f383250x0;
        if (nVar != null && (gVarD = nVar.d()) != null) {
            long j16 = gVarD.f383064e;
            if (j16 != 0) {
                return j16;
            }
        }
        return 0L;
    }

    public String G0() {
        String str;
        try {
            str = K0(false).d().f383060a;
        } catch (NullPointerException unused) {
            str = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizInfo", "check father: %s, %s", this.field_username, str);
        }
        return str;
    }

    public String I0() {
        g gVarD;
        String str;
        J0();
        n nVar = this.f383250x0;
        if (nVar == null || (gVarD = nVar.d()) == null || (str = gVarD.f383062c) == null || str.isEmpty()) {
            return null;
        }
        return gVarD.f383062c;
    }

    public n J0() {
        return K0(false);
    }

    public n K0(boolean z16) {
        if (this.f383250x0 == null || z16) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.field_extInfo) || f383246l1 != this.field_extInfo.hashCode()) {
                if (com.tencent.mm.storage.d3.z4(this.field_username)) {
                    com.tencent.mm.sdk.platformtools.aa.a();
                }
                n nVarA = n.a(this.field_extInfo);
                this.f383250x0 = nVarA;
                f383247p1 = nVarA;
                String str = this.field_extInfo;
                if (str == null) {
                    str = "";
                }
                f383246l1 = str.hashCode();
            } else {
                this.f383250x0 = f383247p1;
            }
        }
        return this.f383250x0;
    }

    public boolean L0() {
        g gVarD;
        J0();
        n nVar = this.f383250x0;
        if (nVar == null || (gVarD = nVar.d()) == null) {
            return false;
        }
        boolean z16 = gVarD.f383061b == 1;
        if (z16) {
            int i16 = this.field_bitFlag;
            if (!((1 & i16) != 0)) {
                this.field_bitFlag = 1 | i16;
                ((nt0.n0) ((u6) bv4.n0.c(u6.class))).getClass();
                bu0.x2.Ka().replace(this);
            }
        }
        return z16;
    }

    public boolean O0() {
        J0();
        return this.field_type == 3;
    }

    public boolean P0() {
        J0();
        return this.field_type == 2;
    }

    public boolean Q0() {
        J0();
        int i16 = this.field_type;
        return i16 == 2 || i16 == 3;
    }

    public boolean R0() {
        J0();
        n nVar = this.f383250x0;
        if (nVar == null || nVar.d() == null) {
            return false;
        }
        boolean z16 = this.f383250x0.f383198k.f383061b == 2;
        if (z16) {
            int i16 = this.field_bitFlag;
            if (!((2 & i16) != 0)) {
                this.field_bitFlag = 2 | i16;
                ((nt0.n0) ((u6) bv4.n0.c(u6.class))).getClass();
                bu0.x2.Ka().replace(this);
            }
        }
        return z16;
    }

    public boolean S0() {
        J0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfo", "is report location, user %s %B", this.field_username, Boolean.valueOf(this.f383250x0.n()));
        return this.f383250x0.n();
    }

    public boolean V0() {
        J0();
        return this.field_type == 1;
    }

    public boolean W0() {
        J0();
        n nVar = this.f383250x0;
        if (nVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfo", "isShowUserName bizInfo.getExtInfo() null", null);
            return true;
        }
        if (nVar.h() != null) {
            return !this.f383250x0.h().f383180c;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfo", "isShowUserName bizInfo.getExtInfo().getRegisterSource() null", null);
        return true;
    }

    public boolean Y0() {
        J0();
        return this.field_type == 0;
    }

    public boolean Z0() {
        if (System.currentTimeMillis() - this.field_updateTime > 86400000) {
            return true;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        return this.field_updateTime < calendar.getTimeInMillis();
    }

    public boolean c1() {
        return (this.field_brandFlag & 1) == 0;
    }

    @Override // gl.f1, ht4.f0
    public void convertFrom(Cursor cursor) {
        super.convertFrom(cursor);
    }

    @Override // gl.f1, ht4.f0
    public ContentValues convertTo() {
        return super.convertTo();
    }

    @Override // gl.f1, ht4.f0
    public ht4.e0 getDBInfo() {
        return f383248y0;
    }

    public void y0() {
        J0();
        n nVar = this.f383250x0;
        JSONObject jSONObject = nVar.f383188a;
        if (jSONObject != null) {
            nVar.f383201n = jSONObject.optInt("ConnectorMsgType");
        }
        this.field_acceptType = nVar.f383201n;
        this.field_type = K0(false).i();
        if (L0()) {
            this.field_bitFlag |= 1;
        } else {
            this.field_bitFlag &= -2;
        }
    }
}
