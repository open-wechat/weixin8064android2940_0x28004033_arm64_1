package u81;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f371393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f371394e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f371395f;

    public o(l lVar, w wVar, p pVar) {
        this.f371393d = lVar;
        this.f371394e = wVar;
        this.f371395f = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f371393d;
        lVar.f371380e.setVisibility(8);
        TextView textView = lVar.f371379d;
        w wVar = this.f371394e;
        boolean zA = w.a(wVar);
        p pVar = this.f371395f;
        textView.setText(zA ? pVar.w(R.string.f46312s9) : wVar.f371416e.f371372d.isEmpty() ? pVar.w(R.string.f46310s7) : pVar.w(R.string.f46309s6));
    }
}
