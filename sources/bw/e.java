package bw;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.feature.chatbot.IChatBotAgreement$AgreementInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class e extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f18463d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f18464e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, Map map) {
        super(2);
        this.f18463d = gVar;
        this.f18464e = map;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        if (obj2 == null) {
            m2.e("MicroMsg.ChatBotAgreementService", "[-] the element " + iIntValue + " is null in agreement info list.", null);
            return null;
        }
        try {
            JSONObject jSONObject = (JSONObject) obj2;
            int i16 = jSONObject.getInt(d4.COL_ID);
            String string = jSONObject.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            String string2 = ((JSONObject) obj2).getString("url");
            this.f18463d.getClass();
            int i17 = ((JSONObject) obj2).getInt(ProviderConstants.API_COLNAME_FEATURE_VERSION);
            Integer num = (Integer) this.f18464e.get(Integer.valueOf(i16));
            int iIntValue2 = num != null ? num.intValue() : 0;
            return new IChatBotAgreement$AgreementInfo(i16, string, string2, i17, i17 <= iIntValue2, iIntValue2 == 0);
        } catch (Throwable th6) {
            m2.n("MicroMsg.ChatBotAgreementService", th6, "[-] malformed agreement info " + iIntValue + " in list.", new Object[0]);
            return null;
        }
    }
}
