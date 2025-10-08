package f55;

import android.R;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k55.t;
import k55.u;

/* loaded from: classes12.dex */
public class a implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f226033a;

    public a(g gVar) {
        this.f226033a = gVar;
    }

    @Override // k55.u
    public void a(View view, t tVar, String str) {
        g gVar = this.f226033a;
        gVar.getClass();
        int i16 = tVar.f286518b;
        CustomTextView customTextView = gVar.f226049i;
        switch (i16) {
            case R.id.selectAll:
                customTextView.g0();
                break;
            case R.id.cut:
                customTextView.b0(R.id.cut);
                break;
            case R.id.copy:
                customTextView.b0(R.id.copy);
                break;
            case R.id.paste:
                customTextView.b0(R.id.paste);
                break;
        }
        Map map = gVar.f226053m;
        int i17 = tVar.f286518b;
        if (((HashMap) map).containsKey(Integer.valueOf(i17)) && customTextView.getAdaptText() != null) {
            try {
                customTextView.getAdaptText().onTextContextMenuItem(i17);
            } catch (Throwable th6) {
                m2.n("cmEdit.OperateWindow", th6, "adaptText item err %s %s", tVar.f286517a, Integer.valueOf(i17));
                d55.b.a(11);
            }
            customTextView.s0();
        }
        if (customTextView.getMenuCallback() != null) {
            customTextView.getMenuCallback().a(view, tVar, str);
        }
    }

    @Override // k55.u
    public void b(List list, int i16) {
    }
}
