package ou4;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import gl.d4;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class j {

    /* renamed from: l */
    public static final g f322567l = new g(null);

    /* renamed from: b */
    public double f322569b;

    /* renamed from: h */
    public f f322575h;

    /* renamed from: i */
    public f f322576i;

    /* renamed from: j */
    public f f322577j;

    /* renamed from: a */
    public String f322568a = "";

    /* renamed from: c */
    public String f322570c = "";

    /* renamed from: d */
    public String f322571d = "";

    /* renamed from: e */
    public String f322572e = "";

    /* renamed from: f */
    public String f322573f = "";

    /* renamed from: g */
    public final k f322574g = new k();

    /* renamed from: k */
    public final ArrayList f322578k = new ArrayList();

    public final boolean a() {
        return (this.f322575h == null && this.f322576i == null && this.f322577j == null && this.f322578k.size() <= 0) ? false : true;
    }

    public final void b(String packDir) throws JSONException {
        o.g(packDir, "packDir");
        try {
            JSONObject jSONObject = new JSONObject(w6.N(packDir.concat("config.json")));
            String string = jSONObject.getString(d4.COL_ID);
            o.f(string, "getString(...)");
            this.f322568a = string;
            this.f322569b = jSONObject.getDouble(ProviderConstants.API_COLNAME_FEATURE_VERSION);
            String strOptString = jSONObject.optString("subtitle");
            o.f(strOptString, "optString(...)");
            this.f322571d = strOptString;
            String strOptString2 = jSONObject.optString("subtitle_color");
            o.f(strOptString2, "optString(...)");
            this.f322572e = strOptString2;
            String strOptString3 = jSONObject.optString("stroke_color");
            o.f(strOptString3, "optString(...)");
            this.f322573f = strOptString3;
            String strOptString4 = jSONObject.optString("face_track");
            String strOptString5 = jSONObject.optString("background");
            String strOptString6 = jSONObject.optString("foreground");
            String strOptString7 = jSONObject.optString("addition");
            if (!(strOptString4 == null || strOptString4.length() == 0)) {
                f fVar = new f();
                String strConcat = packDir.concat("face_track/");
                o.g(strConcat, "<set-?>");
                fVar.f322562d = strConcat;
                String jsonFile = fVar.f322562d + "config.json";
                o.g(jsonFile, "jsonFile");
                try {
                    fVar.a(new JSONObject(w6.N(jsonFile)));
                } catch (Exception e16) {
                    m2.n("MicroMsg.BaseJsonObject", e16, "", new Object[0]);
                }
                this.f322575h = fVar;
            }
            if (!(strOptString5 == null || strOptString5.length() == 0)) {
                f fVar2 = new f();
                String strConcat2 = packDir.concat("background/");
                o.g(strConcat2, "<set-?>");
                fVar2.f322562d = strConcat2;
                String jsonFile2 = fVar2.f322562d + "config.json";
                o.g(jsonFile2, "jsonFile");
                try {
                    fVar2.a(new JSONObject(w6.N(jsonFile2)));
                } catch (Exception e17) {
                    m2.n("MicroMsg.BaseJsonObject", e17, "", new Object[0]);
                }
                this.f322576i = fVar2;
            }
            if (!(strOptString6 == null || strOptString6.length() == 0)) {
                f fVar3 = new f();
                String strConcat3 = packDir.concat("foreground/");
                o.g(strConcat3, "<set-?>");
                fVar3.f322562d = strConcat3;
                String jsonFile3 = fVar3.f322562d + "config.json";
                o.g(jsonFile3, "jsonFile");
                try {
                    fVar3.a(new JSONObject(w6.N(jsonFile3)));
                } catch (Exception e18) {
                    m2.n("MicroMsg.BaseJsonObject", e18, "", new Object[0]);
                }
                this.f322577j = fVar3;
            }
            h hVar = h.f322565d;
            if (strOptString7 == null || strOptString7.length() == 0) {
                return;
            }
            ArrayList arrayList = this.f322578k;
            arrayList.clear();
            arrayList.addAll((Collection) hVar.invoke(packDir + strOptString7));
        } catch (Exception e19) {
            m2.n("MicroMsg.StickerPack", e19, "", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:243:0x0228 A[Catch: Exception -> 0x0500, TryCatch #0 {Exception -> 0x0500, blocks: (B:237:0x0209, B:241:0x0222, B:243:0x0228, B:244:0x0253, B:246:0x0259, B:247:0x029a, B:253:0x02d4, B:252:0x02cf, B:254:0x02df, B:256:0x02e5, B:257:0x0310, B:259:0x0316, B:260:0x0353, B:266:0x038d, B:265:0x0388, B:268:0x039a, B:269:0x03ae, B:272:0x03b6, B:273:0x0401, B:274:0x0415, B:276:0x041b, B:277:0x0466, B:278:0x047a, B:280:0x0480, B:281:0x04cb, B:283:0x04d4, B:284:0x04d9, B:236:0x0206, B:248:0x02b3, B:261:0x036c), top: B:299:0x0206, inners: #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x02e5 A[Catch: Exception -> 0x0500, TryCatch #0 {Exception -> 0x0500, blocks: (B:237:0x0209, B:241:0x0222, B:243:0x0228, B:244:0x0253, B:246:0x0259, B:247:0x029a, B:253:0x02d4, B:252:0x02cf, B:254:0x02df, B:256:0x02e5, B:257:0x0310, B:259:0x0316, B:260:0x0353, B:266:0x038d, B:265:0x0388, B:268:0x039a, B:269:0x03ae, B:272:0x03b6, B:273:0x0401, B:274:0x0415, B:276:0x041b, B:277:0x0466, B:278:0x047a, B:280:0x0480, B:281:0x04cb, B:283:0x04d4, B:284:0x04d9, B:236:0x0206, B:248:0x02b3, B:261:0x036c), top: B:299:0x0206, inners: #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03b6 A[Catch: Exception -> 0x0500, LOOP:4: B:269:0x03ae->B:272:0x03b6, LOOP_END, TRY_ENTER, TryCatch #0 {Exception -> 0x0500, blocks: (B:237:0x0209, B:241:0x0222, B:243:0x0228, B:244:0x0253, B:246:0x0259, B:247:0x029a, B:253:0x02d4, B:252:0x02cf, B:254:0x02df, B:256:0x02e5, B:257:0x0310, B:259:0x0316, B:260:0x0353, B:266:0x038d, B:265:0x0388, B:268:0x039a, B:269:0x03ae, B:272:0x03b6, B:273:0x0401, B:274:0x0415, B:276:0x041b, B:277:0x0466, B:278:0x047a, B:280:0x0480, B:281:0x04cb, B:283:0x04d4, B:284:0x04d9, B:236:0x0206, B:248:0x02b3, B:261:0x036c), top: B:299:0x0206, inners: #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x041b A[Catch: Exception -> 0x0500, LOOP:5: B:274:0x0415->B:276:0x041b, LOOP_END, TryCatch #0 {Exception -> 0x0500, blocks: (B:237:0x0209, B:241:0x0222, B:243:0x0228, B:244:0x0253, B:246:0x0259, B:247:0x029a, B:253:0x02d4, B:252:0x02cf, B:254:0x02df, B:256:0x02e5, B:257:0x0310, B:259:0x0316, B:260:0x0353, B:266:0x038d, B:265:0x0388, B:268:0x039a, B:269:0x03ae, B:272:0x03b6, B:273:0x0401, B:274:0x0415, B:276:0x041b, B:277:0x0466, B:278:0x047a, B:280:0x0480, B:281:0x04cb, B:283:0x04d4, B:284:0x04d9, B:236:0x0206, B:248:0x02b3, B:261:0x036c), top: B:299:0x0206, inners: #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0480 A[Catch: Exception -> 0x0500, LOOP:6: B:278:0x047a->B:280:0x0480, LOOP_END, TryCatch #0 {Exception -> 0x0500, blocks: (B:237:0x0209, B:241:0x0222, B:243:0x0228, B:244:0x0253, B:246:0x0259, B:247:0x029a, B:253:0x02d4, B:252:0x02cf, B:254:0x02df, B:256:0x02e5, B:257:0x0310, B:259:0x0316, B:260:0x0353, B:266:0x038d, B:265:0x0388, B:268:0x039a, B:269:0x03ae, B:272:0x03b6, B:273:0x0401, B:274:0x0415, B:276:0x041b, B:277:0x0466, B:278:0x047a, B:280:0x0480, B:281:0x04cb, B:283:0x04d4, B:284:0x04d9, B:236:0x0206, B:248:0x02b3, B:261:0x036c), top: B:299:0x0206, inners: #2, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04d4 A[Catch: Exception -> 0x0500, TryCatch #0 {Exception -> 0x0500, blocks: (B:237:0x0209, B:241:0x0222, B:243:0x0228, B:244:0x0253, B:246:0x0259, B:247:0x029a, B:253:0x02d4, B:252:0x02cf, B:254:0x02df, B:256:0x02e5, B:257:0x0310, B:259:0x0316, B:260:0x0353, B:266:0x038d, B:265:0x0388, B:268:0x039a, B:269:0x03ae, B:272:0x03b6, B:273:0x0401, B:274:0x0415, B:276:0x041b, B:277:0x0466, B:278:0x047a, B:280:0x0480, B:281:0x04cb, B:283:0x04d4, B:284:0x04d9, B:236:0x0206, B:248:0x02b3, B:261:0x036c), top: B:299:0x0206, inners: #2, #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.String r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ou4.j.c(java.lang.String):void");
    }
}
