package r11;

import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class k0 extends l0 {

    /* renamed from: g, reason: collision with root package name */
    public final String[] f341422g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f341423h;

    public k0(String str, Looper looper) {
        super(str, looper);
        this.f341422g = new String[]{"invokeEnterMethods", "invokeExitMethods", "handleMessage:", "quit"};
        this.f341423h = false;
        gt4.j jVar = this.f255857e;
        if (jVar == null) {
            return;
        }
        jVar.f255841b = true;
    }

    @Override // gt4.k
    public void e(String str) {
        boolean z16;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArr = this.f341422g;
        int length = strArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                z16 = false;
                break;
            } else {
                if (str.startsWith(strArr[i16])) {
                    z16 = true;
                    break;
                }
                i16++;
            }
        }
        if (z16) {
            m2.j(this.f255856d, str, null);
        }
        if (str.startsWith("handleMessage: E")) {
            this.f341423h = true;
        }
        if (str.startsWith("handleMessage: X")) {
            this.f341423h = false;
        }
    }
}
