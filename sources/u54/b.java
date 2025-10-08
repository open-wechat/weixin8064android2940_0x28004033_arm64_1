package u54;

import android.util.Base64;
import b64.f;
import com.tencent.mm.sdk.platformtools.m2;
import e54.x;
import e64.b0;
import e64.n1;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public abstract class b {
    public static final f a(n1 n1Var) {
        o.g(n1Var, "<this>");
        f fVar = new f();
        fVar.field_UserName = tf1.a.a();
        fVar.field_StatusID = n1Var.f219249d;
        fVar.field_referenceCount = n1Var.f219254i;
        fVar.field_LikeCount = n1Var.f219252g;
        fVar.field_CommentCount = n1Var.f219256n;
        String str = n1Var.f219257o;
        if (!(str == null || str.length() == 0)) {
            fVar.field_PrivateInfo = Base64.decode(n1Var.f219257o, 0);
        }
        b0 b0Var = new b0();
        try {
            b0Var.parseFrom(Base64.decode(n1Var.f219251f, 0));
            x.f218689d.l(fVar, b0Var);
        } catch (Throwable th6) {
            m2.n("TextStatusHistory", th6, "parse TextStatusHistory err id" + n1Var.f219249d, new Object[0]);
        }
        return fVar;
    }
}
