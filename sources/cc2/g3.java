package cc2;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.fz1;
import wq4.yw3;

/* loaded from: classes.dex */
public final class g3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fz1 f22266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f22267e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p8 f22268f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h3 f22269g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f22270h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ fz1 f22271i;

    public g3(fz1 fz1Var, FinderJumpInfo finderJumpInfo, p8 p8Var, h3 h3Var, View view, fz1 fz1Var2) {
        this.f22266d = fz1Var;
        this.f22267e = finderJumpInfo;
        this.f22268f = p8Var;
        this.f22269g = h3Var;
        this.f22270h = view;
        this.f22271i = fz1Var2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption$addItem$2$3$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ArrayList arrayList2 = new ArrayList();
        fz1 fz1Var = this.f22266d;
        LinkedList list = fz1Var.getList(2);
        kotlin.jvm.internal.o.f(list, "getRecommend_city_list(...)");
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            Integer num = (Integer) obj;
            LinkedList list2 = fz1Var.getList(4);
            kotlin.jvm.internal.o.f(list2, "getTranslate_recommend_city_list(...)");
            String str = (String) ph5.n0.Y(list2, i16);
            if (str == null) {
                str = "";
            }
            arrayList2.add(new oh5.l(str, num));
            i16 = i17;
        }
        FinderJumpInfo jumpInfo = this.f22267e;
        yw3 lite_app_info = jumpInfo.getLite_app_info();
        if (lite_app_info != null) {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            LinkedList<Integer> list3 = fz1Var.getList(2);
            kotlin.jvm.internal.o.f(list3, "getRecommend_city_list(...)");
            for (Integer num2 : list3) {
                kotlin.jvm.internal.o.d(num2);
                jSONArray.put(num2.intValue());
            }
            jSONObject.put("area_ids", jSONArray);
            lite_app_info.set(2, jSONObject.toString());
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1 a1Var = b32.a1.f11528a;
        MMActivity mMActivity = this.f22268f.f22521d;
        kotlin.jvm.internal.o.f(jumpInfo, "$jumpInfo");
        pp2.m9.e(a1Var, mMActivity, jumpInfo, new f3(fz1Var, this.f22269g, this.f22270h, this.f22271i), null, true, 8, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption$addItem$2$3$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
