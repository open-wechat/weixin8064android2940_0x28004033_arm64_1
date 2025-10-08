package rs4;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes11.dex */
public class e0 extends OutputStream {

    /* renamed from: d, reason: collision with root package name */
    public final q3 f349255d = new q3(Looper.getMainLooper());

    /* renamed from: e, reason: collision with root package name */
    public final ByteArrayOutputStream f349256e = new ByteArrayOutputStream();

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f349257f;

    public e0(f0 f0Var) {
        this.f349257f = f0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0142  */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Integer, java.lang.Object] */
    @Override // java.io.OutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void write(byte[] r17, int r18, int r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rs4.e0.write(byte[], int, int):void");
    }

    @Override // java.io.OutputStream
    public void write(int i16) throws IOException {
        throw new IOException("unexpected operation");
    }
}
