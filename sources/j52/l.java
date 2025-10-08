package j52;

import android.content.res.Resources;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.neattextview.textview.view.NeatTextView;
import zd2.q6;

/* loaded from: classes.dex */
public final class l extends UIComponent {

    /* renamed from: d */
    public String f277077d;

    /* renamed from: e */
    public boolean f277078e;

    /* renamed from: f */
    public boolean f277079f;

    /* renamed from: g */
    public final oh5.g f277080g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f277077d = "";
        this.f277078e = true;
        this.f277080g = oh5.h.a(new k(activity));
    }

    public static final void B3(l lVar, q6 q6Var, NeatTextView neatTextView, Button button) throws Resources.NotFoundException {
        String string;
        boolean z16 = false;
        if (lVar.f277079f) {
            neatTextView.b(lVar.getContext().getString(R.string.nnv));
            button.setEnabled(false);
            button.setTextColor(lVar.getContext().getResources().getColor(R.color.BW_0_Alpha_0_3));
            return;
        }
        button.setEnabled(true);
        if (q6Var.d()) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d3d);
            kotlin.jvm.internal.o.d(string);
        } else if (q6Var.f444033f == 1) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.ea7);
            kotlin.jvm.internal.o.d(string);
        } else if (q6Var.e()) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.nnt);
            kotlin.jvm.internal.o.d(string);
        } else if (ah0.v.y(q6Var.f444032e, 7)) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.ehc);
            kotlin.jvm.internal.o.d(string);
        } else if (q6Var.f444033f == 1) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.ea7);
            kotlin.jvm.internal.o.d(string);
        } else {
            int i16 = q6Var.f444032e;
            if (i16 == 8) {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eh4);
                kotlin.jvm.internal.o.d(string);
            } else {
                if (i16 == 16) {
                    string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.lvo);
                    kotlin.jvm.internal.o.d(string);
                } else {
                    if (ah0.v.y(i16, 8) && ah0.v.y(q6Var.f444032e, 16)) {
                        z16 = true;
                    }
                    if (z16) {
                        string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.lvv);
                        kotlin.jvm.internal.o.d(string);
                    } else {
                        string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.nnu);
                        kotlin.jvm.internal.o.d(string);
                    }
                }
            }
        }
        neatTextView.b(string);
        button.setTextColor(lVar.getContext().getResources().getColor(R.color.an));
    }

    public final x3 C3() {
        return (x3) ((oh5.n) this.f277080g).getValue();
    }
}
