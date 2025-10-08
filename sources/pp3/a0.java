package pp3;

import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUplogUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.picker.b0;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class a0 implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a */
    public final /* synthetic */ boolean f329649a;

    /* renamed from: b */
    public final /* synthetic */ b0 f329650b;

    /* renamed from: c */
    public final /* synthetic */ FixToolsUplogUI f329651c;

    public a0(FixToolsUplogUI fixToolsUplogUI, boolean z16, b0 b0Var) {
        this.f329651c = fixToolsUplogUI;
        this.f329649a = z16;
        this.f329650b = b0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        Boolean boolValueOf = Boolean.valueOf(z16);
        boolean z17 = this.f329649a;
        m2.j("MicroMsg.FixToolsUplogUI", "Picked hour: %s, %s, %s, %s", boolValueOf, obj, obj2, Boolean.valueOf(z17));
        if (z16) {
            if (z17) {
                FixToolsUplogUI.f150709u = (String) obj;
            } else {
                FixToolsUplogUI.f150710v = (String) obj;
            }
            FixToolsUplogUI fixToolsUplogUI = this.f329651c;
            ArrayList arrayList = fixToolsUplogUI.f150720r;
            int iIndexOf = arrayList.indexOf(FixToolsUplogUI.f150709u);
            ArrayList arrayList2 = fixToolsUplogUI.f150721s;
            int iIndexOf2 = arrayList2.indexOf(FixToolsUplogUI.f150710v);
            if (iIndexOf < 0 || iIndexOf2 < 0) {
                m2.e("MicroMsg.FixToolsUplogUI", "index of hours < 0! %s, %s", Integer.valueOf(iIndexOf), Integer.valueOf(iIndexOf2));
            }
            if (iIndexOf > iIndexOf2) {
                if (z17) {
                    FixToolsUplogUI.f150710v = (String) arrayList2.get(iIndexOf);
                } else {
                    FixToolsUplogUI.f150709u = (String) arrayList.get(iIndexOf2);
                }
            }
            fixToolsUplogUI.f150716n.setText(FixToolsUplogUI.f150709u);
            fixToolsUplogUI.f150717o.setText(FixToolsUplogUI.f150710v);
        }
        this.f329650b.d();
    }
}
