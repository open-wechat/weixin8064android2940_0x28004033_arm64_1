package b32;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.assist.w1;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Collections;
import wq4.k21;
import wq4.rv1;

/* loaded from: classes.dex */
public final class w implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11664a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11665b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f11666c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f11667d;

    public w(String str, String str2, Context context, kotlin.jvm.internal.h0 h0Var) {
        this.f11664a = str;
        this.f11665b = str2;
        this.f11666c = context;
        this.f11667d = h0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        k21 k21Var;
        FinderContact finderContact;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && (k21Var = (k21) fVar.f66523d) != null && (finderContact = (FinderContact) k21Var.getCustom(3)) != null) {
            h.f11556a.k(finderContact);
            rv1 rv1Var = new rv1();
            rv1Var.set(4, this.f11664a);
            Intent intent = new Intent();
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_CONTACT", this.f11665b);
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_INFO", rv1Var.toByteArray());
            kotlin.jvm.internal.o.f(a3.f181960a, "getContext(...)");
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_VISITOR", !kotlin.jvm.internal.o.b(np2.c.e(r11), r2));
            Context contextB = this.f11666c;
            if (!(contextB instanceof Activity)) {
                contextB = w1.f97146a.b();
            }
            zp2.v0 v0Var = zp2.v0.f446720a;
            intent.setClass(contextB, (Class) ((oh5.n) zp2.v0.E).getValue());
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            Context context = contextB;
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/api/FinderRouterApi", "enterFinderLiveNoticeQrCodeUI$realGoToNoticePage", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            contextB.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/api/FinderRouterApi", "enterFinderLiveNoticeQrCodeUI$realGoToNoticePage", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        kotlin.jvm.internal.h0 h0Var = this.f11667d;
        r3 r3Var = (r3) h0Var.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        h0Var.f292782d = null;
        return oh5.f0.f319900a;
    }
}
