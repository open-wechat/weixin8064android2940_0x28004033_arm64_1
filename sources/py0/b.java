package py0;

import android.content.Context;
import com.tencent.mm.R;
import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes8.dex */
public class b implements qy0.a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f331803a;

    /* renamed from: b, reason: collision with root package name */
    public final String[] f331804b = {"1", "2", "3", "4", "5", "6", "7", "8", "9", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "11", "12"};

    /* renamed from: c, reason: collision with root package name */
    public final int[] f331805c = {R.string.him, R.string.hil, R.string.hip, R.string.hii, R.string.hiq, R.string.hio, R.string.hin, R.string.hij, R.string.hit, R.string.his, R.string.hir, R.string.hik};

    public b(Context context) {
        this.f331803a = context;
    }

    @Override // qy0.a
    public String a(String str) {
        String[] strArr = this.f331804b;
        nh5.a.a(12, strArr.length);
        int[] iArr = this.f331805c;
        nh5.a.a(12, iArr.length);
        for (int i16 = 0; i16 < strArr.length; i16++) {
            if (str.equals(strArr[i16])) {
                return this.f331803a.getResources().getString(iArr[i16]);
            }
        }
        return str;
    }
}
