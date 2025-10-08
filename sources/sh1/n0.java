package sh1;

import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final /* synthetic */ class n0 extends kotlin.jvm.internal.m implements di5.a {
    public n0(Object obj) {
        super(0, obj, CheckPackageContentUI.class, "updateHintView", "updateHintView()V", 0);
    }

    @Override // di5.a
    public Object invoke() {
        CheckPackageContentUI checkPackageContentUI = (CheckPackageContentUI) this.receiver;
        w wVar = checkPackageContentUI.f87389q;
        if (wVar == null) {
            kotlin.jvm.internal.o.o("conversationAdapter");
            throw null;
        }
        if (wVar.f356421f == 0) {
            TextView textView = checkPackageContentUI.f87387o;
            if (textView == null) {
                kotlin.jvm.internal.o.o("deleteHintTv");
                throw null;
            }
            textView.setVisibility(8);
            Button button = checkPackageContentUI.f87388p;
            if (button == null) {
                kotlin.jvm.internal.o.o("deleteBtn");
                throw null;
            }
            button.setEnabled(false);
        } else {
            TextView textView2 = checkPackageContentUI.f87387o;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("deleteHintTv");
                throw null;
            }
            textView2.setVisibility(0);
            Iterator it = checkPackageContentUI.f87394v.iterator();
            long j16 = 0;
            while (it.hasNext()) {
                s sVar = (s) it.next();
                j16 += sVar.f356380c ? sVar.f356379b : 0L;
            }
            String strE0 = x8.e0(j16);
            kotlin.jvm.internal.o.f(strE0, "getSizeKB(...)");
            TextView textView3 = checkPackageContentUI.f87387o;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("deleteHintTv");
                throw null;
            }
            textView3.setText(checkPackageContentUI.getString(R.string.mvi, strE0));
            Button button2 = checkPackageContentUI.f87388p;
            if (button2 == null) {
                kotlin.jvm.internal.o.o("deleteBtn");
                throw null;
            }
            button2.setEnabled(true);
        }
        w wVar2 = checkPackageContentUI.f87389q;
        if (wVar2 == null) {
            kotlin.jvm.internal.o.o("conversationAdapter");
            throw null;
        }
        if (wVar2.v()) {
            TextView textView4 = checkPackageContentUI.f87386n;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("selectAllTv");
                throw null;
            }
            textView4.setText(R.string.a76);
        } else {
            TextView textView5 = checkPackageContentUI.f87386n;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("selectAllTv");
                throw null;
            }
            textView5.setText(R.string.a75);
        }
        return oh5.f0.f319900a;
    }
}
