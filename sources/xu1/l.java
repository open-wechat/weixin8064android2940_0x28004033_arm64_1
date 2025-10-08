package xu1;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.m5;
import com.tencent.mm.sticker.loader.StickerLoadInfo;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes10.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Context f427650a;

    /* renamed from: b, reason: collision with root package name */
    public final String f427651b;

    /* renamed from: c, reason: collision with root package name */
    public final m5 f427652c;

    /* renamed from: d, reason: collision with root package name */
    public final String f427653d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f427654e;

    /* renamed from: f, reason: collision with root package name */
    public final r3 f427655f;

    /* renamed from: g, reason: collision with root package name */
    public final j f427656g;

    public l(Context context, String url, m5 onResult) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(onResult, "onResult");
        this.f427650a = context;
        this.f427651b = url;
        this.f427652c = onResult;
        this.f427653d = "MicroMsg.CheckStickerDownload";
        String string = context.getResources().getString(R.string.f46351td);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f427655f = r3.g(context, string, true, 0, new k(this));
        j jVar = new j(this);
        this.f427656g = jVar;
        pu4.i iVar = pu4.i.f330806a;
        iVar.e(jVar);
        StickerLoadInfo stickerLoadInfo = new StickerLoadInfo(1);
        stickerLoadInfo.f183210i = url;
        iVar.d(stickerLoadInfo);
    }

    public final void a(boolean z16) {
        this.f427655f.dismiss();
        pu4.i.f330806a.f(this.f427656g);
        this.f427652c.a(z16);
    }
}
