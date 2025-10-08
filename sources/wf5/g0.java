package wf5;

import android.content.res.Resources;
import android.view.View;

/* loaded from: classes6.dex */
public class g0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f391794d;

    public g0(y yVar) {
        this.f391794d = yVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        this.f391794d.f();
        return true;
    }
}
