package sh1;

import android.content.res.Resources;
import android.widget.ArrayAdapter;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;

/* loaded from: classes7.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CheckPackageContentUI f356398d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(CheckPackageContentUI checkPackageContentUI) {
        super(0);
        this.f356398d = checkPackageContentUI;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        CheckPackageContentUI checkPackageContentUI = this.f356398d;
        String[] stringArray = checkPackageContentUI.getResources().getStringArray(R.array.az);
        kotlin.jvm.internal.o.f(stringArray, "getStringArray(...)");
        ArrayAdapter arrayAdapter = new ArrayAdapter(checkPackageContentUI, R.layout.dx3, stringArray);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        return arrayAdapter;
    }
}
