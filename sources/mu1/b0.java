package mu1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gf5.f7;
import java.util.ArrayList;
import nt0.w1;
import tw4.e1;
import vr.v1;
import wq4.gg0;

/* loaded from: classes10.dex */
public class b0 {

    /* renamed from: n */
    public static final ru1.p f306977n = new ru1.p(2003);

    /* renamed from: c */
    public Context f306980c;

    /* renamed from: d */
    public q0 f306981d;

    /* renamed from: e */
    public com.tencent.mm.plugin.emoji.model.q0 f306982e;

    /* renamed from: f */
    public int f306983f;

    /* renamed from: i */
    public a0 f306986i;

    /* renamed from: j */
    public String f306987j;

    /* renamed from: k */
    public gg0 f306988k;

    /* renamed from: l */
    public f7 f306989l;

    /* renamed from: m */
    public EmoticonStoreActionStruct f306990m;

    /* renamed from: a */
    public boolean f306978a = false;

    /* renamed from: g */
    public long f306984g = 0;

    /* renamed from: h */
    public String f306985h = "";

    /* renamed from: b */
    public final Context f306979b = a3.f181960a;

    public void a(int i16, int i17, Intent intent) {
        String stringExtra;
        int intExtra;
        if (intent != null) {
            intExtra = intent.getIntExtra("key_err_code", 0);
            m2.s("MicroMsg.emoji.EmojiStoreV3PayOrDownloadComponent", "errCode:" + intExtra, null);
            stringExtra = intent.getStringExtra("key_err_msg");
            m2.s("MicroMsg.emoji.EmojiStoreV3PayOrDownloadComponent", "errMsg:" + stringExtra, null);
        } else {
            stringExtra = "";
            intExtra = 0;
        }
        this.f306978a = false;
        if (i17 != -1) {
            if (i16 == 2001) {
                if (w1.z()) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 6L, 1L, false);
                    return;
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 2L, 1L, false);
                    return;
                }
            }
            return;
        }
        if (i16 != 2001) {
            if (i16 != 2003) {
                m2.e("MicroMsg.emoji.EmojiStoreV3PayOrDownloadComponent", "onActivityResult unknow request", null);
                return;
            }
            String str = f306977n.f349674a;
            if (x8.K0(str)) {
                return;
            }
            Activity activity = (Activity) this.f306980c;
            if (intent != null) {
                String stringExtra2 = intent.getStringExtra("Select_Conv_User");
                if (!x8.K0(stringExtra2)) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("Chat_User", stringExtra2);
                    intent2.putExtra("smiley_product_id", str);
                    ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.h(intent2, activity);
                }
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12069, 3, str);
            return;
        }
        if (intent != null && intExtra == 0) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_response_product_ids");
            ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("key_response_series_ids");
            int size = stringArrayListExtra.size();
            boolean z16 = false;
            for (int i18 = 0; i18 < size; i18++) {
                String str2 = stringArrayListExtra.get(i18);
                String str3 = stringArrayListExtra2.get(i18);
                if (this.f306987j.equals(str2)) {
                    gg0 gg0Var = this.f306988k;
                    if (gg0Var != null) {
                        String str4 = gg0Var.f399883s;
                        String str5 = gg0Var.f399873f;
                        String str6 = gg0Var.f399872e;
                        a0 a0Var = this.f306986i;
                        if (a0Var != null) {
                            a0Var.r(str2, str3, str5, str6, str4);
                        }
                    }
                    this.f306981d.b(0, this.f306987j);
                    e1.S(this.f306980c, stringExtra);
                    m2.j("MicroMsg.emoji.EmojiStoreV3PayOrDownloadComponent", "doScene ExchangeEmotionPackNetScene productId:%s", str2);
                    if (stringArrayListExtra.size() > 1) {
                        m2.j("MicroMsg.emoji.EmojiStoreV3PayOrDownloadComponent", "some other product verify.", null);
                        a0 a0Var2 = this.f306986i;
                        if (a0Var2 != null) {
                            a0Var2.p();
                        }
                    }
                    z16 = true;
                } else {
                    this.f306981d.b(5, this.f306987j);
                }
            }
            if (!z16) {
                c(stringExtra);
            }
            if (w1.z()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 4L, 1L, false);
                return;
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 0L, 1L, false);
                return;
            }
        }
        if (intent == null || intExtra != 100000002) {
            if (intent != null && intExtra == 1) {
                if (w1.z()) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 6L, 1L, false);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 2L, 1L, false);
                }
                m2.j("MicroMsg.emoji.EmojiStoreV3PayOrDownloadComponent", "user cancel pay emoji.", null);
                return;
            }
            String str7 = this.f306987j;
            if (str7 != null) {
                this.f306981d.d(str7);
                this.f306981d.e();
            }
            c(stringExtra);
            if (w1.z()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 5L, 1L, false);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 1L, 1L, false);
            }
            m2.j("MicroMsg.emoji.EmojiStoreV3PayOrDownloadComponent", "failed pay emoji. errormsg:%s", stringExtra);
            return;
        }
        gg0 gg0Var2 = this.f306988k;
        if (gg0Var2 != null) {
            String str8 = gg0Var2.f399883s;
            String str9 = this.f306987j;
            String str10 = gg0Var2.f399873f;
            String str11 = gg0Var2.f399872e;
            a0 a0Var3 = this.f306986i;
            if (a0Var3 != null) {
                a0Var3.r(str9, null, str10, str11, str8);
            }
            this.f306981d.b(0, this.f306987j);
        }
        m2.j("MicroMsg.emoji.EmojiStoreV3PayOrDownloadComponent", "emoji has paied. now doScene ExchangeEmotionPackNetScene productId:%s", this.f306987j);
        c(stringExtra);
        if (w1.z()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 7L, 1L, false);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(166L, 3L, 1L, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x02a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            Method dump skipped, instructions count: 706
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mu1.b0.b():void");
    }

    public final void c(String str) {
        if (TextUtils.isEmpty(str)) {
            str = this.f306979b.getString(R.string.bx8);
        }
        e1.s(this.f306980c, str, "", new z(this));
    }
}
