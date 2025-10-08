package l95;

import android.opengl.GLES20;
import com.google.android.gms.gcm.Task;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class e extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f296911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f296912e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(boolean z16, h hVar, Continuation continuation) {
        super(2, continuation);
        this.f296911d = z16;
        this.f296912e = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f296911d, this.f296912e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int i16;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m95.c cVar = m95.c.f303663a;
        m95.b bVar = (m95.b) m95.c.f303664b;
        bVar.getClass();
        if (this.f296911d) {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glBindTexture(3553, iArr[0]);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, Task.EXTRAS_LIMIT_BYTES, 9728);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLES20.glBindTexture(3553, 0);
            bVar.b("genTexture");
            i16 = iArr[0];
        } else {
            int[] iArr2 = new int[1];
            GLES20.glGenTextures(1, iArr2, 0);
            GLES20.glBindTexture(36197, iArr2[0]);
            GLES20.glTexParameteri(36197, 10241, 9729);
            GLES20.glTexParameteri(36197, Task.EXTRAS_LIMIT_BYTES, 9729);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            GLES20.glBindTexture(36197, 0);
            bVar.b("glGenTextures");
            i16 = iArr2[0];
        }
        m95.a aVar2 = new m95.a(i16);
        this.f296912e.f296930f.add(aVar2);
        return aVar2;
    }
}
