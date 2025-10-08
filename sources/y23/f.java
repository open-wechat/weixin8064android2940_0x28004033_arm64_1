package y23;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.b0;
import tw4.u7;

/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f428811d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f428812e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f428813f;

    public f(int i16, String str, String str2) {
        this.f428811d = i16;
        this.f428812e = str;
        this.f428813f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strConcat;
        u7.makeText(a3.f181960a, "Cpu profile successful! Path is already copied to clipboard, size is " + this.f428811d + ". Use \"adb pull\" to get profile file", 1).show();
        StringBuilder sb6 = new StringBuilder("cpu profile path: ");
        sb6.append(this.f428812e);
        sb6.append(' ');
        String str = this.f428813f;
        if (str == null || (strConcat = "\n gpu profile path: ".concat(str)) == null) {
            strConcat = "";
        }
        sb6.append(strConcat);
        b0.e(sb6.toString());
    }
}
