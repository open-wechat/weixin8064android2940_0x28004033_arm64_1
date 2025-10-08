package k72;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.widget.c6;
import com.tencent.mm.plugin.finder.live.widget.h7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ph5.c1;
import rb2.w0;
import rb2.x1;
import wq4.j47;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class m extends d72.b implements d72.e, p62.l0 {

    /* renamed from: m */
    public h7 f286821m;

    /* renamed from: n */
    public od2.y f286822n;

    /* renamed from: o */
    public final Map f286823o;

    /* renamed from: p */
    public String f286824p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f286823o = c1.k(new oh5.l(j47.emFinderLiveGetMusicTabListType_FinderMusic, null), new oh5.l(j47.emFinderLiveGetMusicTabListType_Recommend, null), new oh5.l(j47.emFinderLiveGetMusicTabListType_Like, null));
    }

    @Override // p62.l0
    public void M(boolean z16, j47 j47Var, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        qb2.p pVarN3 = ((v0) business(v0.class)).N3();
        if (j47Var != null) {
            pVarN3.f334760k.put(j47Var, 0);
            O3(j47Var, callback);
            return;
        }
        if (pVarN3.f334757h.length() == 0) {
            callback.invoke(0);
        } else {
            pVarN3.f334759j = 0;
            new x1(((x0) business(x0.class)).f444317q.getLong(0), ((x0) business(x0.class)).f444314n, np2.c.e(B3()), ((x0) business(x0.class)).f444313m, pVarN3.f334757h, pVarN3.f334758i, new j(pVarN3, callback)).j().m(A3());
        }
    }

    public final void N3() {
        List list;
        qb2.p pVarN3 = ((v0) business(v0.class)).N3();
        pVarN3.f334756g.clear();
        pVarN3.f334757h = "";
        od2.y yVar = this.f286822n;
        if (yVar != null && (list = yVar.f318703f) != null) {
            ((ArrayList) list).clear();
        }
        od2.y yVar2 = this.f286822n;
        if (yVar2 != null) {
            yVar2.notifyDataSetChanged();
        }
    }

    public final void O3(j47 type, di5.l lVar) {
        kotlin.jvm.internal.o.g(type, "type");
        new w0(((x0) business(x0.class)).f444317q.getLong(0), ((x0) business(x0.class)).f444314n, np2.c.e(B3()), ((x0) business(x0.class)).f444313m, type, (com.tencent.mm.protobuf.g) ((LinkedHashMap) ((v0) business(v0.class)).N3().f334761l).get(type), new h(this, type, lVar)).j().m(A3());
    }

    public final void P3() {
        TextView textView;
        ArrayList searchData = ((v0) business(v0.class)).N3().f334756g;
        h7 h7Var = this.f286821m;
        if (h7Var != null) {
            kotlin.jvm.internal.o.g(searchData, "searchData");
            c6 c6Var = h7Var.P;
            if (c6Var != null && (textView = c6Var.f111412f) != null) {
                int i16 = searchData.isEmpty() ? 0 : 8;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(textView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "showSearchEmptyResultView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "showSearchEmptyResultView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView.setText(textView.getResources().getString(R.string.lqo));
            }
        }
        if (searchData.isEmpty()) {
            m2.j("FinderLiveAnchorSearchMusicController", "updateSearchView, searchData:" + searchData, null);
        }
        od2.y yVar = this.f286822n;
        if (yVar != null) {
            yVar.y(searchData, ((v0) business(v0.class)).N3().f334759j != 0);
            yVar.notifyDataSetChanged();
        }
    }

    @Override // p62.l0
    public boolean i1(int i16, j47 j47Var) {
        qb2.p pVarN3 = ((v0) business(v0.class)).N3();
        if (j47Var != null) {
            Integer num = (Integer) ((LinkedHashMap) pVarN3.f334760k).get(j47Var);
            int iIntValue = num != null ? num.intValue() : 0;
            List list = (List) pVarN3.f334762m.get(j47Var);
            int size = list != null ? list.size() : 0;
            if (i16 > size - 3) {
                m2.j("FinderLiveAnchorSearchMusicController", "load more type " + j47Var + ", music list size " + size, null);
                if (iIntValue > 0) {
                    return true;
                }
            }
        } else if (pVarN3.f334759j > 0 && i16 >= pVarN3.f334756g.size() - 1) {
            return true;
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveEnd() {
        super.onLiveEnd();
        N3();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        if (((v0) business(v0.class)).O4) {
            MMActivity mMActivityA3 = A3();
            View viewFindViewById = mMActivityA3 != null ? mMActivityA3.findViewById(R.id.emb) : null;
            if (viewFindViewById != null) {
                viewFindViewById.setElevation(B3().getResources().getDimensionPixelSize(R.dimen.a43));
            }
        }
        MMActivity mMActivityA32 = A3();
        this.f286821m = mMActivityA32 != null ? new h7(B3(), mMActivityA32, this) : null;
        Map map = this.f286823o;
        j47 j47Var = j47.emFinderLiveGetMusicTabListType_FinderMusic;
        map.put(j47Var, new od2.y(B3(), this, j47Var));
        j47 j47Var2 = j47.emFinderLiveGetMusicTabListType_Recommend;
        map.put(j47Var2, new od2.y(B3(), this, j47Var2));
        j47 j47Var3 = j47.emFinderLiveGetMusicTabListType_Like;
        map.put(j47Var3, new od2.y(B3(), this, j47Var3));
        this.f286822n = new od2.y(B3(), this, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        List list;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        m2.j("FinderLiveAnchorSearchMusicController", "onViewUnmount", null);
        Iterator it = ((v0) business(v0.class)).N3().f334762m.entrySet().iterator();
        while (it.hasNext()) {
            ((List) ((Map.Entry) it.next()).getValue()).clear();
        }
        for (Map.Entry entry : ((LinkedHashMap) this.f286823o).entrySet()) {
            od2.y yVar = (od2.y) entry.getValue();
            if (yVar != null && (list = yVar.f318703f) != null) {
                ((ArrayList) list).clear();
            }
            od2.y yVar2 = (od2.y) entry.getValue();
            if (yVar2 != null) {
                yVar2.notifyDataSetChanged();
            }
        }
        this.f286821m = null;
    }
}
