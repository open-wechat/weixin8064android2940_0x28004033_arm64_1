package cc2;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.py1;
import y62.ta;

/* loaded from: classes.dex */
public class h0 extends dc2.c {

    /* renamed from: h, reason: collision with root package name */
    public final String f22285h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22285h = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22285h;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View view = bottomSheet.f125216f;
        if (l()) {
            View viewFindViewById = view.findViewById(R.id.hwh);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorEditCoverOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AnchorEditCoverOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ta taVar = (ta) p8Var.e(ta.class);
                boolean z16 = taVar != null && taVar.R3(py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_SET_LIVE_COVER);
                View viewFindViewById2 = view.findViewById(R.id.f40753rj2);
                if (viewFindViewById2 != null) {
                    int i16 = z16 ? 0 : 8;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Integer.valueOf(i16));
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorEditCoverOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/moreaction/AnchorEditCoverOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                viewFindViewById.setOnClickListener(new g0(bottomSheet, this));
            }
            ImageView imageView = (ImageView) view.findViewById(R.id.d6g);
            if (imageView != null) {
                String strH4 = ((zd2.v0) p8Var.c(zd2.v0.class)).h4();
                if (!(strH4.length() > 0)) {
                    strH4 = null;
                }
                if (strH4 != null) {
                    oe2.p1 p1Var = oe2.p1.f319052a;
                    p1Var.i().c(new oe2.w(strH4, null, 2, null), imageView, p1Var.h(oe2.o1.f319033o));
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 6);
            jSONObject.put("type", 1);
            jSONObject.put("sub_element", 7);
            jSONObject.put("sub_type", 1);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
        } else {
            View viewFindViewById3 = view.findViewById(R.id.hwh);
            if (viewFindViewById3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorEditCoverOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/moreaction/AnchorEditCoverOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        View viewFindViewById4 = view.findViewById(R.id.srp);
        if (viewFindViewById4 == null) {
            return;
        }
        View viewFindViewById5 = view.findViewById(R.id.hwh);
        int visibility = viewFindViewById5 != null ? viewFindViewById5.getVisibility() : 0;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList4.add(Integer.valueOf(visibility));
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorEditCoverOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/live/moreaction/AnchorEditCoverOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
