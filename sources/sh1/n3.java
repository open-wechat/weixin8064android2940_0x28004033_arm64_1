package sh1;

import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes7.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f356322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ph1.u f356323e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(SelectContactUI selectContactUI, ph1.u uVar) {
        super(3);
        this.f356322d = selectContactUI;
        this.f356323e = uVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        List selectList = (List) obj;
        ((Boolean) obj3).booleanValue();
        kotlin.jvm.internal.o.g(selectList, "selectList");
        kotlin.jvm.internal.o.g((String) obj2, "<anonymous parameter 1>");
        SelectContactUI selectContactUI = this.f356322d;
        String string = selectContactUI.getString(R.string.ig8);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        if (!selectList.isEmpty()) {
            LinearLayout linearLayout = selectContactUI.f87435n;
            if (linearLayout == null) {
                kotlin.jvm.internal.o.o("avatarLl");
                throw null;
            }
            linearLayout.setVisibility(0);
            Button button = selectContactUI.f87436o;
            if (button == null) {
                kotlin.jvm.internal.o.o("finishBtn");
                throw null;
            }
            button.setText(string + '(' + selectList.size() + ')');
            Button button2 = selectContactUI.f87436o;
            if (button2 == null) {
                kotlin.jvm.internal.o.o("finishBtn");
                throw null;
            }
            button2.setEnabled(true);
        } else {
            LinearLayout linearLayout2 = selectContactUI.f87435n;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.o.o("avatarLl");
                throw null;
            }
            linearLayout2.setVisibility(8);
            Button button3 = selectContactUI.f87436o;
            if (button3 == null) {
                kotlin.jvm.internal.o.o("finishBtn");
                throw null;
            }
            button3.setText(string);
            Button button4 = selectContactUI.f87436o;
            if (button4 == null) {
                kotlin.jvm.internal.o.o("finishBtn");
                throw null;
            }
            button4.setEnabled(false);
        }
        ph1.u uVar = this.f356323e;
        if (uVar.isSelectAll()) {
            TextView textView = selectContactUI.f87438q;
            if (textView == null) {
                kotlin.jvm.internal.o.o("selectAllTv");
                throw null;
            }
            textView.setText(R.string.a76);
        } else {
            TextView textView2 = selectContactUI.f87438q;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("selectAllTv");
                throw null;
            }
            textView2.setText(R.string.f46644a75);
        }
        long estimatedSize = uVar.getEstimatedSize();
        TextView textView3 = selectContactUI.f87437p;
        if (textView3 != null) {
            textView3.setText(estimatedSize > 0 ? selectContactUI.getString(R.string.mwm, x8.S1(estimatedSize)) : "");
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("estimatedSizeTv");
        throw null;
    }
}
