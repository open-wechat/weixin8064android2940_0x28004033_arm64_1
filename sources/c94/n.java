package c94;

import android.content.Context;
import android.content.Intent;
import bd0.p1;
import com.tencent.mm.sdk.platformtools.a3;
import gf5.vu;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;

/* loaded from: classes9.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f21071d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(di5.l lVar) {
        super(2);
        this.f21071d = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p1 p1Var = (p1) obj;
        Intent intent = (Intent) obj2;
        if (intent != null) {
            Context context = a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/ting/utils/TingPlatformHybridRouterCreator$handleOpenInner$1", "invoke", "(Lcom/tencent/mm/flutter/base/MMFlutterInstance;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/ting/utils/TingPlatformHybridRouterCreator$handleOpenInner$1", "invoke", "(Lcom/tencent/mm/flutter/base/MMFlutterInstance;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        if (p1Var != null) {
            vu vuVar = new vu();
            vuVar.f245610d = p1Var.f14378d;
            vuVar.f245611e[1] = true;
            di5.l lVar = this.f21071d;
            if (lVar != null) {
                lVar.invoke(vuVar);
            }
        }
        return f0.f319900a;
    }
}
