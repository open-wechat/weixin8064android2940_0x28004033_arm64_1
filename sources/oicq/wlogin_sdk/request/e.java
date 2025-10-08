package oicq.wlogin_sdk.request;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import nl5.e0;
import oicq.wlogin_sdk.tools.ErrMsg;
import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public abstract class e {

    /* renamed from: h, reason: collision with root package name */
    public static int f320157h;

    /* renamed from: a, reason: collision with root package name */
    public int f320158a = 4096;

    /* renamed from: b, reason: collision with root package name */
    public int f320159b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f320160c = 0;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f320161d = new byte[4096];

    /* renamed from: e, reason: collision with root package name */
    public int f320162e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f320163f = 0;

    /* renamed from: g, reason: collision with root package name */
    public g f320164g;

    public byte[] a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length + this.f320164g.f320166b.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        byte[] bArr3 = this.f320164g.f320166b;
        System.arraycopy(bArr3, 0, bArr2, bArr.length, bArr3.length);
        return bArr2;
    }

    public byte[] b(byte[] bArr, int i16, int i17) throws IOException {
        int length = bArr.length + 4;
        byte[] bArr2 = new byte[length];
        util.n(bArr2, 0, i16);
        util.n(bArr2, 2, i17);
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        byte[] bArrB = ol5.e.b(bArr2, 0, length, this.f320164g.f320167c);
        int length2 = bArrB.length;
        byte[] bArr3 = this.f320164g.f320167c;
        byte[] bArr4 = new byte[length2 + bArr3.length];
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        System.arraycopy(bArrB, 0, bArr4, this.f320164g.f320167c.length, bArrB.length);
        return bArr4;
    }

    public void c(byte[] bArr, int i16, int i17) {
        e0 e0Var = new e0();
        if (e0Var.e(bArr, i16, i17) < 0) {
            ErrMsg errMsg = this.f320164g.f320187w;
            errMsg.f320191d = 0;
            errMsg.f320192e = "";
            errMsg.f320193f = "";
            errMsg.f320194g = "";
            return;
        }
        ErrMsg errMsg2 = this.f320164g.f320187w;
        int i18 = e0Var.f312693f;
        byte[] bArr2 = new byte[i18];
        System.arraycopy(e0Var.f312699d, 10, bArr2, 0, i18);
        errMsg2.f320192e = new String(bArr2);
        ErrMsg errMsg3 = this.f320164g.f320187w;
        int i19 = e0Var.f312694g;
        byte[] bArr3 = new byte[i19];
        System.arraycopy(e0Var.f312699d, e0Var.f312693f + 12, bArr3, 0, i19);
        errMsg3.f320193f = new String(bArr3);
        ErrMsg errMsg4 = this.f320164g.f320187w;
        int i26 = e0Var.f312695h;
        byte[] bArr4 = new byte[i26];
        System.arraycopy(e0Var.f312699d, e0Var.f312693f + 16 + e0Var.f312694g, bArr4, 0, i26);
        errMsg4.f320194g = new String(bArr4);
    }

    public void d(int i16, int i17, int i18, long j16, int i19, int i26, int i27, int i28, byte[] bArr) {
        int length = bArr.length;
        int i29 = f320157h + 1;
        f320157h = i29;
        byte[] bArr2 = this.f320161d;
        bArr2[0] = (byte) 2;
        int i36 = 0 + 1;
        this.f320159b = i36;
        util.n(bArr2, i36, length + 29);
        int i37 = this.f320159b + 2;
        this.f320159b = i37;
        util.n(this.f320161d, i37, i16);
        int i38 = this.f320159b + 2;
        this.f320159b = i38;
        util.n(this.f320161d, i38, i17);
        int i39 = this.f320159b + 2;
        this.f320159b = i39;
        util.n(this.f320161d, i39, i29);
        int i46 = this.f320159b + 2;
        this.f320159b = i46;
        util.o(this.f320161d, i46, (int) j16);
        int i47 = this.f320159b + 4;
        byte[] bArr3 = this.f320161d;
        byte b16 = (byte) 3;
        bArr3[i47 + 0] = b16;
        int i48 = i47 + 1;
        bArr3[i48 + 0] = (byte) 0;
        int i49 = i48 + 1;
        bArr3[i49 + 0] = (byte) (i19 >> 0);
        int i56 = i49 + 1;
        this.f320159b = i56;
        util.o(bArr3, i56, i26);
        int i57 = this.f320159b + 4;
        this.f320159b = i57;
        util.o(this.f320161d, i57, i27);
        int i58 = this.f320159b + 4;
        this.f320159b = i58;
        util.o(this.f320161d, i58, i28);
        int i59 = this.f320159b + 4;
        this.f320159b = i59;
        int i66 = length + i59 + 1;
        if (i66 > this.f320158a) {
            int i67 = i66 + 128;
            this.f320158a = i67;
            byte[] bArr4 = new byte[i67];
            System.arraycopy(this.f320161d, 0, bArr4, 0, i59);
            this.f320161d = bArr4;
        }
        System.arraycopy(bArr, 0, this.f320161d, this.f320159b, length);
        int i68 = this.f320159b + length;
        this.f320161d[i68 + 0] = b16;
        this.f320159b = i68 + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int e(byte[] r65, int r66, int r67) {
        /*
            Method dump skipped, instructions count: 1561
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oicq.wlogin_sdk.request.e.e(byte[], int, int):int");
    }

    public void f(ErrMsg errMsg) {
        g gVar = this.f320164g;
        ErrMsg errMsg2 = gVar.f320187w;
        errMsg2.f320191d = 0;
        errMsg2.f320192e = "";
        errMsg2.f320193f = "";
        errMsg2.f320194g = "";
        if (errMsg != null) {
            try {
                gVar.f320187w = (ErrMsg) errMsg.clone();
            } catch (CloneNotSupportedException e16) {
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter((Writer) stringWriter, true);
                e16.printStackTrace(printWriter);
                printWriter.flush();
                stringWriter.flush();
                util.d("exception", stringWriter.toString());
                ErrMsg errMsg3 = this.f320164g.f320187w;
                errMsg3.f320191d = 0;
                errMsg3.f320192e = "";
                errMsg3.f320193f = "";
                errMsg3.f320194g = "";
            }
        }
    }
}
