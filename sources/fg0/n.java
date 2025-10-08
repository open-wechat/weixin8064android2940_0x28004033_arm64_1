package fg0;

import com.tencent.mm.sdk.platformtools.z;
import gl.ia;
import gl.o6;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f228928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f228929e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f228930f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f228931g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f228932h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o f228933i;

    public n(o oVar, String str, boolean z16, String str2, int i16, String str3) {
        this.f228933i = oVar;
        this.f228928d = str;
        this.f228929e = z16;
        this.f228930f = str2;
        this.f228931g = i16;
        this.f228932h = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strSubstring = this.f228930f;
        if (strSubstring == null) {
            strSubstring = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        o oVar = this.f228933i;
        HashSet hashSet = oVar.f228934a.f228942a;
        int i16 = this.f228931g;
        if (hashSet.contains(Integer.valueOf(i16))) {
            if (strSubstring.endsWith("\u5e02")) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(jCurrentTimeMillis));
            int i17 = calendar.get(11);
            int i18 = calendar.get(7);
            ia iaVar = new ia();
            String str = this.f228928d;
            iaVar.field_snsid = str;
            iaVar.field_owner = this.f228932h;
            iaVar.field_type = i16;
            iaVar.field_weishang = this.f228929e ? 1 : 0;
            iaVar.field_city = strSubstring;
            iaVar.field_timestamp = jCurrentTimeMillis;
            iaVar.field_hourOfDay = i17;
            iaVar.field_dayOfWeek = i18;
            iaVar.field_action = 11;
            oVar.f228934a.f228943b.R0(iaVar);
            if (i16 == 15) {
                oVar.f228934a.getClass();
                wf0.d dVarA = wf0.c.a();
                if (dVarA.x0("MomentVideo", str) != null) {
                    return;
                }
                o6 o6Var = new o6();
                o6Var.field_happen_time = System.currentTimeMillis();
                o6Var.field_type = "MomentVideo";
                o6Var.field_id = str;
                o6Var.field_version = Integer.parseInt(z.f182622g.replace("0x", ""), 16);
                dVarA.insert(o6Var);
                pg0.b.b("MomentVideo", 101);
                qf0.e eVar = new qf0.e("MomentVideo", str);
                eVar.f336421d = System.currentTimeMillis();
                eVar.a();
            }
        }
    }
}
