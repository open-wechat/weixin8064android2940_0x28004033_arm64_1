package k04;

import android.widget.BaseAdapter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public abstract class a extends BaseAdapter implements i {

    /* renamed from: d */
    public int f285434d = 0;

    /* renamed from: e */
    public final HashMap f285435e = new HashMap();

    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("addStableId", "com.tencent.mm.plugin.sns.ui.previewimageview.AbstractDynamicGridAdapter");
        HashMap map = this.f285435e;
        int i16 = this.f285434d;
        this.f285434d = i16 + 1;
        map.put(obj, Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("addStableId", "com.tencent.mm.plugin.sns.ui.previewimageview.AbstractDynamicGridAdapter");
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.previewimageview.AbstractDynamicGridAdapter");
        if (i16 >= 0) {
            HashMap map = this.f285435e;
            if (i16 < map.size()) {
                long jIntValue = ((Integer) map.get(((b) this).getItem(i16))).intValue();
                SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.previewimageview.AbstractDynamicGridAdapter");
                return jIntValue;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.previewimageview.AbstractDynamicGridAdapter");
        return -1L;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        SnsMethodCalculate.markStartTimeMs("hasStableIds", "com.tencent.mm.plugin.sns.ui.previewimageview.AbstractDynamicGridAdapter");
        SnsMethodCalculate.markEndTimeMs("hasStableIds", "com.tencent.mm.plugin.sns.ui.previewimageview.AbstractDynamicGridAdapter");
        return true;
    }
}
