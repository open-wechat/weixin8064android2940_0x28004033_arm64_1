package androidx.appcompat.app;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes12.dex */
public class f implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f4955d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f4956e;

    public f(h hVar, k kVar) {
        this.f4956e = hVar;
        this.f4955d = kVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        h hVar = this.f4956e;
        DialogInterface.OnClickListener onClickListener = hVar.f4995o;
        k kVar = this.f4955d;
        onClickListener.onClick(kVar.f5012b, i16);
        if (hVar.f4999s) {
            return;
        }
        kVar.f5012b.dismiss();
    }
}
