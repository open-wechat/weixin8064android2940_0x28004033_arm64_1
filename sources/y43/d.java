package y43;

import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes3.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f429744d;

    public d(e eVar) {
        this.f429744d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f429744d;
        u7.i(eVar.getContext(), eVar.getContext().getString(R.string.nvn), R.raw.icons_filled_done);
    }
}
