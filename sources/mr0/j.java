package mr0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import oh5.f0;
import ph5.x0;

/* loaded from: classes4.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public al4.e f306301a;

    public final void a() {
        f0 f0Var;
        try {
            Result.Companion companion = Result.INSTANCE;
            al4.e eVar = this.f306301a;
            if (eVar != null) {
                eVar.c();
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        this.f306301a = null;
        m2.j("MicroMsg.MJOcrApi", "destroyEnv", null);
    }

    public final i b(Bitmap bitmap) {
        float fMin = Math.min(960.0f / bitmap.getWidth(), 960.0f / bitmap.getHeight());
        if (fMin < 1.0f) {
            bitmap = x.B0(bitmap, fMin, fMin, true);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        int length = bArrArray.length / 4;
        int i16 = length * 3;
        byte[] bArr = new byte[i16];
        Iterator it = ji5.p.l(0, length).iterator();
        while (it.hasNext()) {
            int iB = ((x0) it).b();
            int i17 = iB * 3;
            int i18 = iB * 4;
            bArr[i17] = bArrArray[i18];
            bArr[i17 + 1] = bArrArray[i18 + 1];
            bArr[i17 + 2] = bArrArray[i18 + 2];
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
        byteBufferAllocateDirect.put(bArr);
        return new i(bitmap, byteBufferAllocateDirect);
    }

    public final String c(Bitmap bitmap) {
        Object objM311constructorimpl;
        al4.e eVar;
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        try {
            Result.Companion companion = Result.INSTANCE;
            eVar = this.f306301a;
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (eVar == null) {
            return null;
        }
        i iVarB = b(bitmap);
        Buffer buffer = iVarB.f306300b;
        Bitmap bitmap2 = iVarB.f306299a;
        objM311constructorimpl = Result.m311constructorimpl(eVar.a(buffer, bitmap2.getWidth(), bitmap2.getHeight()));
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.e("MicroMsg.MJOcrApi", "getImageOcrResult: ", thM314exceptionOrNullimpl);
        }
        return (String) (Result.m317isFailureimpl(objM311constructorimpl) ? null : objM311constructorimpl);
    }

    public final boolean d() {
        Object objM311constructorimpl;
        if (this.f306301a != null) {
            return true;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            al4.e eVar = new al4.e();
            this.f306301a = eVar;
            objM311constructorimpl = Result.m311constructorimpl(Boolean.valueOf(eVar.d(false)));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m314exceptionOrNullimpl(objM311constructorimpl) != null) {
            objM311constructorimpl = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objM311constructorimpl).booleanValue();
        m2.j("MicroMsg.MJOcrApi", "initEnv >> " + zBooleanValue, null);
        return zBooleanValue;
    }
}
