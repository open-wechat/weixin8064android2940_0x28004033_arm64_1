package s54;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import d30.z;
import java.lang.reflect.InvocationTargetException;
import r44.f0;

/* loaded from: classes7.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f352087d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f352088e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b64.f f352089f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f352090g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f352091h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(String str, String str2, b64.f fVar, Bitmap bitmap, String str3) {
        super(0);
        this.f352087d = str;
        this.f352088e = str2;
        this.f352089f = fVar;
        this.f352090g = bitmap;
        this.f352091h = str3;
    }

    @Override // di5.a
    public final Object invoke() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        StringBuilder sb6 = new StringBuilder("triggerDownloadThumb update ");
        String str = this.f352087d;
        sb6.append(str);
        sb6.append(' ');
        String str2 = this.f352088e;
        sb6.append(str2);
        m2.j("MicroMsg.TextStatus.StatusImgHandler", sb6.toString(), null);
        j54.a aVarH = f0.f341985a.H();
        b64.f fVar = this.f352089f;
        String field_StatusID = fVar.field_StatusID;
        kotlin.jvm.internal.o.f(field_StatusID, "field_StatusID");
        b64.f fVarR = aVarH.r(field_StatusID);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (fVarR != null) {
            m2.j("MicroMsg.TextStatus.StatusImgHandler", "triggerDownloadThumb update " + str2 + ' ' + str, null);
            w.c(this.f352090g, str2);
            Bitmap bitmapB = w.b(str2);
            StringBuilder sb7 = new StringBuilder("triggerDownloadThumb: cache bitmap statusId=");
            sb7.append(fVar.field_StatusID);
            sb7.append(", imgUrl=");
            String str3 = this.f352091h;
            sb7.append(str3);
            m2.j("MicroMsg.TextStatus.StatusImgHandler", sb7.toString(), null);
            ((c30.i) ((z) n0.c(z.class))).ya(str3, bitmapB);
        } else {
            m2.e("MicroMsg.TextStatus.StatusImgHandler", "triggerDownloadThumb TextStatus is null", null);
        }
        return f0Var;
    }
}
