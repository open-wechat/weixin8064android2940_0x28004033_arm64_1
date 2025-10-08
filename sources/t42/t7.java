package t42;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class t7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f361266d;

    /* renamed from: e */
    public final /* synthetic */ WxRecyclerView f361267e;

    /* renamed from: f */
    public final /* synthetic */ y7 f361268f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(ArrayList arrayList, WxRecyclerView wxRecyclerView, y7 y7Var) {
        super(1);
        this.f361266d = arrayList;
        this.f361267e = wxRecyclerView;
        this.f361268f = y7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Iterator it = this.f361266d.iterator();
        while (it.hasNext()) {
            ((e8) it.next()).f360888e = iIntValue;
        }
        androidx.recyclerview.widget.c2 adapter = this.f361267e.getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f361268f.f361389v, "onBindView: getImageColor=" + iIntValue, null);
        return oh5.f0.f319900a;
    }
}
