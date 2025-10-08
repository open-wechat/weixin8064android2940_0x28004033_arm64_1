package androidx.appcompat.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class b0 extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ ActivityChooserView f5378d;

    public b0(ActivityChooserView activityChooserView) {
        this.f5378d = activityChooserView;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        throw null;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        getItemViewType(i16);
        throw null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        getItemViewType(i16);
        ActivityChooserView activityChooserView = this.f5378d;
        if (view == null || view.getId() != R.id.i3i) {
            view = LayoutInflater.from(activityChooserView.getContext()).inflate(R.layout.al, viewGroup, false);
        }
        activityChooserView.getContext().getPackageManager();
        getItem(i16);
        throw null;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 3;
    }
}
