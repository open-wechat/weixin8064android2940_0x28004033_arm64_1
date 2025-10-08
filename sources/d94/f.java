package d94;

import com.tencent.mm.plugin.ting.view.TingAddToListenEducationDialog;

/* loaded from: classes6.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingAddToListenEducationDialog f209275d;

    public f(TingAddToListenEducationDialog tingAddToListenEducationDialog) {
        this.f209275d = tingAddToListenEducationDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f209275d.dismiss();
    }
}
