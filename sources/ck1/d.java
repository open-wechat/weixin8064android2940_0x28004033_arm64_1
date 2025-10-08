package ck1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.rk5;

/* loaded from: classes12.dex */
public class d extends vw4.b {
    public d(f fVar) {
    }

    @Override // vw4.b
    public void a(View view, vw4.a aVar) {
        if (view == null || aVar == null || !(aVar instanceof e)) {
            return;
        }
        e eVar = (e) aVar;
        eVar.f16622a = (ImageView) view.findViewById(R.id.a9n);
        eVar.f24453c = (TextView) view.findViewById(R.id.kbg);
        eVar.f24452b = (TextView) view.findViewById(R.id.cfx);
        eVar.f24456f = view.findViewById(R.id.f40105aj3);
        eVar.f24455e = view.findViewById(R.id.f43681ox2);
        eVar.f24454d = (TextView) view.findViewById(R.id.hed);
    }

    @Override // vw4.b
    public void b(Context context, vw4.a aVar, vw4.c cVar, Object... objArr) {
        Object obj;
        if (context == null || aVar == null || cVar == null || (obj = cVar.f387032b) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizRecommDataItem", "Context or ViewHolder or DataItem or DataItem.data is null.", null);
            return;
        }
        if (!(aVar instanceof e)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizRecommDataItem", "The ViewHolder is not a instance of BizRecommViewHolder.", null);
            return;
        }
        if (!(obj instanceof rk5)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizRecommDataItem", "The ViewHolder is not a instance of SearchOrRecommendItem.", null);
            return;
        }
        e eVar = (e) aVar;
        f fVar = (f) cVar;
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(eVar.f16622a, fVar.f24463i);
        eVar.f24453c.setText(fVar.f24462h, TextView.BufferType.SPANNABLE);
        View view = eVar.f24456f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/brandservice/ui/BizRecommDataItem$1", "fillingView", "(Landroid/content/Context;Lcom/tencent/mm/ui/base/sortview/BaseDataItem$BaseViewHolder;Lcom/tencent/mm/ui/base/sortview/BaseDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/brandservice/ui/BizRecommDataItem$1", "fillingView", "(Landroid/content/Context;Lcom/tencent/mm/ui/base/sortview/BaseDataItem$BaseViewHolder;Lcom/tencent/mm/ui/base/sortview/BaseDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = eVar.f24455e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/brandservice/ui/BizRecommDataItem$1", "fillingView", "(Landroid/content/Context;Lcom/tencent/mm/ui/base/sortview/BaseDataItem$BaseViewHolder;Lcom/tencent/mm/ui/base/sortview/BaseDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/brandservice/ui/BizRecommDataItem$1", "fillingView", "(Landroid/content/Context;Lcom/tencent/mm/ui/base/sortview/BaseDataItem$BaseViewHolder;Lcom/tencent/mm/ui/base/sortview/BaseDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        eVar.f24454d.setText((CharSequence) null, TextView.BufferType.SPANNABLE);
        bk1.j.b(eVar.f24452b, fVar.f24464j);
    }

    @Override // vw4.b
    public View c(Context context, ViewGroup viewGroup, View view) {
        return view == null ? View.inflate(context, R.layout.ciy, null) : view;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e3  */
    @Override // vw4.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(android.content.Context r16, android.view.View r17, vw4.c r18, java.lang.Object... r19) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ck1.d.d(android.content.Context, android.view.View, vw4.c, java.lang.Object[]):boolean");
    }
}
