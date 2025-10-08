package pw3;

import android.util.SparseArray;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.w6;
import wq4.q84;

/* loaded from: classes4.dex */
public class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final q84 f331549a;

    /* renamed from: b, reason: collision with root package name */
    public final int f331550b;

    /* renamed from: c, reason: collision with root package name */
    public final String f331551c;

    /* renamed from: d, reason: collision with root package name */
    public final String f331552d;

    /* renamed from: e, reason: collision with root package name */
    public final String f331553e;

    /* renamed from: f, reason: collision with root package name */
    public final w6 f331554f;

    /* renamed from: g, reason: collision with root package name */
    public final String f331555g;

    /* renamed from: h, reason: collision with root package name */
    public final String f331556h;

    /* renamed from: i, reason: collision with root package name */
    public String f331557i;

    /* renamed from: j, reason: collision with root package name */
    public final SparseArray f331558j;

    /* renamed from: k, reason: collision with root package name */
    public final int f331559k;

    public r0(String str, SparseArray sparseArray, int i16, String str2, w6 w6Var, int i17) {
        this.f331557i = str;
        this.f331558j = sparseArray;
        this.f331550b = i16;
        this.f331551c = str2;
        this.f331554f = w6Var;
        this.f331559k = i17;
    }

    public String a() {
        SnsMethodCalculate.markStartTimeMs("getAesKey", "com.tencent.mm.plugin.sns.data.SnsDownLoadElment");
        SnsMethodCalculate.markEndTimeMs("getAesKey", "com.tencent.mm.plugin.sns.data.SnsDownLoadElment");
        return this.f331555g;
    }

    public String b() {
        SnsMethodCalculate.markStartTimeMs("getAuthKey", "com.tencent.mm.plugin.sns.data.SnsDownLoadElment");
        SnsMethodCalculate.markEndTimeMs("getAuthKey", "com.tencent.mm.plugin.sns.data.SnsDownLoadElment");
        return this.f331556h;
    }

    public q84 c() {
        SnsMethodCalculate.markStartTimeMs("getMedia", "com.tencent.mm.plugin.sns.data.SnsDownLoadElment");
        SnsMethodCalculate.markEndTimeMs("getMedia", "com.tencent.mm.plugin.sns.data.SnsDownLoadElment");
        return this.f331549a;
    }

    public r0(q84 q84Var, int i16, String str, w6 w6Var, String str2, String str3, String str4, String str5) {
        this.f331549a = q84Var;
        this.f331550b = i16;
        this.f331554f = w6Var;
        this.f331551c = str;
        this.f331552d = str2;
        this.f331553e = str3;
        this.f331555g = str4;
        this.f331556h = str5;
    }
}
