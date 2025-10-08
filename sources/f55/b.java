package f55;

import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;
import e55.d0;

/* loaded from: classes12.dex */
public class b implements d0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f226034d;

    public b(g gVar) {
        this.f226034d = gVar;
    }

    @Override // e55.d0
    public void a(int i16, int i17, boolean z16, boolean z17) {
        g gVar = this.f226034d;
        gVar.f226041a.dismiss();
        Runnable runnable = gVar.f226056p;
        CustomTextView customTextView = gVar.f226049i;
        customTextView.removeCallbacks(runnable);
        customTextView.postDelayed(runnable, 100L);
    }
}
