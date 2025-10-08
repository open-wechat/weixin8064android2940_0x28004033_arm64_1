package pa4;

import android.widget.Toast;
import com.tencent.mm.plugin.updater.xlabupdater.XUpdateDownloadUI;

/* loaded from: classes6.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ XUpdateDownloadUI f326204d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(XUpdateDownloadUI xUpdateDownloadUI) {
        super(0);
        this.f326204d = xUpdateDownloadUI;
    }

    @Override // di5.a
    public Object invoke() {
        Toast.makeText(this.f326204d.getContext(), "fail", 0).show();
        return oh5.f0.f319900a;
    }
}
