package xp4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class t0 implements com.tencent.mm.ui.widget.dialog.c0 {

    /* renamed from: a */
    public final /* synthetic */ View f426110a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f426111b;

    /* renamed from: c */
    public final /* synthetic */ String f426112c;

    /* renamed from: d */
    public final /* synthetic */ List f426113d;

    public t0(View view, ArrayList arrayList, String str, List list) {
        this.f426110a = view;
        this.f426111b = arrayList;
        this.f426112c = str;
        this.f426113d = list;
    }

    @Override // com.tencent.mm.ui.widget.dialog.c0
    public void a(boolean z16) {
        x8.s0(this.f426110a);
        ArrayList arrayList = this.f426111b;
        if (arrayList.size() == 0 && z16 && !x8.K0(this.f426112c)) {
            List<String> list = this.f426113d;
            if (x8.L0(list)) {
                return;
            }
            for (String str : list) {
                ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                arrayList.add(nt0.x1.c(str));
            }
        }
    }
}
