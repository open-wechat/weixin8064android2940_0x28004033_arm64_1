package androidx.appcompat.widget;

import android.database.DataSetObserver;

/* loaded from: classes12.dex */
public class w extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ ActivityChooserView f5591a;

    public w(ActivityChooserView activityChooserView) {
        this.f5591a = activityChooserView;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        super.onChanged();
        this.f5591a.f5200d.notifyDataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        super.onInvalidated();
        this.f5591a.f5200d.notifyDataSetInvalidated();
    }
}
