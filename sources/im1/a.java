package im1;

import android.text.TextUtils;
import com.tencent.mm.storage.y2;
import gm1.t0;
import rg0.j1;

/* loaded from: classes8.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f270918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f270919e;

    public a(b bVar, boolean z16, boolean z17) {
        this.f270918d = z16;
        this.f270919e = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        Long l16;
        if (this.f270918d && (l16 = (Long) j1.u().d().m(y2.USERINFO_CARD_REQUENCE_LONG_SYNC, 0L)) != null && l16.longValue() == 0) {
            t0.Ra().a();
        }
        if (this.f270919e && TextUtils.isEmpty((String) j1.u().d().m(y2.USERINFO_CARD_LAYOUT_BUF_DATA_STRING_SYNC, null))) {
            t0.aa().a(1);
        }
    }
}
