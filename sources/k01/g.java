package k01;

import android.app.ProgressDialog;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.ui.component.UIComponent;
import di5.p;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes13.dex */
public final class g extends UIComponent implements u0 {

    /* renamed from: d */
    public a f285343d;

    /* renamed from: e */
    public ProgressDialog f285344e;

    /* renamed from: f */
    public p f285345f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        j1.d().a(701, this);
        j1.d().a(252, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        j1.d().s(701, this);
        j1.d().s(252, this);
        ProgressDialog progressDialog = this.f285344e;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        this.f285344e = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0135  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r9, int r10, java.lang.String r11, com.tencent.mm.modelbase.n1 r12) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k01.g.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
