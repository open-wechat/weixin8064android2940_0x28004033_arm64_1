package androidx.appcompat.app;

import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes12.dex */
public class g implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertController$RecycleListView f4958d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f4959e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f4960f;

    public g(h hVar, AlertController$RecycleListView alertController$RecycleListView, k kVar) {
        this.f4960f = hVar;
        this.f4958d = alertController$RecycleListView;
        this.f4959e = kVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        h hVar = this.f4960f;
        boolean[] zArr = hVar.f4997q;
        AlertController$RecycleListView alertController$RecycleListView = this.f4958d;
        if (zArr != null) {
            zArr[i16] = alertController$RecycleListView.isItemChecked(i16);
        }
        hVar.f5001u.onClick(this.f4959e.f5012b, i16, alertController$RecycleListView.isItemChecked(i16));
    }
}
