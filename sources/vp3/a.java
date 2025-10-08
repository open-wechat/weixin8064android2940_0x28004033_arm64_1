package vp3;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.setting.ui.setting.rb;
import com.tencent.mm.plugin.setting.ui.setting.x8;
import com.tencent.mm.ui.container.MMCommonActivity;
import d05.j0;
import j45.t;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;
import oh5.f0;
import rg0.j1;

/* loaded from: classes.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f385366d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(0);
        this.f385366d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        c cVar = this.f385366d;
        cVar.getClass();
        Object objL = j1.u().d().l(5, null);
        String str = objL instanceof String ? (String) objL : null;
        Intent intent = new Intent(cVar.getContext(), (Class<?>) MMCommonActivity.class);
        j0.a(intent, rb.class);
        t.e(intent, true);
        intent.putExtra("BINDED_EMAIL", str);
        j0.a(intent, x8.class);
        Activity context = cVar.getContext();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(1);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/uic/SettingsUserInfoStatusUIC", "handleEmailVerifiedSuccess", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        return f0.f319900a;
    }
}
