package b32;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.plugin.finder.service.m4;
import com.tencent.mm.plugin.finder.view.xl;
import dz0.w6;
import gl.d4;
import java.lang.ref.WeakReference;
import pp2.f5;

/* loaded from: classes2.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lf0.g f11554d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(lf0.g gVar) {
        super(0);
        this.f11554d = gVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        lf0.g gVar = this.f11554d;
        String strOptString = gVar.optString(d4.COL_USERNAME);
        String strOptString2 = gVar.optString("nickname");
        String strOptString3 = gVar.optString("headUrl");
        String strOptString4 = gVar.optString("signature");
        int iOptInt = gVar.optInt("profileRefScene");
        gVar.optString("extRelationInfo");
        Intent intent = new Intent();
        s1 s1Var = new s1();
        kotlin.jvm.internal.o.d(strOptString);
        s1Var.field_username = strOptString;
        kotlin.jvm.internal.o.d(strOptString2);
        s1Var.field_nickname = strOptString2;
        kotlin.jvm.internal.o.d(strOptString3);
        s1Var.field_avatarUrl = strOptString3;
        kotlin.jvm.internal.o.d(strOptString4);
        s1Var.field_signature = strOptString4;
        ((f5) bv4.n0.c(f5.class)).getClass();
        xl xlVar = xl.f125343a;
        xlVar.b(s1Var, intent);
        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
        String strC = m4.f118706a.c(strOptString, 3);
        intent.putExtra("IsPoster", true);
        intent.putExtra("Action", 1);
        intent.putExtra("hideSendMsg", true);
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        if ((weakReferenceK != null ? (Activity) weakReferenceK.get() : null) == null) {
            weakReferenceK = com.tencent.mm.app.x.INSTANCE.j();
        }
        Activity activity = weakReferenceK != null ? (Activity) weakReferenceK.get() : null;
        if (activity != null) {
            intent.putExtra("SessionId", strC);
            ((f5) bv4.n0.c(f5.class)).getClass();
            xlVar.g(activity, intent, iOptInt);
        }
        return oh5.f0.f319900a;
    }
}
