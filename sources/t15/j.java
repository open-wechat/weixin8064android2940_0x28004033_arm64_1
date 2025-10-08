package t15;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.ui.matrix.MatrixBaseLeakResultUI;
import com.tencent.mm.ui.xa;

/* loaded from: classes7.dex */
public final class j implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MatrixBaseLeakResultUI f360269d;

    public j(MatrixBaseLeakResultUI matrixBaseLeakResultUI) {
        this.f360269d = matrixBaseLeakResultUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        StringBuilder sb6 = new StringBuilder("(");
        MatrixBaseLeakResultUI matrixBaseLeakResultUI = this.f360269d;
        sb6.append(matrixBaseLeakResultUI.e);
        sb6.append(')');
        String string = sb6.toString();
        MatrixBaseLeakResultUI matrixBaseLeakResultUI2 = this.f360269d;
        if (matrixBaseLeakResultUI2.e <= 0) {
            string = "";
        }
        matrixBaseLeakResultUI2.addTextOptionMenu(1, matrixBaseLeakResultUI.getString(R.string.f46412v5) + string, new i(matrixBaseLeakResultUI), null, matrixBaseLeakResultUI.e <= 0 ? xa.GREEN : xa.NORMAL);
        int i16 = matrixBaseLeakResultUI.e - 1;
        matrixBaseLeakResultUI.e = i16;
        return i16 >= 0;
    }
}
