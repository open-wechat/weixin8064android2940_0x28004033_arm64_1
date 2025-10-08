package cl3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerResDownloadUI;

/* loaded from: classes.dex */
public final class b4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerResDownloadUI f24766d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(RepairerResDownloadUI repairerResDownloadUI) {
        super(0);
        this.f24766d = repairerResDownloadUI;
    }

    @Override // di5.a
    public Object invoke() {
        RepairerResDownloadUI repairerResDownloadUI = this.f24766d;
        ((TextView) repairerResDownloadUI.findViewById(R.id.knd)).setText(repairerResDownloadUI.e.toString());
        return oh5.f0.f319900a;
    }
}
