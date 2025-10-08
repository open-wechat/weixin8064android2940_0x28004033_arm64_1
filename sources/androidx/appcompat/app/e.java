package androidx.appcompat.app;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* loaded from: classes12.dex */
public class e extends ArrayAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertController$RecycleListView f4937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f4938e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, Context context, int i16, int i17, CharSequence[] charSequenceArr, AlertController$RecycleListView alertController$RecycleListView) {
        super(context, i16, i17, charSequenceArr);
        this.f4938e = hVar;
        this.f4937d = alertController$RecycleListView;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i16, view, viewGroup);
        boolean[] zArr = this.f4938e.f4997q;
        if (zArr != null && zArr[i16]) {
            this.f4937d.setItemChecked(i16, true);
        }
        return view2;
    }
}
