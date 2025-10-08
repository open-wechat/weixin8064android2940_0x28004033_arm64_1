package st4;

import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.feature.emoji.q0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import com.tencent.mm.storage.emotion.EmojiInfo;
import kotlin.jvm.internal.o;
import mh4.k1;
import org.json.JSONObject;
import rg0.j1;
import sb0.a3;
import tb0.a1;

/* loaded from: classes9.dex */
public final class b implements u0, a {

    /* renamed from: d */
    public u0 f358961d;

    /* renamed from: e */
    public long f358962e;

    /* renamed from: f */
    public boolean f358963f;

    /* renamed from: g */
    public int f358964g;

    /* renamed from: h */
    public String f358965h = "Similar" + System.currentTimeMillis();

    /* renamed from: i */
    public boolean f358966i = true;

    public void a(SimilarEmojiQueryModel model, u0 callback) {
        o.g(model, "model");
        o.g(callback, "callback");
        m2.j("MicroMsg.SimilarEmoji", "do net request:[" + model + ']', null);
        this.f358961d = callback;
        IEmojiInfo iEmojiInfoGa = ((q0) ((z5) n0.c(z5.class))).ga(model.f182667e);
        a1 a1Var = (a1) n0.c(a1.class);
        String str = model.f182667e;
        int i16 = this.f358964g;
        String str2 = this.f358965h;
        EmojiInfo emojiInfo = (EmojiInfo) iEmojiInfoGa;
        String str3 = emojiInfo.field_cdnUrl;
        String str4 = emojiInfo.field_aeskey;
        ((a3) a1Var).getClass();
        j1.d().g(new k1(str, i16, str2, str2, 0, str2, 59, str3, str4));
        this.f358962e = System.currentTimeMillis();
        this.f358963f = true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (System.currentTimeMillis() - this.f358962e <= 10000) {
            int iD = w4.d(com.tencent.mm.sdk.platformtools.a3.f181960a);
            if (iD == 1) {
                g0.INSTANCE.z(1257L, 109L);
            } else if (iD == 2) {
                g0.INSTANCE.z(1257L, 100L);
            } else if (iD == 3) {
                g0.INSTANCE.z(1257L, 103L);
            } else if (iD == 4) {
                g0.INSTANCE.z(1257L, 106L);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f358962e;
            int iD2 = w4.d(com.tencent.mm.sdk.platformtools.a3.f181960a);
            if (iD2 == 1) {
                g0.INSTANCE.B(1257L, 110L, jCurrentTimeMillis);
            } else if (iD2 == 2) {
                g0.INSTANCE.B(1257L, 101L, jCurrentTimeMillis);
            } else if (iD2 == 3) {
                g0.INSTANCE.B(1257L, 104L, jCurrentTimeMillis);
            } else if (iD2 == 4) {
                g0.INSTANCE.B(1257L, 107L, jCurrentTimeMillis);
            }
        }
        u0 u0Var = this.f358961d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i16, i17, str, n1Var);
        }
        if (i16 == 0 && i17 == 0) {
            ((a3) ((a1) n0.c(a1.class))).getClass();
            if (n1Var instanceof k1) {
                ((a3) ((a1) n0.c(a1.class))).getClass();
                String str2 = ((k1) n1Var).f305190o.f406011d;
                boolean z16 = x8.f182599a;
                if (str2 == null) {
                    str2 = "";
                }
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    this.f358964g = jSONObject.optInt("offset", 0);
                    this.f358966i = jSONObject.optBoolean("continueFlag", false);
                    String strOptString = jSONObject.optString("searchID");
                    o.f(strOptString, "optString(...)");
                    this.f358965h = strOptString;
                } catch (Exception unused) {
                }
            }
        }
        this.f358963f = false;
    }
}
