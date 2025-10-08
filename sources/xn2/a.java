package xn2;

import android.view.View;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.c0;
import java.util.ArrayList;
import java.util.List;
import nt0.x1;
import p53.u0;

/* loaded from: classes3.dex */
public class a implements c0 {

    /* renamed from: a */
    public final /* synthetic */ View f425460a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f425461b;

    /* renamed from: c */
    public final /* synthetic */ String f425462c;

    /* renamed from: d */
    public final /* synthetic */ List f425463d;

    public a(View view, ArrayList arrayList, String str, List list) {
        this.f425460a = view;
        this.f425461b = arrayList;
        this.f425462c = str;
        this.f425463d = list;
    }

    @Override // com.tencent.mm.ui.widget.dialog.c0
    public void a(boolean z16) {
        x8.s0(this.f425460a);
        ArrayList arrayList = this.f425461b;
        if (arrayList.size() == 0 && z16 && !x8.K0(this.f425462c)) {
            List<String> list = this.f425463d;
            if (x8.L0(list)) {
                return;
            }
            for (String str : list) {
                ((o53.a) ((u0) n0.c(u0.class))).getClass();
                arrayList.add(x1.c(str));
            }
        }
    }
}
