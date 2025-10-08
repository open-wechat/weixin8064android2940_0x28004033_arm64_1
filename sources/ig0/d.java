package ig0;

import android.content.Context;
import com.tencent.mm.kara.localfewshotlearning.xgb.XGBoost;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes6.dex */
public class d extends c {

    /* renamed from: b, reason: collision with root package name */
    public final String f269875b;

    /* renamed from: c, reason: collision with root package name */
    public final String f269876c;

    /* renamed from: d, reason: collision with root package name */
    public final String f269877d;

    /* renamed from: e, reason: collision with root package name */
    public final String f269878e;

    /* renamed from: f, reason: collision with root package name */
    public int f269879f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f269880g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f269881h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f269882i = 0;

    public d(Context context) {
        String str = context.getFilesDir().getAbsolutePath() + "/public/kara/fewshot/xgboost/temp/";
        this.f269875b = str;
        new File(str).mkdirs();
        this.f269876c = str + "train.data";
        this.f269877d = str + "test.data";
        this.f269878e = str + "model.json";
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00a2 A[Catch: Exception -> 0x00a5, TRY_LEAVE, TryCatch #4 {Exception -> 0x00a5, blocks: (B:47:0x009d, B:49:0x00a2), top: B:63:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() throws java.lang.Throwable {
        /*
            r7 = this;
            ig0.b r0 = r7.f269874a
            r1 = 0
            if (r0 == 0) goto Lb1
            gg0.a r0 = (gg0.a) r0
            java.util.Map r0 = r0.f246808c
            if (r0 != 0) goto Ld
            goto Lb1
        Ld:
            r0 = 0
            java.io.BufferedWriter r2 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> La6
            java.io.FileWriter r3 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> La6
            java.lang.String r4 = r7.f269876c     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> La6
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> La6
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> La6
            java.io.BufferedWriter r3 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L94
            java.io.FileWriter r4 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L94
            java.lang.String r5 = r7.f269877d     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L94
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L94
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L94
        L26:
            ig0.b r0 = r7.f269874a     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            r4 = r0
            gg0.a r4 = (gg0.a) r4     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            java.util.Map r4 = r4.f246808c     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            ig0.a r0 = r0.a(r4)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            r4 = 1
            if (r0 != 0) goto L3b
            r2.close()     // Catch: java.lang.Exception -> L3a
            r3.close()     // Catch: java.lang.Exception -> L3a
        L3a:
            return r4
        L3b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            r5.<init>()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            int r6 = r0.f269873c     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            r5.append(r6)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            java.lang.String r6 = " "
            r5.append(r6)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            java.lang.String r6 = r0.f269871a     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            r5.append(r6)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            boolean r6 = r0.f269872b     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            if (r6 == 0) goto L5b
            r2.write(r5)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            goto L5e
        L5b:
            r3.write(r5)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
        L5e:
            int r5 = r0.f269873c     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            if (r5 != r4) goto L64
            r5 = r4
            goto L65
        L64:
            r5 = r1
        L65:
            boolean r0 = r0.f269872b     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            if (r5 == 0) goto L71
            if (r0 == 0) goto L71
            int r0 = r7.f269881h     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            int r0 = r0 + r4
            r7.f269881h = r0     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            goto L26
        L71:
            if (r5 == 0) goto L7b
            if (r0 != 0) goto L7b
            int r0 = r7.f269882i     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            int r0 = r0 + r4
            r7.f269882i = r0     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            goto L26
        L7b:
            if (r5 != 0) goto L85
            if (r0 == 0) goto L85
            int r0 = r7.f269879f     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            int r0 = r0 + r4
            r7.f269879f = r0     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            goto L26
        L85:
            if (r5 != 0) goto L26
            if (r0 != 0) goto L26
            int r0 = r7.f269880g     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            int r0 = r0 + r4
            r7.f269880g = r0     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L95
            goto L26
        L8f:
            r0 = move-exception
            goto L9b
        L91:
            r1 = move-exception
            r3 = r0
            goto L9a
        L94:
            r3 = r0
        L95:
            r0 = r2
            goto La7
        L97:
            r1 = move-exception
            r2 = r0
            r3 = r2
        L9a:
            r0 = r1
        L9b:
            if (r2 == 0) goto La0
            r2.close()     // Catch: java.lang.Exception -> La5
        La0:
            if (r2 == 0) goto La5
            r3.close()     // Catch: java.lang.Exception -> La5
        La5:
            throw r0
        La6:
            r3 = r0
        La7:
            if (r0 == 0) goto Lac
            r0.close()     // Catch: java.lang.Exception -> Lb1
        Lac:
            if (r0 == 0) goto Lb1
            r3.close()     // Catch: java.lang.Exception -> Lb1
        Lb1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ig0.d.a():boolean");
    }

    public boolean b(String str) throws IOException {
        int i16 = this.f269881h * this.f269879f * this.f269880g;
        int i17 = this.f269882i;
        if (i16 * i17 == 0 || i17 < 20) {
            return false;
        }
        Map map = ((gg0.a) this.f269874a).f246808c;
        ArrayList arrayList = new ArrayList(Collections.nCopies(map.size(), ""));
        if (map.size() != arrayList.size()) {
            return false;
        }
        for (String str2 : map.keySet()) {
            arrayList.set(((Integer) map.get(str2)).intValue(), str2);
        }
        String str3 = this.f269876c;
        String str4 = this.f269877d;
        String str5 = this.f269878e;
        boolean zB = XGBoost.b(arrayList, str3, str4, str5, this.f269880g / this.f269882i);
        if (zB) {
            new File(str5).renameTo(new File(str));
        }
        return zB;
    }
}
