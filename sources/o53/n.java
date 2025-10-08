package o53;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f316683d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f316684e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f316685f;

    public n(r rVar, String str, String str2, Context context) {
        this.f316683d = str;
        this.f316684e = str2;
        this.f316685f = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/messenger/PluginMessenger$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("Contact_User", this.f316683d);
        intent.putExtra("AntispamTicket", this.f316684e);
        oq4.l.n(this.f316685f, Scopes.PROFILE, ".ui.ContactInfoUI", intent, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/messenger/PluginMessenger$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
