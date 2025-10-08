package com.tencent.mm.feature.lite;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class k0 implements qf5.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63281a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f63282b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Intent f63283c;

    public k0(i iVar, int i16, Context context, Intent intent) {
        this.f63281a = i16;
        this.f63282b = context;
        this.f63283c = intent;
    }

    @Override // qf5.k
    public void a() {
        Intent intent = this.f63283c;
        int i16 = this.f63281a;
        if (i16 > 0) {
            ((FragmentActivity) this.f63282b).startActivityForResult(intent, i16);
            return;
        }
        Context context = this.f63282b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/lite/LiteAppFeatureService$29", "onCallback", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/lite/LiteAppFeatureService$29", "onCallback", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
