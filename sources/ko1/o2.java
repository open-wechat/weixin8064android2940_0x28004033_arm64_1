package ko1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import vz0.s$$a;

/* loaded from: classes7.dex */
public class o2 implements p2 {

    /* renamed from: a, reason: collision with root package name */
    public final long f292330a = System.currentTimeMillis();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f292331b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f292332c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f292333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f292334e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f292335f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f292336g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f292337h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f292338i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f292339j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ CleanChattingBaseUI f292340k;

    public o2(CleanChattingBaseUI cleanChattingBaseUI, TextView textView, View view, long j16, View view2, TextView textView2, TextView textView3, com.tencent.mm.ui.widget.dialog.o3 o3Var, View view3, int i16) {
        this.f292340k = cleanChattingBaseUI;
        this.f292331b = textView;
        this.f292332c = view;
        this.f292333d = j16;
        this.f292334e = view2;
        this.f292335f = textView2;
        this.f292336g = textView3;
        this.f292337h = o3Var;
        this.f292338i = view3;
        this.f292339j = i16;
    }

    public long a(boolean z16, long j16) {
        TextView textView = this.f292331b;
        textView.setVisibility(0);
        View view = this.f292332c;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI$4", "onDone", "(ZJ)J", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI$4", "onDone", "(ZJ)J", "android/view/View_EXEC_", "setVisibility", "(I)V");
        long j17 = this.f292333d;
        long j18 = j16 > j17 ? j17 : j16;
        TextView textView2 = this.f292336g;
        TextView textView3 = this.f292335f;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f292337h;
        CleanChattingBaseUI cleanChattingBaseUI = this.f292340k;
        if (z16) {
            View view2 = this.f292334e;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI$4", "onDone", "(ZJ)J", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI$4", "onDone", "(ZJ)J", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView3.setText(cleanChattingBaseUI.getString(R.string.b8k));
            textView2.setText(cleanChattingBaseUI.getString(R.string.d4c, ho1.l0.b(j18), ho1.l0.b(j17 - j18)));
            textView.setTextColor(cleanChattingBaseUI.getColor(R.color.abs));
            o3Var.v(0);
            o3Var.w(cleanChattingBaseUI.getString(R.string.f46425vi));
        } else {
            View view3 = this.f292338i;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI$4", "onDone", "(ZJ)J", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI$4", "onDone", "(ZJ)J", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView3.setText(cleanChattingBaseUI.getString(this.f292339j == 1 ? R.string.d1e : R.string.d1f));
            textView2.setText(cleanChattingBaseUI.getString(R.string.f46886d74, ho1.l0.b(j18)));
            o3Var.v(1);
            o3Var.w(cleanChattingBaseUI.getString(R.string.d1x));
        }
        Objects.requireNonNull(o3Var);
        o3Var.F = new s$$a(o3Var);
        return j18;
    }

    public void b(int i16, int i17) {
        if (i17 <= 0) {
            i17 = 1;
        }
        if (i16 > i17) {
            i16 = i17;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f292330a;
        CleanChattingBaseUI cleanChattingBaseUI = this.f292340k;
        if (jCurrentTimeMillis > 10000) {
            this.f292336g.setText(cleanChattingBaseUI.getString(R.string.d4a, Long.valueOf(((((jCurrentTimeMillis / i16) * i17) - jCurrentTimeMillis) / 60000) + 1)));
        }
        this.f292335f.setText(cleanChattingBaseUI.getString(R.string.b8w, Integer.valueOf((i16 * 100) / i17)));
    }
}
