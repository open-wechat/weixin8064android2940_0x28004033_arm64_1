package fu4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.app.x;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sensitive.ui.PermissionDialogUI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;
import yt4.g0;
import yt4.h0;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f233692d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f233693e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f233694f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(di5.l lVar, h0 h0Var, g0 g0Var) {
        super(0);
        this.f233692d = lVar;
        this.f233693e = h0Var;
        this.f233694f = g0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context;
        WeakReference weakReferenceI = x.INSTANCE.i();
        if (weakReferenceI == null || (context = (Activity) weakReferenceI.get()) == null) {
            context = a3.f181960a;
        }
        Intent intent = new Intent();
        di5.l lVar = PermissionDialogUI.f182708e;
        intent.putExtra("KEY_PERMISSION", this.f233693e.f439632d);
        intent.putExtra("KEY_BUSINESS", this.f233694f.f439616d);
        if (((context instanceof Activity) ^ true ? context : null) != null) {
            intent.addFlags(268435456);
        }
        intent.setClass(context, PermissionDialogUI.class);
        PermissionDialogUI.f182708e = this.f233692d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/sensitive/ui/PermissionSwitchCheckUtil$showBusinessRequestPermissionDialog$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/sensitive/ui/PermissionSwitchCheckUtil$showBusinessRequestPermissionDialog$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return f0.f319900a;
    }
}
