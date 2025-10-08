package fe0;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;

/* loaded from: classes7.dex */
public final class f implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f227982d;

    public f(di5.l lVar) {
        this.f227982d = lVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            String string = bundle.getString("BUNDLE_KEY_LAST_INFO");
            if (!(string == null || string.length() == 0)) {
                i iVar = i.f227985a;
                zn4.a aVar = new zn4.a();
                i.f227986b = aVar;
                aVar.fromXml(string);
            }
            this.f227982d.invoke(bundle);
        }
    }
}
