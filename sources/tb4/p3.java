package tb4;

import android.app.Activity;
import android.content.Context;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;

/* loaded from: classes10.dex */
public final class p3 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f363257f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f363258g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f363259h;

    /* renamed from: i, reason: collision with root package name */
    public int f363260i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(ImageView thumbView, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(thumbView, "thumbView");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363257f = thumbView;
        this.f363258g = thumbView.getContext();
        this.f363260i = -1;
    }

    public static void B(p3 p3Var, GalleryItem$MediaItem mediaItem, int i16, boolean z16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i16 = -1;
        }
        int i18 = i16;
        if ((i17 & 4) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        p3Var.getClass();
        kotlin.jvm.internal.o.g(mediaItem, "mediaItem");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThumbLoadingPlugin", "showThumbLoading  path:" + mediaItem.f130043d, null);
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new o3(p3Var, i18, z17, mediaItem, null), 2, null);
    }

    public final void A(int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThumbLoadingPlugin", "showDialog, fromThumbLoading:" + z16, null);
        if (z16 && this.f363260i != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThumbLoadingPlugin", "showDialog state error ignore", null);
            return;
        }
        Context context = this.f363258g;
        String string = i16 < 0 ? context.getString(R.string.ggc) : context.getString(i16);
        kotlin.jvm.internal.o.d(string);
        this.f363260i = 2;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).runOnUiThread(new k3(this, string));
    }

    public final void z() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThumbLoadingPlugin", "hideLoading", null);
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new j3(this, null), 2, null);
    }
}
