package com.tencent.mm.model.gdpr;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import com.tencent.mm.model.gdpr.ui.MPGdprPolicyUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class c implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ b f66265a;

    /* renamed from: b */
    public final /* synthetic */ Context f66266b;

    /* renamed from: c */
    public final /* synthetic */ a f66267c;

    /* renamed from: d */
    public final /* synthetic */ String f66268d;

    public c(b bVar, Context context, a aVar, String str) {
        this.f66265a = bVar;
        this.f66266b = context;
        this.f66267c = aVar;
        this.f66268d = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            return null;
        }
        final Handler handler = new Handler(Looper.getMainLooper());
        ResultReceiver resultReceiver = new ResultReceiver(handler) { // from class: com.tencent.mm.model.gdpr.MPGdprPolicyUtil$1$1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i16, Bundle bundle) {
                this.f66259d.f66265a.a(i16 > 0 ? 0 : 1);
            }
        };
        Context context = this.f66266b;
        Intent intentPutExtra = new Intent(context, (Class<?>) MPGdprPolicyUI.class).putExtra("MPGdprPolicyUI_KEY_BUSINESS", this.f66267c.f66263d).putExtra("MPGdprPolicyUI_KEY_APPID", this.f66268d).putExtra("MPGdprPolicyUI_KEY_RECEIVER", resultReceiver);
        if (!(context instanceof Activity)) {
            intentPutExtra.addFlags(268435456);
        }
        Context context2 = this.f66266b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentPutExtra);
        Collections.reverse(arrayList);
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/model/gdpr/MPGdprPolicyUtil$1", "call", "(Ljava/lang/Boolean;)Ljava/lang/Void;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/model/gdpr/MPGdprPolicyUtil$1", "call", "(Ljava/lang/Boolean;)Ljava/lang/Void;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return null;
    }
}
