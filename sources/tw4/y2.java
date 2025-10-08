package tw4;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMGridPaperGridView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class y2 extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ MMGridPaperGridView f367876d;

    public y2(MMGridPaperGridView mMGridPaperGridView, w2 w2Var) {
        this.f367876d = mMGridPaperGridView;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        MMGridPaperGridView mMGridPaperGridView = this.f367876d;
        int i16 = mMGridPaperGridView.f185822f;
        if (i16 < 0 || mMGridPaperGridView.f185827n == null) {
            return 0;
        }
        return i16;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        MMGridPaperGridView mMGridPaperGridView = this.f367876d;
        v2 v2Var = mMGridPaperGridView.f185827n;
        if (v2Var == null) {
            return null;
        }
        return ((b13.b) v2Var).f10980b.get(mMGridPaperGridView.f185823g + i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        MMGridPaperGridView mMGridPaperGridView = this.f367876d;
        v2 v2Var = mMGridPaperGridView.f185827n;
        if (v2Var == null) {
            return 0L;
        }
        int i17 = mMGridPaperGridView.f185823g + i16;
        ((b13.b) v2Var).getClass();
        return i17;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        MMGridPaperGridView mMGridPaperGridView = this.f367876d;
        v2 v2Var = mMGridPaperGridView.f185827n;
        if (v2Var == null) {
            return 0;
        }
        int i17 = mMGridPaperGridView.f185823g;
        v2Var.getClass();
        return 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        SystemClock.elapsedRealtime();
        MMGridPaperGridView mMGridPaperGridView = this.f367876d;
        int i17 = mMGridPaperGridView.f185820d;
        viewGroup.toString();
        boolean z17 = mMGridPaperGridView.f185825i;
        if (mMGridPaperGridView.f185825i) {
            view = null;
        }
        v2 v2Var = mMGridPaperGridView.f185827n;
        if (v2Var == null) {
            view = null;
        } else {
            int i18 = mMGridPaperGridView.f185823g + i16;
            b13.b bVar = (b13.b) v2Var;
            bVar.getClass();
            b13.a aVar = new b13.a(bVar);
            if (view == null) {
                view = View.inflate(com.tencent.mm.sdk.platformtools.a3.f181960a, R.layout.j0, null);
                aVar.f10942a = (ImageView) view.findViewById(R.id.a_2);
                aVar.f10943b = (TextView) view.findViewById(R.id.ove);
                view.setTag(aVar);
            } else {
                aVar = (b13.a) view.getTag();
            }
            String str = (String) bVar.f10980b.get(i18);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(aVar.f10942a, str);
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            String strC = nt0.x1.c(str);
            if (strC.length() > 8) {
                strC = ((Object) strC.subSequence(0, 9)) + "...";
            }
            aVar.f10943b.setText(strC);
        }
        nh5.a.g(null, view != null);
        int i19 = mMGridPaperGridView.f185824h;
        if (-1 == i19 || mMGridPaperGridView.f185823g + i16 != i19) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/MMGridPaperGridView$GridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/base/MMGridPaperGridView$GridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/base/MMGridPaperGridView$GridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/base/MMGridPaperGridView$GridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SystemClock.elapsedRealtime();
        int i26 = mMGridPaperGridView.f185824h;
        int i27 = mMGridPaperGridView.f185823g;
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        v2 v2Var = this.f367876d.f185827n;
        if (v2Var == null) {
            return 1;
        }
        v2Var.getClass();
        return 1;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i16) {
        MMGridPaperGridView mMGridPaperGridView = this.f367876d;
        v2 v2Var = mMGridPaperGridView.f185827n;
        if (v2Var == null) {
            return false;
        }
        int i17 = mMGridPaperGridView.f185823g;
        v2Var.getClass();
        return true;
    }
}
