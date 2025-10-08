package fo1;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public abstract class e extends a {
    @Override // fo1.a
    public void l(h3 h3Var) {
        o oVar = (o) h3Var;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            o(oVar);
        } else {
            x3.h(new d(this, oVar));
        }
    }

    public String m() {
        return "";
    }

    @Override // fo1.a
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void j(o oVar, int i16, a aVar) {
        boolean zContainsKey;
        oVar.f232304e.setTag(this);
        oVar.f232312p.setTag(this);
        vu0.a aVarB = vu0.a.b();
        String strM = m();
        Context contextB = b();
        u2 u2Var = go1.d.f254804a;
        wu0.g gVarA = (wu0.g) u2Var.get(4);
        if (gVarA == null) {
            wu0.f fVar = new wu0.f();
            fVar.f417288i = 1;
            fVar.f417301v = true;
            fVar.f417290k = is4.a.B(contextB) / 4;
            fVar.f417289j = is4.a.B(contextB) / 4;
            fVar.f417296q = R.color.a0y;
            gVarA = fVar.a();
            u2Var.put(4, gVarA);
        }
        aVarB.h(strM, oVar.f232304e, gVarA);
        View view = oVar.f232308i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oVar.f232309m.setVisibility(8);
        oVar.f232306g.setVisibility(8);
        oVar.f232307h.setVisibility(8);
        View view2 = oVar.f232312p;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        CheckBox checkBox = oVar.f232311o;
        checkBox.setVisibility(0);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            o(oVar);
        } else {
            x3.h(new d(this, oVar));
        }
        go1.b bVarA = a();
        long jF = f();
        Map map = bVarA.f254801b;
        if (map == null) {
            zContainsKey = false;
        } else {
            zContainsKey = ((ConcurrentHashMap) map).containsKey(Long.valueOf(jF));
        }
        ImageView imageView = oVar.f232310n;
        if (zContainsKey) {
            imageView.setVisibility(8);
            checkBox.setChecked(true);
        } else {
            imageView.setVisibility(0);
            checkBox.setChecked(false);
        }
        if (i()) {
            View view3 = oVar.f232303d;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            return;
        }
        View view4 = oVar.f232303d;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Float.valueOf(0.6f));
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view4.setAlpha(((Float) arrayList4.get(0)).floatValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public final void o(o oVar) {
        int i16 = this.f232277e;
        if (i16 == 0) {
            oVar.f232313q.setVisibility(8);
            oVar.f232305f.setVisibility(8);
            CheckBox checkBox = oVar.f232311o;
            checkBox.setVisibility(0);
            View view = oVar.f232312p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            checkBox.setChecked(false);
            oVar.f232314r.setVisibility(8);
            return;
        }
        if (i16 == 1) {
            oVar.f232313q.setVisibility(0);
            oVar.f232305f.setVisibility(8);
            oVar.f232311o.setVisibility(8);
            View view2 = oVar.f232312p;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            oVar.f232314r.setVisibility(8);
            return;
        }
        if (i16 == 2) {
            oVar.f232313q.setVisibility(0);
            MMPinProgressBtn mMPinProgressBtn = oVar.f232305f;
            mMPinProgressBtn.setVisibility(0);
            oVar.f232311o.setVisibility(8);
            View view3 = oVar.f232312p;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            oVar.f232314r.setVisibility(8);
            long j16 = this.f232276d;
            if (j16 > 0) {
                int i17 = (int) ((this.f232275c / j16) * 100.0f);
                if (i17 == -1 || i17 >= 100) {
                    mMPinProgressBtn.setProgress(100);
                    return;
                } else {
                    mMPinProgressBtn.setProgress(i17);
                    return;
                }
            }
            return;
        }
        if (i16 == 3) {
            oVar.f232313q.setVisibility(8);
            oVar.f232305f.setVisibility(8);
            oVar.f232311o.setVisibility(0);
            View view4 = oVar.f232312p;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            oVar.f232314r.setVisibility(8);
            return;
        }
        if (i16 == 4) {
            oVar.f232313q.setVisibility(8);
            oVar.f232305f.setVisibility(8);
            oVar.f232311o.setVisibility(8);
            View view5 = oVar.f232312p;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            oVar.f232314r.setVisibility(0);
            return;
        }
        if (i16 != 5) {
            return;
        }
        oVar.f232313q.setVisibility(8);
        oVar.f232305f.setVisibility(8);
        oVar.f232311o.setVisibility(8);
        View view6 = oVar.f232312p;
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal6 = je0.c.f279565a;
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemGrid", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oVar.f232314r.setVisibility(0);
    }
}
