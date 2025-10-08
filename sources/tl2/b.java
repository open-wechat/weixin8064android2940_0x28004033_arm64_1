package tl2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.fragment.FinderAllFeedGridFragment;
import dl2.c0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import oh5.f0;

/* loaded from: classes2.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAllFeedGridFragment f365441d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(FinderAllFeedGridFragment finderAllFeedGridFragment) {
        super(0);
        this.f365441d = finderAllFeedGridFragment;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        TextView textView;
        TextView textView2;
        FinderAllFeedGridFragment finderAllFeedGridFragment = this.f365441d;
        com.tencent.mm.plugin.finder.feed.d dVar = finderAllFeedGridFragment.f121565x;
        String string = null;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        dVar.f101166n.setEnableLoadMore(finderAllFeedGridFragment.l0().getSize() > 10);
        com.tencent.mm.plugin.finder.feed.d dVar2 = finderAllFeedGridFragment.f121565x;
        if (dVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x = dVar2.f101166n.getF200111x();
        View viewFindViewById = f200111x != null ? f200111x.findViewById(R.id.ilg) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            View view = viewFindViewById;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/fragment/FinderAllFeedGridFragment$initOnCreate$1$2$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/fragment/FinderAllFeedGridFragment$initOnCreate$1$2$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.plugin.finder.feed.d dVar3 = finderAllFeedGridFragment.f121565x;
        if (dVar3 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x2 = dVar3.f101166n.getF200111x();
        TextView textView3 = f200111x2 != null ? (TextView) f200111x2.findViewById(R.id.ili) : null;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        int i16 = finderAllFeedGridFragment.f121580p;
        if (i16 == 102) {
            com.tencent.mm.plugin.finder.feed.d dVar4 = finderAllFeedGridFragment.f121565x;
            if (dVar4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x3 = dVar4.f101166n.getF200111x();
            if (f200111x3 != null && (textView2 = (TextView) f200111x3.findViewById(R.id.ili)) != null) {
                textView2.setVisibility(0);
                com.tencent.mm.plugin.finder.feed.a aVar = finderAllFeedGridFragment.f121564w;
                if (aVar == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                ArrayList dataList = aVar.f103191e.getDataList();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = dataList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof BaseFinderFeed) {
                        arrayList2.add(next);
                    }
                }
                textView2.setText(textView2.getContext().getResources().getString(R.string.f1d, Integer.valueOf(arrayList2.size())));
            }
        } else {
            if (i16 == 100) {
                com.tencent.mm.plugin.finder.feed.d dVar5 = finderAllFeedGridFragment.f121565x;
                if (dVar5 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                View f200111x4 = dVar5.f101166n.getF200111x();
                if (f200111x4 != null && (textView = (TextView) f200111x4.findViewById(R.id.ili)) != null) {
                    textView.setVisibility(0);
                    com.tencent.mm.plugin.finder.feed.a aVar2 = finderAllFeedGridFragment.f121564w;
                    if (aVar2 == null) {
                        kotlin.jvm.internal.o.o("presenter");
                        throw null;
                    }
                    ArrayList dataList2 = aVar2.f103191e.getDataList();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it5 = dataList2.iterator();
                    while (it5.hasNext()) {
                        Object next2 = it5.next();
                        if (next2 instanceof BaseFinderFeed) {
                            arrayList3.add(next2);
                        }
                    }
                    int size = arrayList3.size();
                    String strD = c0.f214813a.d("FinderObjectDynamicItemKey_FinderFavFeedFooterHint");
                    if (strD != null) {
                        string = String.format(strD, Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
                        kotlin.jvm.internal.o.f(string, "format(...)");
                    }
                    if (string == null) {
                        string = textView.getContext().getResources().getString(R.string.cun, Integer.valueOf(size));
                    }
                    textView.setText(string);
                }
            }
        }
        return f0.f319900a;
    }
}
