package nt0;

import android.text.TextUtils;

/* loaded from: classes.dex */
public class r9 {

    /* renamed from: a, reason: collision with root package name */
    public String f314441a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f314442b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f314443c = 0;

    public boolean a() {
        return !(b2.X() || (this.f314442b & 1) == 0) || this.f314443c >= 2;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("SecurityData{tipsUrl='");
        sb6.append(this.f314441a);
        sb6.append("', secCtrlFlag=");
        sb6.append(this.f314442b);
        sb6.append(", repaireValue=");
        sb6.append(this.f314443c);
        sb6.append(", showDialog=");
        boolean z16 = true;
        if (TextUtils.isEmpty(this.f314441a) && this.f314443c < 1) {
            z16 = false;
        }
        sb6.append(z16);
        sb6.append(", showRumorImg=");
        sb6.append(a());
        sb6.append('}');
        return sb6.toString();
    }
}
