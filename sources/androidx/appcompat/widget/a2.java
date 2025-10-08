package androidx.appcompat.widget;

import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes12.dex */
public class a2 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SearchView f5369d;

    public a2(SearchView searchView) {
        this.f5369d = searchView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        this.f5369d.o(i16, 0, null);
    }
}
