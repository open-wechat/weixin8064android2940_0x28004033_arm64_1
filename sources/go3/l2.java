package go3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class l2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f254935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f254936e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f254937f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f254938g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f254939h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j2 f254940i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(String str, String str2, String str3, int i16, j2 j2Var, Continuation continuation) {
        super(2, continuation);
        this.f254936e = str;
        this.f254937f = str2;
        this.f254938g = str3;
        this.f254939h = i16;
        this.f254940i = j2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l2(this.f254936e, this.f254937f, this.f254938g, this.f254939h, this.f254940i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f254935d;
        String uploadPath = this.f254936e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r6 r6VarR = new r6(uploadPath).r();
            if (!(r6VarR != null && r6VarR.m()) && r6VarR != null) {
                r6VarR.H();
            }
            kotlin.jvm.internal.o.f(uploadPath, "$uploadPath");
            this.f254935d = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(this.f254937f, options);
            if (bitmapF == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanImageUtils", "convertHevcToJpeg bitmap null", null);
                Result.Companion companion = Result.INSTANCE;
                nVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            } else {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmapF.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                    w6.S(uploadPath, byteArrayOutputStream.toByteArray());
                    Result.Companion companion2 = Result.INSTANCE;
                    nVar.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanImageUtils", e16, "convertHevcToJpeg exception", new Object[0]);
                    Result.Companion companion3 = Result.INSTANCE;
                    nVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
                }
            }
            obj = nVar.a();
            uh5.a aVar2 = uh5.a.f373049d;
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCdnService", "addUploadTask convertHevcToJpeg success: %s, exist: %s, uploadPath: %s", Boolean.valueOf(zBooleanValue), Boolean.valueOf(w6.k(uploadPath)), uploadPath);
        String str = this.f254938g;
        j2 j2Var = this.f254940i;
        if (zBooleanValue) {
            m2.f254946a.b(str, uploadPath, this.f254939h, j2Var);
        } else {
            k2 k2Var = new k2();
            k2Var.f254929a = 1;
            j2Var.a(str, k2Var);
        }
        return oh5.f0.f319900a;
    }
}
