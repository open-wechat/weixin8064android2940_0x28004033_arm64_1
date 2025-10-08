package qb4;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.ViewGroup;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import s65.v2;
import tb4.d2;

/* loaded from: classes13.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335337d;

    /* renamed from: e */
    public final /* synthetic */ GalleryItem$MediaItem f335338e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout, GalleryItem$MediaItem galleryItem$MediaItem) {
        super(0);
        this.f335337d = multiVideoFullScreenPluginLayout;
        this.f335338e = galleryItem$MediaItem;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException, IOException {
        com.tencent.mm.plugin.vlog.model.y yVar;
        Rect rect;
        GalleryItem$MediaItem galleryItem$MediaItem = this.f335338e;
        String str = galleryItem$MediaItem.f130043d;
        kotlin.jvm.internal.o.f(str, "getOriginalPath(...)");
        MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout = this.f335337d;
        multiVideoFullScreenPluginLayout.D = str;
        Object obj = null;
        if (multiVideoFullScreenPluginLayout.K1) {
            HashMap map = kb4.g.f288278g;
            if (map.containsKey(galleryItem$MediaItem.f130043d)) {
                m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "update select image path to image enhancement result path: " + ((String) map.get(galleryItem$MediaItem.f130043d)), null);
                str = (String) map.get(galleryItem$MediaItem.f130043d);
                if (str == null) {
                    str = galleryItem$MediaItem.f130043d;
                    kotlin.jvm.internal.o.f(str, "getOriginalPath(...)");
                }
            }
        }
        v2 v2VarF = multiVideoFullScreenPluginLayout.f165781s.F(str);
        kk3.g0 g0Var = multiVideoFullScreenPluginLayout.S;
        g0Var.a("start", "get photo view");
        String str2 = galleryItem$MediaItem.f130043d;
        kotlin.jvm.internal.o.f(str2, "getOriginalPath(...)");
        yb4.j jVar = multiVideoFullScreenPluginLayout.f165779r;
        jVar.getClass();
        jVar.f433642f.s(str2);
        tb4.k0 multiPreviewPlugin = multiVideoFullScreenPluginLayout.getMultiPreviewPlugin();
        String str3 = galleryItem$MediaItem.f130043d;
        kotlin.jvm.internal.o.f(str3, "getOriginalPath(...)");
        multiPreviewPlugin.H(v2VarF, str3, true);
        String str4 = galleryItem$MediaItem.f130043d;
        kotlin.jvm.internal.o.f(str4, "getOriginalPath(...)");
        d2 d2Var = multiVideoFullScreenPluginLayout.f165782s1;
        d2Var.getClass();
        d2Var.f363079x = str4;
        Iterator it = multiVideoFullScreenPluginLayout.H.f165661g.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (kotlin.jvm.internal.o.b(((com.tencent.mm.plugin.vlog.model.i1) next).f165545a, galleryItem$MediaItem.f130043d)) {
                obj = next;
                break;
            }
        }
        com.tencent.mm.plugin.vlog.model.i1 i1Var = (com.tencent.mm.plugin.vlog.model.i1) obj;
        if (i1Var != null && (yVar = i1Var.f165553i) != null && (rect = yVar.f165715d) != null) {
            jVar.f433642f.x(rect);
            multiVideoFullScreenPluginLayout.f165790w1.setVisibleRect(rect);
            xh3.n.f423883d.set(rect);
        }
        Context context = multiVideoFullScreenPluginLayout.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((ViewGroup) ((Activity) context).getWindow().getDecorView().findViewById(R.id.content)).setAlpha(1.0f);
        multiVideoFullScreenPluginLayout.B.z();
        multiVideoFullScreenPluginLayout.M();
        multiVideoFullScreenPluginLayout.setBackgroundColor(multiVideoFullScreenPluginLayout.J1);
        multiVideoFullScreenPluginLayout.setCurrentStyle(multiVideoFullScreenPluginLayout.getMultiPreviewPlugin().f363149g.getStyle());
        g0Var.a("start", "load first image");
        multiVideoFullScreenPluginLayout.f165795y0.z(true);
        d2Var.D();
        return oh5.f0.f319900a;
    }
}
