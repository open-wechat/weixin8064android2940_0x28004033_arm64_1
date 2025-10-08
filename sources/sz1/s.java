package sz1;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetectaction.ui.FaceAgreementUI;
import com.tencent.mm.plugin.flash.permission.FaceFlashPermissionUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceAgreementUI f359816d;

    public s(FaceAgreementUI faceAgreementUI) {
        this.f359816d = faceAgreementUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/facedetectaction/ui/FaceAgreementUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FaceAgreementUI faceAgreementUI = this.f359816d;
        m2.j("MicroMsg.FaceAgreementUI", "needShowProtocal : %s", Boolean.valueOf(faceAgreementUI.f94669s));
        if (faceAgreementUI.f94669s) {
            faceAgreementUI.f94670t = true;
            o3 o3Var = new o3(faceAgreementUI.getContext(), 1, 3);
            faceAgreementUI.f94668r = o3Var;
            o3Var.m(faceAgreementUI.getString(R.string.c6c), faceAgreementUI.getString(R.string.c6_));
            o3 o3Var2 = faceAgreementUI.f94668r;
            z zVar = new z(faceAgreementUI);
            a0 a0Var = new a0(faceAgreementUI);
            o3Var2.D = zVar;
            o3Var2.E = a0Var;
            View viewInflate = View.inflate(faceAgreementUI.getContext(), R.layout.a_y, null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.dmi);
            if (x8.K0(faceAgreementUI.f94664n)) {
                textView.setText(faceAgreementUI.getString(R.string.c6b));
            } else {
                textView.setText(faceAgreementUI.f94664n);
            }
            oj.o0(textView.getPaint(), 0.8f);
            faceAgreementUI.f94668r.r(viewInflate);
            View viewInflate2 = View.inflate(faceAgreementUI.getContext(), R.layout.a_x, null);
            TextView textView2 = (TextView) viewInflate2.findViewById(R.id.dmh);
            faceAgreementUI.f94662i = textView2;
            oj.o0(textView2.getPaint(), 0.8f);
            String str = faceAgreementUI.f94663m;
            TextView textView3 = faceAgreementUI.f94662i;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(String.format(str, k2.f(faceAgreementUI)));
            ArrayList arrayList3 = new ArrayList();
            String string = !x8.K0(faceAgreementUI.f94665o) ? faceAgreementUI.f94665o : faceAgreementUI.getString(R.string.c6e);
            arrayList3.add(string);
            SpannableString spannableString = new SpannableString(string);
            for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                String str2 = (String) arrayList3.get(i16);
                int iIndexOf = string.indexOf(str2);
                int length = str2.length() + iIndexOf;
                if (iIndexOf >= 0 && length <= string.length()) {
                    spannableString.setSpan(new c0((String) arrayList2.get(i16), a3.f181960a.getResources().getColor(R.color.f36137vo), a3.f181960a.getResources().getColor(R.color.BW_0_Alpha_0_2), true, new x(faceAgreementUI, faceAgreementUI)), iIndexOf, length, 17);
                }
            }
            if (textView3 != null) {
                textView3.setText(spannableString);
                textView3.setOnTouchListener(new y(faceAgreementUI, spannableString, textView3));
            }
            faceAgreementUI.f94668r.j(viewInflate2);
            faceAgreementUI.f94668r.A();
        } else {
            Intent intent = new Intent(faceAgreementUI, (Class<?>) FaceFlashPermissionUI.class);
            Bundle extras = faceAgreementUI.getIntent().getExtras();
            if (extras != null) {
                intent.putExtras(extras);
            }
            intent.putExtra("needContract", faceAgreementUI.f94669s);
            faceAgreementUI.startActivityForResult(intent, 1);
            g0.INSTANCE.idkeyStat(917L, 67L, 1L, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/facedetectaction/ui/FaceAgreementUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
