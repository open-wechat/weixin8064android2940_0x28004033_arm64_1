package u21;

import android.text.TextUtils;
import com.google.android.gms.stats.CodePackage;
import java.io.IOException;
import java.net.URL;

/* loaded from: classes8.dex */
public class a implements rn5.i {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w21.b f369111d;

    public a(d dVar, w21.b bVar) {
        this.f369111d = bVar;
    }

    @Override // tn5.b
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void call(rn5.r rVar) throws IOException {
        String strA = this.f369111d.a(CodePackage.LOCATION);
        if (TextUtils.isEmpty(strA)) {
            rVar.onError(new Throwable("mDevice location is empty"));
            return;
        }
        try {
            URL url = new URL(strA);
            t21.c cVarB = new l0().b(url.openStream());
            if (cVarB != null) {
                cVarB.f360303a = strA;
                cVarB.f360304b = url.getHost();
                cVarB.f360305c = url.getPort();
            }
            rVar.a(cVarB);
            rVar.d();
        } catch (IOException e16) {
            rVar.onError(e16.getCause());
            r21.b.c("DlnaRepositoryImpl", e16, "");
        }
    }
}
