package vi2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import java.util.LinkedList;
import wq4.mh5;
import wq4.q04;
import wq4.vr5;
import wq4.wk2;

/* loaded from: classes2.dex */
public final class a5 extends UIComponent {

    /* renamed from: d */
    public final String f382184d;

    /* renamed from: e */
    public vr5 f382185e;

    /* renamed from: f */
    public wk2 f382186f;

    /* renamed from: g */
    public String f382187g;

    /* renamed from: h */
    public String f382188h;

    /* renamed from: i */
    public int f382189i;

    /* renamed from: m */
    public String f382190m;

    /* renamed from: n */
    public String f382191n;

    /* renamed from: o */
    public int f382192o;

    /* renamed from: p */
    public final LinkedList f382193p;

    /* renamed from: q */
    public String f382194q;

    /* renamed from: r */
    public int f382195r;

    /* renamed from: s */
    public String f382196s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f382184d = "Finder.SdkShareUIC";
        this.f382187g = "";
        this.f382188h = "";
        this.f382190m = "";
        this.f382191n = "";
        this.f382192o = 4;
        this.f382193p = new LinkedList();
        this.f382194q = "";
        this.f382196s = "";
    }

    public final String B3() {
        String string;
        mh5 mh5Var;
        vr5 vr5Var = this.f382185e;
        if (vr5Var == null || (mh5Var = (mh5) vr5Var.getCustom(1)) == null || (string = mh5Var.getString(1)) == null) {
            wk2 wk2Var = this.f382186f;
            string = wk2Var != null ? wk2Var.getString(9) : null;
        }
        return string == null ? "" : string;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        mh5 mh5Var;
        super.onCreateBefore(bundle);
        vr5 vr5Var = new vr5();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_POST_FROM_SHARE");
        if (byteArrayExtra == null) {
            vr5Var = null;
        } else {
            try {
                vr5Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        this.f382185e = vr5Var;
        wk2 wk2Var = new wk2();
        byte[] byteArrayExtra2 = getIntent().getByteArrayExtra("KEY_REMOTE_MEDIA_POST_INFO");
        if (byteArrayExtra2 == null) {
            wk2Var = null;
        } else {
            try {
                wk2Var.parseFrom(byteArrayExtra2);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
            }
        }
        this.f382186f = wk2Var;
        this.f382187g = B3();
        int intExtra = getIntent().getIntExtra("KEY_POST_FROM_APP_SOURCE", 0);
        if (intExtra == 0) {
            wk2 wk2Var2 = this.f382186f;
            intExtra = wk2Var2 != null ? wk2Var2.getInteger(10) : 0;
        }
        this.f382189i = intExtra;
        String stringExtra = getIntent().getStringExtra("KEY_MIAOJIAN_EXTINFO");
        if (stringExtra == null) {
            wk2 wk2Var3 = this.f382186f;
            stringExtra = wk2Var3 != null ? wk2Var3.getString(11) : null;
            if (stringExtra == null) {
                stringExtra = "";
            }
        }
        this.f382188h = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("KEY_POST_REMOTE_URL");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f382190m = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("KEY_POST_FROM_APP_PARAMJSON");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f382191n = stringExtra3;
        this.f382192o = getIntent().getIntExtra("KEY_SHARE_VIDEO_SOURCE", 4);
        wk2 wk2Var4 = this.f382186f;
        String string = wk2Var4 != null ? wk2Var4.getString(0) : null;
        if (string == null) {
            string = "";
        }
        this.f382194q = string;
        wk2 wk2Var5 = this.f382186f;
        this.f382195r = wk2Var5 != null ? wk2Var5.getInteger(12) : 0;
        if (!x8.K0(this.f382187g)) {
            fk2.k2.f230402a.A(this.f382192o);
            String appId = this.f382187g;
            kotlin.jvm.internal.o.g(appId, "appId");
            FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
            if (finderFeedReportObject != null) {
                finderFeedReportObject.setForwardingAppId(appId);
            }
        }
        boolean z16 = this.f382187g.length() == 0;
        String str = this.f382184d;
        if (z16) {
            String stringExtra4 = getIntent().getStringExtra("KEY_POST_MIAOJIAN_TONGKUAN_META");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            if (!(stringExtra4.length() == 0)) {
                this.f382188h = stringExtra4;
                this.f382187g = "wxa5e0de08d96cc09d";
                com.tencent.mm.sdk.platformtools.m2.j(str, "miaojianTongkuanMeta ".concat(stringExtra4), null);
            }
        }
        wk2 wk2Var6 = this.f382186f;
        if (wk2Var6 != null) {
            LinkedList linkedList = this.f382193p;
            rj.l lVar = cl2.z.f24743a;
            q04 q04Var = new q04();
            q04Var.set(0, wk2Var6.getString(1));
            q04Var.set(11, wk2Var6.getString(1));
            q04Var.set(1, wk2Var6.getString(2));
            q04Var.set(12, wk2Var6.getString(2));
            q04Var.set(16, wk2Var6.getString(3));
            q04Var.set(23, wk2Var6.getString(3));
            q04Var.set(7, Integer.valueOf(wk2Var6.getInteger(4)));
            q04Var.set(8, Integer.valueOf(wk2Var6.getInteger(5)));
            q04Var.set(4, Float.valueOf(wk2Var6.getInteger(6)));
            q04Var.set(5, Float.valueOf(wk2Var6.getInteger(7)));
            q04Var.set(3, Integer.valueOf(wk2Var6.getInteger(8)));
            q04Var.set(24, Long.valueOf(wk2Var6.getInteger(8) * 1000));
            q04Var.set(28, wk2Var6.getString(1));
            q04Var.set(35, wk2Var6.getString(1));
            q04Var.set(25, wk2Var6.getString(2));
            q04Var.set(27, wk2Var6.getString(2));
            q04Var.set(32, Integer.valueOf(wk2Var6.getInteger(4)));
            q04Var.set(33, Integer.valueOf(wk2Var6.getInteger(5)));
            q04Var.set(29, Float.valueOf(wk2Var6.getInteger(6)));
            q04Var.set(30, Float.valueOf(wk2Var6.getInteger(7)));
            String string2 = q04Var.getString(0);
            if (string2 == null) {
                string2 = "";
            }
            char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
            q04Var.set(9, com.tencent.mm.sdk.platformtools.z2.b(string2.getBytes()));
            String string3 = q04Var.getString(1);
            if (string3 == null) {
                string3 = "";
            }
            q04Var.set(46, com.tencent.mm.sdk.platformtools.z2.b(string3.getBytes()));
            String string4 = q04Var.getString(16);
            if (string4 == null) {
                string4 = "";
            }
            q04Var.set(47, com.tencent.mm.sdk.platformtools.z2.b(string4.getBytes()));
            q04Var.set(2, 4);
            linkedList.add(q04Var);
        }
        vr5 vr5Var2 = this.f382185e;
        String string5 = (vr5Var2 == null || (mh5Var = (mh5) vr5Var2.getCustom(1)) == null) ? null : mh5Var.getString(7);
        this.f382196s = string5 != null ? string5 : "";
        com.tencent.mm.sdk.platformtools.m2.j(str, "sdkshare, fromAppId:" + this.f382187g + ", remoteUrl:" + this.f382190m + ", paramsJson:" + this.f382191n + ", extInfo:" + this.f382188h + ", sdkExtInfo:" + this.f382196s, null);
    }
}
