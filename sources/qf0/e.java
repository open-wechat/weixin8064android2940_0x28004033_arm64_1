package qf0;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.z;
import gl.o6;

/* loaded from: classes9.dex */
public class e {

    /* renamed from: a */
    public final String f336418a;

    /* renamed from: b */
    public final String f336419b;

    /* renamed from: d */
    public long f336421d;

    /* renamed from: e */
    public long f336422e;

    /* renamed from: f */
    public long f336423f;

    /* renamed from: g */
    public long f336424g;

    /* renamed from: h */
    public long f336425h;

    /* renamed from: i */
    public float f336426i;

    /* renamed from: k */
    public long f336428k;

    /* renamed from: l */
    public long f336429l;

    /* renamed from: m */
    public long f336430m;

    /* renamed from: n */
    public String f336431n;

    /* renamed from: o */
    public String f336432o;

    /* renamed from: p */
    public String f336433p;

    /* renamed from: q */
    public String f336434q;

    /* renamed from: r */
    public String f336435r;

    /* renamed from: s */
    public String f336436s;

    /* renamed from: t */
    public String f336437t;

    /* renamed from: u */
    public boolean f336438u;

    /* renamed from: v */
    public boolean f336439v;

    /* renamed from: j */
    public int f336427j = -1;

    /* renamed from: w */
    public int f336440w = -1;

    /* renamed from: c */
    public final int f336420c = Integer.parseInt(z.f182622g.replace("0x", ""), 16);

    public e(String str, String str2) {
        this.f336418a = str;
        this.f336419b = str2;
    }

    public void a() {
        wf0.d dVarA = wf0.c.a();
        String str = this.f336418a;
        String str2 = this.f336419b;
        o6 o6VarX0 = dVarA.x0(str, str2);
        if (o6VarX0 == null) {
            o6VarX0 = new o6();
            o6VarX0.field_type = str;
            o6VarX0.field_id = str2;
            o6VarX0.field_version = this.f336420c;
            wf0.c.a().insert(o6VarX0);
        }
        long j16 = this.f336421d;
        if (j16 != 0) {
            o6VarX0.field_happen_time = j16;
        }
        long j17 = this.f336422e;
        if (j17 != 0) {
            o6VarX0.field_predict_time = j17;
        }
        long j18 = this.f336423f;
        if (j18 != 0) {
            o6VarX0.field_prepare_time = j18;
        }
        long j19 = this.f336424g;
        if (j19 != 0) {
            o6VarX0.field_extract_time = j19;
        }
        long j26 = this.f336425h;
        if (j26 != 0) {
            o6VarX0.field_recall_time = j26;
        }
        float f16 = this.f336426i;
        if (f16 != 0.0f) {
            o6VarX0.field_prediction = f16;
        }
        int i16 = this.f336427j;
        if (i16 != -1) {
            o6VarX0.field_positive = i16;
        }
        long j27 = this.f336428k;
        if (j27 != 0) {
            o6VarX0.field_time_on_predict = j27;
        }
        long j28 = this.f336429l;
        if (j28 != 0) {
            o6VarX0.field_time_on_extract = j28;
        }
        long j29 = this.f336430m;
        if (j29 != 0) {
            o6VarX0.field_time_on_extract_all_feature = j29;
        }
        if (!TextUtils.isEmpty(this.f336436s)) {
            o6VarX0.field_error_on_predict = this.f336436s;
        }
        if (!TextUtils.isEmpty(this.f336434q)) {
            o6VarX0.field_model_heaviest_features = this.f336434q;
        }
        if (!TextUtils.isEmpty(this.f336435r)) {
            o6VarX0.field_model_null_features = this.f336435r;
        }
        if (!TextUtils.isEmpty(this.f336431n)) {
            o6VarX0.field_error_on_extract_all_feature = this.f336431n;
        }
        if (!TextUtils.isEmpty(this.f336432o)) {
            o6VarX0.field_all_heaviest_features = this.f336432o;
        }
        if (!TextUtils.isEmpty(this.f336433p)) {
            o6VarX0.field_all_null_features = this.f336433p;
        }
        if (!TextUtils.isEmpty(this.f336437t)) {
            o6VarX0.field_desc = this.f336437t;
        }
        int i17 = this.f336440w;
        if (i17 != -1) {
            o6VarX0.field_predict_type = i17;
        }
        boolean z16 = this.f336438u;
        if (z16) {
            o6VarX0.field_is_train_data_upload_finished = z16;
        }
        boolean z17 = this.f336439v;
        if (!z17) {
            o6VarX0.field_is_full_links_data_collector_finished = z17;
        }
        wf0.c.a().G0(o6VarX0);
    }
}
