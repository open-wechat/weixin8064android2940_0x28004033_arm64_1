package s03;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.lite.jsapi.comms.k1;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import vj.w9;

/* loaded from: classes10.dex */
public class h implements w9 {

    /* renamed from: a */
    public final /* synthetic */ boolean[] f351343a;

    /* renamed from: b */
    public final /* synthetic */ l f351344b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.plugin.lite.ui.e[] f351345c;

    public h(boolean[] zArr, l lVar, com.tencent.mm.plugin.lite.ui.e[] eVarArr) {
        this.f351343a = zArr;
        this.f351344b = lVar;
        this.f351345c = eVarArr;
    }

    @Override // vj.w9
    public void a(IEmojiInfo iEmojiInfo) throws JSONException {
        m2.j("MicroMsg.LiteAppEmoticonUtil", "[onSelectedEmoji] emojiInfo:%s", iEmojiInfo);
        this.f351343a[0] = true;
        String md52 = iEmojiInfo.getMd5();
        k1 k1Var = (k1) this.f351344b;
        k1Var.getClass();
        kotlin.jvm.internal.o.g(md52, "md5");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("md5", md52);
        k1Var.f135097a.f134947f.d(jSONObject, false);
        onHide();
    }

    @Override // vj.w9
    public void onHide() {
        this.f351345c[0].dismiss();
    }
}
