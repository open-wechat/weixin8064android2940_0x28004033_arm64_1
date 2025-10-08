package ck1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class b extends vw4.b {
    @Override // vw4.b
    public void a(View view, vw4.a aVar) {
        if (view == null || aVar == null || !(aVar instanceof a)) {
            return;
        }
        a aVar2 = (a) aVar;
        aVar2.f24429g = view.findViewById(R.id.f40105aj3);
        aVar2.f16622a = (ImageView) view.findViewById(R.id.a9n);
        aVar2.f24424b = (TextView) view.findViewById(R.id.kbg);
        aVar2.f24425c = view.findViewById(R.id.f43681ox2);
        aVar2.f24427e = (TextView) view.findViewById(R.id.ga_);
        aVar2.f24426d = (TextView) view.findViewById(R.id.hed);
        aVar2.f24428f = (TextView) view.findViewById(R.id.f43891ps0);
    }

    @Override // vw4.b
    public void b(Context context, vw4.a aVar, vw4.c cVar, Object... objArr) {
        if (context == null || aVar == null || cVar == null || cVar.f387032b == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizContactDataItem", "Context or ViewHolder or DataItem or DataItem.data is null.", null);
            return;
        }
        if (!(aVar instanceof a)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizContactDataItem", "The DataItem is not a instance of BizContactViewHolder.", null);
            return;
        }
        if (!(cVar instanceof c)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizContactDataItem", "The ViewHolder is not a instance of BusinessResultItem.", null);
            return;
        }
        a aVar2 = (a) aVar;
        c cVar2 = (c) cVar;
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(aVar2.f16622a, cVar2.f24440l);
        View view = aVar2.f24425c;
        int i16 = cVar2.f24441m ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/brandservice/ui/BizContactDataItem$BizContactViewItem", "fillingView", "(Landroid/content/Context;Lcom/tencent/mm/ui/base/sortview/BaseDataItem$BaseViewHolder;Lcom/tencent/mm/ui/base/sortview/BaseDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/brandservice/ui/BizContactDataItem$BizContactViewItem", "fillingView", "(Landroid/content/Context;Lcom/tencent/mm/ui/base/sortview/BaseDataItem$BaseViewHolder;Lcom/tencent/mm/ui/base/sortview/BaseDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = aVar2.f24429g;
        int i17 = cVar2.f24442n ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/brandservice/ui/BizContactDataItem$BizContactViewItem", "fillingView", "(Landroid/content/Context;Lcom/tencent/mm/ui/base/sortview/BaseDataItem$BaseViewHolder;Lcom/tencent/mm/ui/base/sortview/BaseDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/brandservice/ui/BizContactDataItem$BizContactViewItem", "fillingView", "(Landroid/content/Context;Lcom/tencent/mm/ui/base/sortview/BaseDataItem$BaseViewHolder;Lcom/tencent/mm/ui/base/sortview/BaseDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        bk1.j.b(aVar2.f24424b, cVar2.f24437i);
        boolean zB = bk1.j.b(aVar2.f24428f, cVar2.f24439k);
        boolean zB2 = bk1.j.b(aVar2.f24427e, cVar2.f24438j);
        if (bk1.j.b(aVar2.f24426d, cVar2.f24436h)) {
            if (zB || zB2) {
                aVar2.f24426d.setMaxLines(1);
            } else {
                aVar2.f24426d.setMaxLines(2);
            }
        }
    }

    @Override // vw4.b
    public View c(Context context, ViewGroup viewGroup, View view) {
        return view == null ? View.inflate(context, R.layout.ciy, null) : view;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    @Override // vw4.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(android.content.Context r17, android.view.View r18, vw4.c r19, java.lang.Object... r20) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ck1.b.d(android.content.Context, android.view.View, vw4.c, java.lang.Object[]):boolean");
    }
}
