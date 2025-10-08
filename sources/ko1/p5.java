package ko1;

import android.content.res.Resources;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanFilterDialog;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.Calendar;

/* loaded from: classes7.dex */
public final class p5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView[] f292368d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanFilterDialog f292369e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long[] f292370f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Button f292371g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextView f292372h;

    public p5(TextView[] textViewArr, CleanFilterDialog cleanFilterDialog, long[] jArr, Button button, TextView textView) {
        this.f292368d = textViewArr;
        this.f292369e = cleanFilterDialog;
        this.f292370f = jArr;
        this.f292371g = button;
        this.f292372h = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View v16) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$showTimePickerDialog$popupDatePicker$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        Calendar calendar = Calendar.getInstance();
        int i16 = v16 == this.f292368d[0] ? 0 : 1;
        com.tencent.mm.ui.widget.picker.o oVar = new com.tencent.mm.ui.widget.picker.o(this.f292369e.getContext());
        long[] jArr = this.f292370f;
        oVar.f198901o = new o5(calendar, jArr, i16, this.f292368d, this.f292369e, this.f292371g, this.f292372h);
        calendar.setTimeInMillis(jArr[i16]);
        oVar.d(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
        calendar.setTimeInMillis(System.currentTimeMillis());
        oVar.e(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
        oVar.f(TXLiveConstants.PLAY_EVT_CHANGE_ROTATION, 1, 21);
        oVar.h();
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$showTimePickerDialog$popupDatePicker$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
