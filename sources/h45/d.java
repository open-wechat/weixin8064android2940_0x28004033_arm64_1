package h45;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes11.dex */
public class d extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f259073a;

    public d(j jVar) {
        this.f259073a = jVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        c cVar = c.Failed;
        j jVar = this.f259073a;
        if (i16 == 1000) {
            String str = (String) message.obj;
            if (str != null) {
                Context context = jVar.f259087h;
                if (context.checkCallingOrSelfPermission("android.permission.INTERNET") != 0) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setTitle("Error");
                    builder.setMessage("Application requires permission to access the Internet");
                    builder.create().show();
                } else {
                    new o(context, str, jVar).show();
                }
            } else {
                jVar.a(cVar);
            }
        }
        if (message.what == 1010) {
            c cVar2 = (c) message.obj;
            jVar.f259084e = false;
            if (cVar2 == cVar) {
                jVar.f259082c = null;
                jVar.e(null);
            }
            a aVar = jVar.f259086g;
            if (aVar != null) {
                aVar.c0(cVar2);
            }
        }
    }
}
