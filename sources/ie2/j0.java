package ie2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.fd;
import yc2.q3;

/* loaded from: classes.dex */
public final class j0 implements c {
    @Override // ie2.c
    public Integer b() {
        return null;
    }

    @Override // ie2.c
    public View c(View rootView, fd liveMsg, he2.o0 widget) throws JSONException {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(liveMsg, "liveMsg");
        kotlin.jvm.internal.o.g(widget, "widget");
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = is4.a.a(rootView.getContext(), 104.0f);
        }
        View viewFindViewById = rootView.findViewById(R.id.er2);
        TextView textView = (TextView) rootView.findViewById(R.id.b1u);
        View viewFindViewById2 = rootView.findViewById(R.id.ren);
        textView.setText(a3.f181960a.getString(R.string.mop));
        textView.setTextColor(rootView.getContext().getResources().getColor(R.color.ab0));
        viewFindViewById.setBackground(a3.f181960a.getResources().getDrawable(R.drawable.cux));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/ShoppingConsumedItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/ShoppingConsumedItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setOnClickListener(new i0(this));
        e(1);
        return rootView;
    }

    @Override // ie2.c
    public Object d(View view, fd fdVar, Continuation continuation) {
        Object objB = j1.b(3000L, continuation);
        return objB == uh5.a.f373049d ? objB : oh5.f0.f319900a;
    }

    public final void e(int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("msg_type", 1);
        jSONObject.put("msg_txt", a3.f181960a.getString(R.string.mop));
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, q3.f434348d2, strR, 0L, null, null, null, null, null, 252, null);
    }

    @Override // ie2.c
    public int getLayoutId() {
        return R.layout.dqw;
    }
}
