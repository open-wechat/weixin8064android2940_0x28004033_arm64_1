package com.tencent.mm.kara.localfewshotlearning.xgb;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class XGBoost {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f64478a = 0;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("LocalFewShotLearning");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/kara/localfewshotlearning/xgb/XGBoost", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/mm/kara/localfewshotlearning/xgb/XGBoost", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public static int a(String str) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            return 0;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            StringBuilder sb6 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return new JSONObject(sb6.toString()).getJSONObject("learner").getJSONObject("learner_model_param").getInt("num_feature");
                }
                sb6.append(line);
            }
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0099 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(java.util.List r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, float r8) throws java.io.IOException {
        /*
            float r5 = trainNative(r5, r6, r7, r8)
            r6 = 0
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            r8 = 0
            if (r6 <= 0) goto L9a
            int r6 = r4.size()
            int r0 = a(r7)
            if (r6 != r0) goto L9a
            double r5 = (double) r5
            java.io.File r0 = new java.io.File
            r0.<init>(r7)
            boolean r1 = r0.exists()
            r2 = 1
            if (r1 != 0) goto L24
        L21:
            r4 = r8
            goto L97
        L24:
            int r1 = r4.size()
            if (r1 != 0) goto L2b
            goto L21
        L2b:
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L21
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Exception -> L21
            r3.<init>(r0)     // Catch: java.lang.Exception -> L21
            r1.<init>(r3)     // Catch: java.lang.Exception -> L21
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L21
            r0.<init>()     // Catch: java.lang.Exception -> L21
        L3a:
            java.lang.String r3 = r1.readLine()     // Catch: java.lang.Exception -> L21
            if (r3 == 0) goto L44
            r0.append(r3)     // Catch: java.lang.Exception -> L21
            goto L3a
        L44:
            r1.close()     // Catch: java.lang.Exception -> L21
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: java.lang.Exception -> L21
            r1.<init>()     // Catch: java.lang.Exception -> L21
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Exception -> L21
        L50:
            boolean r3 = r4.hasNext()     // Catch: java.lang.Exception -> L21
            if (r3 == 0) goto L60
            java.lang.Object r3 = r4.next()     // Catch: java.lang.Exception -> L21
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L21
            r1.put(r3)     // Catch: java.lang.Exception -> L21
            goto L50
        L60:
            int r4 = r0.length()     // Catch: java.lang.Exception -> L21
            int r4 = r4 - r2
            r0.deleteCharAt(r4)     // Catch: java.lang.Exception -> L21
            java.lang.String r4 = ",\"wechat_feature_names\":"
            r0.append(r4)     // Catch: java.lang.Exception -> L21
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Exception -> L21
            r0.append(r4)     // Catch: java.lang.Exception -> L21
            java.lang.String r4 = ",\"predict_threshold\":"
            r0.append(r4)     // Catch: java.lang.Exception -> L21
            r0.append(r5)     // Catch: java.lang.Exception -> L21
            java.lang.String r4 = "}"
            r0.append(r4)     // Catch: java.lang.Exception -> L21
            java.lang.String r4 = r0.toString()     // Catch: java.lang.Exception -> L21
            java.io.BufferedWriter r5 = new java.io.BufferedWriter     // Catch: java.lang.Exception -> L21
            java.io.FileWriter r6 = new java.io.FileWriter     // Catch: java.lang.Exception -> L21
            r6.<init>(r7)     // Catch: java.lang.Exception -> L21
            r5.<init>(r6)     // Catch: java.lang.Exception -> L21
            r5.write(r4)     // Catch: java.lang.Exception -> L21
            r5.close()     // Catch: java.lang.Exception -> L21
            r4 = r2
        L97:
            if (r4 == 0) goto L9a
            return r2
        L9a:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.kara.localfewshotlearning.xgb.XGBoost.b(java.util.List, java.lang.String, java.lang.String, java.lang.String, float):boolean");
    }

    public static native void destoryModel(long j16);

    public static native int getFeaturesCnt(long j16);

    public static native long initModel(String str);

    public static native float predictPositive(long j16, float[] fArr);

    private static native float trainNative(String str, String str2, String str3, float f16);
}
