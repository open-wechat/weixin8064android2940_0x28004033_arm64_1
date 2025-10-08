package vv3;

import android.util.SparseBooleanArray;
import android.view.View;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes14.dex */
public class e {

    /* renamed from: a */
    public final SparseBooleanArray f386961a = new SparseBooleanArray();

    /* renamed from: b */
    public final List f386962b = new LinkedList();

    /* renamed from: c */
    public final /* synthetic */ CardLayoutManager f386963c;

    public e(CardLayoutManager cardLayoutManager) {
        this.f386963c = cardLayoutManager;
    }

    public void a(w2 w2Var) {
        SnsMethodCalculate.markStartTimeMs("recycle", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutManagerRecycleHelper");
        SparseBooleanArray sparseBooleanArray = this.f386961a;
        List<Integer> list = this.f386962b;
        if (sparseBooleanArray == null || sparseBooleanArray.size() == 0 || list == null) {
            SnsMethodCalculate.markEndTimeMs("recycle", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutManagerRecycleHelper");
            return;
        }
        LinkedList linkedList = (LinkedList) list;
        linkedList.clear();
        for (int i16 = 0; i16 < sparseBooleanArray.size(); i16++) {
            int iKeyAt = sparseBooleanArray.keyAt(i16);
            boolean z16 = sparseBooleanArray.get(iKeyAt);
            if (iKeyAt >= 0) {
                CardLayoutManager cardLayoutManager = this.f386963c;
                if (iKeyAt < cardLayoutManager.f153998h && !z16) {
                    View viewF = w2Var.f(iKeyAt);
                    Objects.toString(viewF);
                    cardLayoutManager.removeAndRecycleView(viewF, w2Var);
                    linkedList.add(Integer.valueOf(iKeyAt));
                }
            }
        }
        for (Integer num : list) {
            if (num != null) {
                sparseBooleanArray.delete(num.intValue());
            }
        }
        w2Var.c();
        SnsMethodCalculate.markEndTimeMs("recycle", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$LayoutManagerRecycleHelper");
    }
}
