package gh3;

import com.tencent.mm.plugin.readerapp.ui.ReaderAppUI;

/* loaded from: classes7.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReaderAppUI f247194d;

    public q(ReaderAppUI readerAppUI) {
        this.f247194d = readerAppUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ReaderAppUI readerAppUI = this.f247194d;
        ((d0) readerAppUI.f145843h).t(readerAppUI.f145840e.getFirstVisiblePosition(), readerAppUI.f145840e.getLastVisiblePosition());
    }
}
