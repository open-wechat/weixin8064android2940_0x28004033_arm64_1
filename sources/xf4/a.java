package xf4;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes9.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f423005d;

    public a(b bVar) {
        this.f423005d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((MMActivity) this.f423005d.f423020f).hideVKB();
    }
}
