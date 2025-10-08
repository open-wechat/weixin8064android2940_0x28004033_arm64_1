package rn0;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class e extends h {

    /* renamed from: b, reason: collision with root package name */
    public String f347247b;

    /* renamed from: c, reason: collision with root package name */
    public String f347248c;

    /* renamed from: d, reason: collision with root package name */
    public long f347249d;

    /* renamed from: e, reason: collision with root package name */
    public long f347250e;

    /* renamed from: f, reason: collision with root package name */
    public int f347251f;

    /* renamed from: g, reason: collision with root package name */
    public String f347252g;

    @Override // rn0.h
    public h a() {
        return new e();
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
        if (qVar.f347435i == 2001) {
            sb6.append("<voice>");
            sb6.append("<voiceurl>");
            sb6.append(q.g(this.f347247b));
            sb6.append("</voiceurl>");
            sb6.append("<aeskey>");
            sb6.append(q.g(this.f347248c));
            sb6.append("</aeskey>");
            sb6.append("<length>");
            sb6.append(this.f347249d);
            sb6.append("</length>");
            sb6.append("<playtime>");
            sb6.append(this.f347250e);
            sb6.append("</playtime>");
            sb6.append("<format>");
            sb6.append(this.f347251f);
            sb6.append("</format>");
            sb6.append("<key_words>");
            sb6.append(q.g(this.f347252g));
            sb6.append("</key_words>");
            sb6.append("</voice>");
        }
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        if (qVar.f347435i == 2001) {
            String str = (String) map.get(".msg.appmsg.voice.voiceurl");
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            this.f347247b = str;
            String str2 = (String) map.get(".msg.appmsg.voice.aeskey");
            if (str2 == null) {
                str2 = "";
            }
            this.f347248c = str2;
            this.f347249d = x8.U((String) map.get(".msg.appmsg.voice.length"), 0L);
            this.f347250e = x8.U((String) map.get(".msg.appmsg.voice.playtime"), 0L);
            this.f347251f = x8.O((String) map.get(".msg.appmsg.voice.format"), 0);
            String str3 = (String) map.get(".msg.appmsg.voice.key_words");
            if (str3 == null) {
                str3 = "";
            }
            this.f347252g = str3;
            m2.j("MicroMsg.AppContentLuckyMoneyVoicePiece", "voiceUrl:%s asekey:%s keywords:%s", this.f347247b, this.f347248c, str3);
            String str4 = qVar.f347443k;
            if (x8.K0(this.f347247b) || x8.K0(this.f347248c) || x8.K0(this.f347252g)) {
                m2.j("MicroMsg.AppContentLuckyMoneyVoicePiece", "need parse lowUrl:%s", str4);
                if (x8.K0(str4)) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(str4, 0)));
                    this.f347247b = jSONObject.optString("voice_url");
                    this.f347248c = jSONObject.optString("voice_aeskey");
                    this.f347249d = jSONObject.optLong("voice_file_length");
                    this.f347250e = jSONObject.optLong("voice_playtime");
                    this.f347251f = jSONObject.optInt("voice_format");
                    this.f347252g = jSONObject.optString("voice_key_words");
                } catch (Exception e16) {
                    m2.n("MicroMsg.AppContentLuckyMoneyVoicePiece", e16, "", new Object[0]);
                }
            }
        }
    }
}
