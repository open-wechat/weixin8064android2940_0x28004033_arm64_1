package tw4;

import com.tencent.mm.ui.base.MMHorList;

/* loaded from: classes12.dex */
public class j3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMHorList f367696d;

    public j3(MMHorList mMHorList) {
        this.f367696d = mMHorList;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f367696d.requestLayout();
    }
}
