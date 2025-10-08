package ko1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanAllMessagesUI;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f292427d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f292428e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f292429f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CleanAllMessagesUI f292430g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextView f292431h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f292432i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ b0 f292433m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(View view, View view2, View view3, CleanAllMessagesUI cleanAllMessagesUI, TextView textView, View view4, b0 b0Var) {
        super(0);
        this.f292427d = view;
        this.f292428e = view2;
        this.f292429f = view3;
        this.f292430g = cleanAllMessagesUI;
        this.f292431h = textView;
        this.f292432i = view4;
        this.f292433m = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f292427d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$2$realClean$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$2$realClean$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f292428e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$2$realClean$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$2$realClean$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f292429f;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$2$realClean$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$2$realClean$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f292430g.setBackBtnVisible(false);
        this.f292430g.setBackBtn(q.f292374d);
        this.f292430g.addOnBackPressListener(r.f292400a);
        this.f292431h.setText(this.f292430g.getString(R.string.a_y, 0));
        View view4 = this.f292432i;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$2$realClean$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$2$realClean$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        CleanAllMessagesUI cleanAllMessagesUI = this.f292430g;
        b0 b0Var = this.f292433m;
        cleanAllMessagesUI.getClass();
        CancellationSignal cancellationSignal = new CancellationSignal();
        cleanAllMessagesUI.f90265e = cancellationSignal;
        ((rd5.t0) rd5.t0.f344539d).a(new k(cancellationSignal, b0Var));
        return oh5.f0.f319900a;
    }
}
