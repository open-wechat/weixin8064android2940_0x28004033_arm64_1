package jg0;

import com.tencent.mm.kara.localfewshotlearning.xgb.XGBoost;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b extends a {

    /* renamed from: a, reason: collision with root package name */
    public final String f279782a;

    /* renamed from: b, reason: collision with root package name */
    public long f279783b;

    /* renamed from: c, reason: collision with root package name */
    public double f279784c;

    public b(String str) {
        this.f279782a = str;
    }

    public boolean a() throws JSONException, IOException {
        String str = this.f279782a;
        this.f279783b = XGBoost.initModel(str);
        File file = new File(str);
        double d16 = 0.5d;
        if (file.exists()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                StringBuilder sb6 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb6.append(line);
                }
                bufferedReader.close();
                d16 = new JSONObject(sb6.toString()).getDouble("predict_threshold");
            } catch (Exception unused) {
            }
        }
        this.f279784c = d16;
        XGBoost.a(str);
        return this.f279783b > 0;
    }
}
