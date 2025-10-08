package androidx.fragment.app;

/* loaded from: classes12.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogFragment f7125d;

    public q(DialogFragment dialogFragment) {
        this.f7125d = dialogFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        DialogFragment dialogFragment = this.f7125d;
        dialogFragment.mOnDismissListener.onDismiss(dialogFragment.mDialog);
    }
}
