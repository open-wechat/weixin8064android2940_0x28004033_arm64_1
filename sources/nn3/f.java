package nn3;

import android.graphics.Bitmap;
import android.graphics.Point;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f312854d;

    /* renamed from: e, reason: collision with root package name */
    public Object f312855e;

    /* renamed from: f, reason: collision with root package name */
    public int f312856f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f312857g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f312858h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f312859i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, int i16, Continuation continuation) {
        super(2, continuation);
        this.f312858h = str;
        this.f312859i = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f fVar = new f(this.f312858h, this.f312859i, continuation);
        fVar.f312857g = obj;
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException {
        String str;
        Bitmap bitmap;
        ho3.i iVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f312856f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = this.f312858h;
            ho3.a aVar2 = new ho3.a(str2);
            int iIntValue = this.f312859i;
            if (iIntValue < 0) {
                oh5.g gVar = i.f312863a;
                iIntValue = ((Number) ((oh5.n) i.f312863a).getValue()).intValue();
            }
            aVar2.f263778c = iIntValue;
            ho3.i iVarA = ho3.f.a(aVar2, (ho3.b) ((oh5.n) i.f312865c).getValue());
            Bitmap bitmap2 = iVarA.f263784a;
            if (bitmap2 == null) {
                m2.e("MicroMsg.AIScanImageCdnUploadUtil", "decode error, bitmap is null", null);
                return null;
            }
            m2.j("MicroMsg.AIScanImageCdnUploadUtil", "decode result,width:" + bitmap2.getWidth() + ", height:" + bitmap2.getHeight(), null);
            byte[] bytes = str2.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            String str3 = "wcf://ImageSearchFilePath/" + rj.k.g(bytes);
            this.f312857g = iVarA;
            this.f312854d = bitmap2;
            this.f312855e = str3;
            this.f312856f = 1;
            Object objG = kotlinx.coroutines.l.g(p1.f293216c, new h(bitmap2, str3, null), this);
            if (objG == aVar) {
                return aVar;
            }
            str = str3;
            bitmap = bitmap2;
            iVar = iVarA;
            obj = objG;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.f312855e;
            bitmap = (Bitmap) this.f312854d;
            iVar = (ho3.i) this.f312857g;
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zK = w6.k(str);
        if (!zBooleanValue || !zK) {
            m2.j("MicroMsg.AIScanImageCdnUploadUtil", "save Image Fail, saveSuccess:" + zBooleanValue + ", fileExist:" + zK, null);
            return null;
        }
        b bVar = new b();
        Point point = iVar.f263785b;
        bVar.f312846b = point != null ? point.y : 0;
        bVar.f312845a = point != null ? point.x : 0;
        bVar.f312848d = bitmap.getWidth();
        bVar.f312849e = bitmap.getHeight();
        bVar.f312847c = str;
        return bVar;
    }
}
