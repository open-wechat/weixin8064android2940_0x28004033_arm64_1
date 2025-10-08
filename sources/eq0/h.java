package eq0;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import di5.p;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import rj.k;
import th5.n;
import vh5.l;
import xv.z;

/* loaded from: classes4.dex */
public final class h extends l implements p {

    /* renamed from: d */
    public Object f223087d;

    /* renamed from: e */
    public int f223088e;

    /* renamed from: f */
    public final /* synthetic */ lo0.l f223089f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(lo0.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f223089f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f223089f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException, IOException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f223088e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            lo0.l lVar = this.f223089f;
            this.f223087d = lVar;
            this.f223088e = 1;
            n nVar = new n(uh5.f.b(this));
            r6 r6Var = new r6(q7.b("MaasCache") + "/MovieComposing/", "snapshotImageData");
            if (!r6Var.m()) {
                r6Var.H();
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(lVar.f298894a);
            sb6.append('_');
            sb6.append(System.currentTimeMillis());
            byte[] bytes = sb6.toString().getBytes(wk5.c.f393260a);
            o.f(bytes, "getBytes(...)");
            r6 r6Var2 = new r6(r6Var, k.g(bytes) + ResourcesUtils.JPG);
            String strO = r6Var2.o();
            o.f(strO, "getAbsolutePath(...)");
            Bitmap bitmap = lVar.f298895b;
            o.g(bitmap, "<this>");
            x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, strO, true);
            String strO2 = r6Var2.o();
            o.f(strO2, "getAbsolutePath(...)");
            g gVar = new g(nVar);
            z7 z7VarA = z7.a(strO2);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
                dm.l lVar2 = new dm.l();
                lVar2.f214947d = "task_FinderUploadTask_2";
                lVar2.f214949f = gVar;
                char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
                String strB = com.tencent.mm.sdk.platformtools.z2.b(strO2.getBytes());
                o.f(strB, "getMD5String(...)");
                lVar2.field_mediaId = "upload_".concat(strB);
                lVar2.field_fullpath = strO2;
                lVar2.field_thumbpath = strO2;
                lVar2.field_talker = "";
                lVar2.field_needStorage = true;
                lVar2.field_fileType = 20304;
                lVar2.field_appType = 251;
                lVar2.field_bzScene = 2;
                lVar2.A = 120;
                lVar2.B = 300;
                lVar2.field_priority = 2;
                ((wv.l) ((z) n0.c(z.class))).fa(lVar2);
            }
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
