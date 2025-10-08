package ko1;

import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanFilterDialog;
import java.util.Calendar;

/* loaded from: classes7.dex */
public final class o5 implements com.tencent.mm.ui.widget.picker.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Calendar f292352a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long[] f292353b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f292354c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView[] f292355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanFilterDialog f292356e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Button f292357f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f292358g;

    public o5(Calendar calendar, long[] jArr, int i16, TextView[] textViewArr, CleanFilterDialog cleanFilterDialog, Button button, TextView textView) {
        this.f292352a = calendar;
        this.f292353b = jArr;
        this.f292354c = i16;
        this.f292355d = textViewArr;
        this.f292356e = cleanFilterDialog;
        this.f292357f = button;
        this.f292358g = textView;
    }

    @Override // com.tencent.mm.ui.widget.picker.n
    public final void onResult(boolean z16, int i16, int i17, int i18) {
        if (z16) {
            this.f292352a.set(i16, i17 - 1, i18, 0, 0, 0);
            Calendar calendar = this.f292352a;
            calendar.clear(14);
            long timeInMillis = calendar.getTimeInMillis();
            int i19 = this.f292354c;
            if (i19 != 0) {
                timeInMillis = (long) Math.min(System.currentTimeMillis(), timeInMillis + 86399999);
            }
            long[] jArr = this.f292353b;
            jArr[i19] = timeInMillis;
            CleanFilterDialog.c(jArr, this.f292355d, this.f292356e, this.f292357f, this.f292358g);
        }
    }
}
