package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f180600d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f180601e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f180602f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f180603g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(c4 c4Var, Intent intent, x xVar, Context context, String str) {
        super(0);
        this.f180600d = c4Var;
        this.f180601e = intent;
        this.f180602f = context;
        this.f180603g = str;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var;
        this.f180600d.dismiss();
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        Intent intent = this.f180601e;
        if (intent != null) {
            String str = this.f180603g;
            if (str == null) {
                str = "";
            }
            r6 r6Var = new r6(z7.a(str));
            Context context = this.f180602f;
            intent.putExtra("android.intent.extra.STREAM", i1.a(context, r6Var));
            Intent intentCreateChooser = Intent.createChooser(intent, context.getString(R.string.f48488o24));
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentCreateChooser);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/otherway/OpenByOtherAppHelper$getAppList$1$1$1$onClick$1$onFinish$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/pluginsdk/ui/otherway/OpenByOtherAppHelper$getAppList$1$1$1$onClick$1$onFinish$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.OpenByOtherAppHelper", "launch chooser but intent is null", null);
        }
        return f0Var2;
    }
}
