package ls0;

import android.graphics.Bitmap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f299444d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, Continuation continuation) {
        super(2, continuation);
        this.f299444d = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f299444d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("transcode file ");
        String str = this.f299444d;
        sb6.append(str);
        Object obj2 = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Maas.HeicTranscodeHelper", sb6.toString(), null);
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(c.f299481a);
        sb7.append('/');
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        String str3 = strSubstring;
        kotlin.jvm.internal.o.f(str3, "getName(...)");
        String strValueOf = (String) ph5.n0.Y(wk5.n0.b0(str3, new String[]{"."}, false, 0, 6, null), 0);
        if (strValueOf == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        sb7.append(strValueOf);
        sb7.append("_transcoded.jpg");
        String string = sb7.toString();
        com.tencent.mm.vfs.z7 z7VarA2 = com.tencent.mm.vfs.z7.a(string);
        String str4 = z7VarA2.f199965f;
        if (str4 != null) {
            String strK2 = com.tencent.mm.vfs.e8.k(str4, false, false);
            if (!str4.equals(strK2)) {
                z7VarA2 = new com.tencent.mm.vfs.z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Maas.HeicTranscodeHelper", str + " has cache " + string, null);
            return string;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Maas.HeicTranscodeHelper", "start transcode for file " + str, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bitmap bitmapQ = com.tencent.mm.sdk.platformtools.x.q(str, 4096, 4096, true, false);
        if (bitmapQ == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Maas.HeicTranscodeHelper", "decode bitmap error " + str, null);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Maas.HeicTranscodeHelper", "decode success, start encode " + str + ", takes " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        try {
            Result.Companion companion = Result.INSTANCE;
            com.tencent.mm.sdk.platformtools.x.z0(bitmapQ, 100, Bitmap.CompressFormat.JPEG, string, true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Maas.HeicTranscodeHelper", "encode success " + str + ", takes " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            objM311constructorimpl = Result.m311constructorimpl(string);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl == null) {
            obj2 = objM311constructorimpl;
        } else {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Maas.HeicTranscodeHelper", thM314exceptionOrNullimpl, "save bitmap error " + str, new Object[0]);
        }
        return (String) obj2;
    }
}
