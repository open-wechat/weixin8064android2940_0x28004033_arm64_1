package u02;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMImageView;
import dl.ba;
import java.util.ArrayList;
import java.util.Collections;
import wq4.vl0;

/* loaded from: classes9.dex */
public class b extends js2.f {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f368769b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(cVar);
        this.f368769b = cVar;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        a aVar = (a) eVar;
        c cVar = (c) gVar;
        MMImageView mMImageView = aVar.f368764a;
        e3.i(context, mMImageView, cVar.f368776w, cVar.f368775v, cVar.f368777x, false, mMImageView.getMeasuredWidth(), aVar.f368764a.getMeasuredHeight());
        TextView textView = aVar.f368765b;
        TextView textView2 = aVar.f368766c;
        c cVar2 = this.f368769b;
        CharSequence charSequence = cVar2.f368772s;
        CharSequence charSequence2 = cVar2.f368773t;
        try {
            if (e3.a(charSequence, textView)) {
                if (e3.a(charSequence2, textView2)) {
                    textView.setMaxLines(1);
                    textView2.setMaxLines(1);
                } else {
                    textView.setMaxLines(2);
                }
            } else if (e3.a(charSequence2, textView2)) {
                textView2.setMaxLines(2);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.FTS.FTSFavoriteDataItem", e16, "fillingCommonItemTitleAndDesc", new Object[0]);
        }
        e3.a(cVar2.f368774u, aVar.f368767d);
        if (cVar2.f368771r) {
            View view = aVar.f368768e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/fts/FTSFavoriteDataItem$FTSFavoriteViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/fts/FTSFavoriteDataItem$FTSFavoriteViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = aVar.f368768e;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/fts/FTSFavoriteDataItem$FTSFavoriteViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/fts/FTSFavoriteDataItem$FTSFavoriteViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bc7, viewGroup, false);
        a aVar = this.f368769b.f368779z;
        aVar.f368764a = (MMImageView) viewInflate.findViewById(R.id.a_4);
        aVar.f368765b = (TextView) viewInflate.findViewById(R.id.odf);
        aVar.f368766c = (TextView) viewInflate.findViewById(R.id.f39072bl);
        aVar.f368767d = (TextView) viewInflate.findViewById(R.id.f43314ni2);
        aVar.f368768e = viewInflate.findViewById(R.id.d0v);
        viewInflate.setTag(aVar);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 10;
        baVar.f212394e = ((c) gVar).f368770q.f233144d;
        baVar.f212397h = context;
        baVar.f212408s = new vl0();
        c cVar = this.f368769b;
        if (cVar.f283908f == 1) {
            baVar.f212408s.f412605d = 3;
        } else {
            baVar.f212408s.f412605d = 4;
        }
        vl0 vl0Var = baVar.f212408s;
        vl0Var.f412606e = 3;
        vl0Var.f412607f = cVar.f283912j;
        favoriteOperationEvent.e();
        return true;
    }
}
