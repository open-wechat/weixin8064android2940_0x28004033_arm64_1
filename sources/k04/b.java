package k04;

import android.content.Context;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class b extends a {

    /* renamed from: f, reason: collision with root package name */
    public final Context f285436f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f285437g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final int f285438h;

    public b(Context context, int i16) {
        this.f285436f = context;
        this.f285438h = i16;
    }

    public void c(List list) {
        SnsMethodCalculate.markStartTimeMs("set", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        h hVar = (h) this;
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        SnsMethodCalculate.markStartTimeMs("clearStableIdMap", "com.tencent.mm.plugin.sns.ui.previewimageview.AbstractDynamicGridAdapter");
        hVar.f285435e.clear();
        SnsMethodCalculate.markEndTimeMs("clearStableIdMap", "com.tencent.mm.plugin.sns.ui.previewimageview.AbstractDynamicGridAdapter");
        hVar.f285437g.clear();
        hVar.notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        hVar.f285465o = false;
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridAdapter");
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        SnsMethodCalculate.markStartTimeMs("addAllStableId", "com.tencent.mm.plugin.sns.ui.previewimageview.AbstractDynamicGridAdapter");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        SnsMethodCalculate.markEndTimeMs("addAllStableId", "com.tencent.mm.plugin.sns.ui.previewimageview.AbstractDynamicGridAdapter");
        this.f285437g.addAll(list);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("set", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        int size = this.f285437g.size();
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        return size;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        Object obj = this.f285437g.get(i16);
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.previewimageview.BaseDynamicGridAdapter");
        return obj;
    }
}
