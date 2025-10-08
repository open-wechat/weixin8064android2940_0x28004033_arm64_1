package th1;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.MMFilterDialog;
import com.tencent.mm.ui.widget.dialog.u2;
import com.tencent.mm.ui.widget.dialog.v2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class w0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f364552d;

    /* renamed from: e, reason: collision with root package name */
    public ft4.f f364553e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f364552d = new ArrayList();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        View rootView = getRootView();
        ft4.f fVarD3 = this.f364553e;
        if (fVarD3 == null) {
            fVarD3 = D3();
            this.f364553e = fVarD3;
        }
        if (fVarD3 == null) {
            return;
        }
        int i16 = ((b2) fVarD3.getState()).f364423g;
        ArrayList arrayList = this.f364552d;
        if (i16 == 1) {
            String[] stringArray = getResources().getStringArray(R.array.f34864b0);
            kotlin.jvm.internal.o.f(stringArray, "getStringArray(...)");
            arrayList.add(new oh5.l(stringArray[0], o0.f364507d));
            arrayList.add(new oh5.l(stringArray[1], o0.f364508e));
        } else if (i16 == 2) {
            String[] stringArray2 = getResources().getStringArray(R.array.f34864b0);
            kotlin.jvm.internal.o.f(stringArray2, "getStringArray(...)");
            arrayList.add(new oh5.l(stringArray2[2], o0.f364509f));
            arrayList.add(new oh5.l(stringArray2[3], o0.f364510g));
        } else {
            if (i16 != 3) {
                ((MMFilterDialog) rootView.findViewById(R.id.e4a)).setVisibility(8);
                return;
            }
            String[] stringArray3 = getResources().getStringArray(R.array.f34864b0);
            kotlin.jvm.internal.o.f(stringArray3, "getStringArray(...)");
            arrayList.add(new oh5.l(stringArray3[0], o0.f364507d));
            arrayList.add(new oh5.l(stringArray3[1], o0.f364508e));
            arrayList.add(new oh5.l(stringArray3[2], o0.f364509f));
            arrayList.add(new oh5.l(stringArray3[3], o0.f364510g));
        }
        v0 v0Var = new v0(this, fVarD3);
        MMFilterDialog mMFilterDialog = (MMFilterDialog) rootView.findViewById(R.id.e4a);
        mMFilterDialog.setVisibility(0);
        mMFilterDialog.setBackgroundColor(getColor(R.color.f35330a));
        mMFilterDialog.setLayoutStyle(u2.AlignLeft);
        mMFilterDialog.setSheetType(v2.Null);
        mMFilterDialog.setFilterItemList(ph5.b0.c(v0Var));
        fVarD3.r(getActivity(), new p0(this, fVarD3, v0Var));
        ft4.f fVarD32 = this.f364553e;
        if (fVarD32 == null) {
            fVarD32 = D3();
            this.f364553e = fVarD32;
        }
        if (fVarD32 != null) {
            fVarD32.l3(getActivity(), u0.f364540d);
        }
    }
}
