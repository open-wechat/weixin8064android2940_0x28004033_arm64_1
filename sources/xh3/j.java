package xh3;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.fd;

/* loaded from: classes10.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f423867d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f423868e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fd f423869f;

    public j(Context context, ViewGroup viewGroup, fd fdVar) {
        this.f423867d = context;
        this.f423868e = viewGroup;
        this.f423869f = fdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = n.f423880a;
        fd it = this.f423869f;
        kotlin.jvm.internal.o.f(it, "$it");
        kj3.j jVar = new kj3.j(it);
        m2.j("MicroMsg.mix_background.VideoEditStorageUtil", "fake story reshow the emoji item view", null);
        kj3.l lVar = new kj3.l(this.f423867d);
        this.f423868e.addView(lVar, new RelativeLayout.LayoutParams(-1, -1));
        lVar.f290648y = true;
        lVar.setViewMatrix(jVar.f290638h);
        lVar.setEmojiInfo(jVar.f290637g);
        lVar.resume();
    }
}
