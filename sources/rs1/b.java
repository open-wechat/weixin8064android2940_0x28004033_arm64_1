package rs1;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import pp4.g0;

/* loaded from: classes4.dex */
public class b implements g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f348926a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f348927b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f348928c;

    public b(Context context, Intent intent, j jVar) {
        this.f348926a = context;
        this.f348927b = intent;
        this.f348928c = jVar;
    }

    @Override // pp4.g0
    public void a(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.DownloadAppUtil", "onRequestPermissionsResult, resultCode = %d", Integer.valueOf(i17));
        Intent intent2 = this.f348927b;
        j jVar = this.f348928c;
        if (i17 == -1) {
            try {
                Context context = this.f348926a;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/downloader/util/DownloadAppUtil$2", "onRequestPermissionsResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/downloader/util/DownloadAppUtil$2", "onRequestPermissionsResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (Exception e16) {
                m2.n("MicroMsg.DownloadAppUtil", e16, "install app failed! %s", intent2);
            }
            if (jVar != null) {
                jVar.b(true);
                jVar.a(true);
                return;
            }
            return;
        }
        Context context2 = this.f348926a;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/downloader/util/DownloadAppUtil$2", "onRequestPermissionsResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/downloader/util/DownloadAppUtil$2", "onRequestPermissionsResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        m2.e("MicroMsg.DownloadAppUtil", "no get!!!", null);
        co.a.makeText(a3.f181960a, R.string.h9z, 1).show();
        if (jVar != null) {
            jVar.b(false);
            jVar.a(false);
        }
    }
}
