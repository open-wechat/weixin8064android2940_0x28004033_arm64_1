package o94;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import wq4.kr2;

/* loaded from: classes9.dex */
public class y {

    /* renamed from: k, reason: collision with root package name */
    public ra f317470k;

    /* renamed from: m, reason: collision with root package name */
    public ea.i f317472m;

    /* renamed from: n, reason: collision with root package name */
    public View f317473n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f317474o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f317475p;

    /* renamed from: q, reason: collision with root package name */
    public View f317476q;

    /* renamed from: r, reason: collision with root package name */
    public View f317477r;

    /* renamed from: s, reason: collision with root package name */
    public int f317478s;

    /* renamed from: t, reason: collision with root package name */
    public String f317479t;

    /* renamed from: u, reason: collision with root package name */
    public int f317480u;

    /* renamed from: v, reason: collision with root package name */
    public int f317481v;

    /* renamed from: w, reason: collision with root package name */
    public int f317482w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f317483x;

    /* renamed from: a, reason: collision with root package name */
    public String f317460a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f317461b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f317462c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f317463d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f317464e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f317465f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f317466g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f317467h = "";

    /* renamed from: i, reason: collision with root package name */
    public ra f317468i = null;

    /* renamed from: j, reason: collision with root package name */
    public kr2 f317469j = null;

    /* renamed from: l, reason: collision with root package name */
    public String f317471l = "";

    public void a(int i16, String str, ra raVar, kr2 kr2Var) {
        String str2 = "category:%s updateContentRedDot() called with: curNum = [" + i16 + "], msgId = [" + str + "] contentRedDotShowInfo!=null:%s contentRedDotShowInfo!=null:%s ";
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(this.f317461b);
        objArr[1] = Boolean.valueOf(kr2Var != null);
        objArr[2] = Boolean.valueOf(kr2Var != null);
        m2.j("MicroMsg.TopStory.TopStoryUILogic", str2, objArr);
        this.f317465f = i16;
        this.f317467h = str;
        this.f317468i = raVar;
        this.f317469j = kr2Var;
        TextView textView = this.f317475p;
        if (textView != null) {
            if (i16 <= 0) {
                View view = this.f317477r;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/TopStoryUILogic$TabItem", "updateContentRedDot", "(ILjava/lang/String;Lcom/tencent/mm/plugin/finder/extension/reddot/LocalFinderRedDotCtrInfo;Lcom/tencent/mm/protocal/protobuf/FinderTipsShowInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/TopStoryUILogic$TabItem", "updateContentRedDot", "(ILjava/lang/String;Lcom/tencent/mm/plugin/finder/extension/reddot/LocalFinderRedDotCtrInfo;Lcom/tencent/mm/protocal/protobuf/FinderTipsShowInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (this.f317466g <= 0) {
                textView.setVisibility(8);
                View view2 = this.f317477r;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/TopStoryUILogic$TabItem", "updateContentRedDot", "(ILjava/lang/String;Lcom/tencent/mm/plugin/finder/extension/reddot/LocalFinderRedDotCtrInfo;Lcom/tencent/mm/protocal/protobuf/FinderTipsShowInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/TopStoryUILogic$TabItem", "updateContentRedDot", "(ILjava/lang/String;Lcom/tencent/mm/plugin/finder/extension/reddot/LocalFinderRedDotCtrInfo;Lcom/tencent/mm/protocal/protobuf/FinderTipsShowInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        c(this);
    }

    public void b(int i16, String str, ra raVar) {
        m2.j("MicroMsg.TopStory.TopStoryUILogic", "updateNumberRedDot() called with: curNum = [" + i16 + "], msgId = [" + str + "]", null);
        this.f317466g = i16;
        this.f317471l = str;
        this.f317470k = raVar;
        if (i16 <= 0) {
            TextView textView = this.f317475p;
            if (textView != null) {
                textView.setText("");
                this.f317475p.setVisibility(8);
                int i17 = this.f317465f;
                if (i17 > 0) {
                    a(i17, this.f317467h, null, null);
                }
            }
        } else {
            String str2 = "" + this.f317466g;
            if (this.f317466g > 99) {
                str2 = "99+";
            }
            TextView textView2 = this.f317475p;
            if (textView2 != null) {
                textView2.setText(str2);
                this.f317475p.setVisibility(0);
                View view = this.f317477r;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/TopStoryUILogic$TabItem", "updateNumberRedDot", "(ILjava/lang/String;Lcom/tencent/mm/plugin/finder/extension/reddot/LocalFinderRedDotCtrInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/TopStoryUILogic$TabItem", "updateNumberRedDot", "(ILjava/lang/String;Lcom/tencent/mm/plugin/finder/extension/reddot/LocalFinderRedDotCtrInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        c(this);
    }

    public void c(y yVar) {
        if (yVar.f317474o == null) {
            return;
        }
        TextView textView = yVar.f317475p;
        if (textView != null && textView.getVisibility() == 0) {
            if (x8.J0(yVar.f317475p.getText())) {
                yVar.f317474o.setContentDescription(yVar.f317460a + yVar.f317474o.getContext().getResources().getString(R.string.f49139k10));
                return;
            }
            yVar.f317474o.setContentDescription(yVar.f317460a + yVar.f317474o.getContext().getString(R.string.f45687n, yVar.f317475p.getText()) + yVar.f317474o.getContext().getResources().getString(R.string.f49139k10));
            return;
        }
        View view = yVar.f317477r;
        if (view == null || view.getVisibility() != 0) {
            yVar.f317474o.setContentDescription(yVar.f317460a + yVar.f317474o.getContext().getResources().getString(R.string.f49139k10));
            return;
        }
        TextView textView2 = yVar.f317474o;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(yVar.f317460a);
        sb6.append(yVar.f317477r.getVisibility() == 0 ? yVar.f317477r.getContext().getString(R.string.f45686m) : "");
        sb6.append(yVar.f317474o.getContext().getResources().getString(R.string.f49139k10));
        textView2.setContentDescription(sb6.toString());
    }

    public String toString() {
        return String.format("tabType=%s,category=%s,wording=%s;", 0, Integer.valueOf(this.f317461b), this.f317460a);
    }
}
