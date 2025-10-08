package qb4;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.HashMap;
import s65.v2;

/* loaded from: classes13.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MultiVideoPluginLayout f335307d;

    /* renamed from: e */
    public final /* synthetic */ GalleryItem$MediaItem f335308e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(MultiVideoPluginLayout multiVideoPluginLayout, GalleryItem$MediaItem galleryItem$MediaItem) {
        super(0);
        this.f335307d = multiVideoPluginLayout;
        this.f335308e = galleryItem$MediaItem;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException, IOException {
        GalleryItem$MediaItem galleryItem$MediaItem = this.f335308e;
        String str = galleryItem$MediaItem.f130043d;
        kotlin.jvm.internal.o.f(str, "getOriginalPath(...)");
        MultiVideoPluginLayout multiVideoPluginLayout = this.f335307d;
        multiVideoPluginLayout.C = str;
        if (multiVideoPluginLayout.D1) {
            HashMap map = kb4.g.f288278g;
            if (map.containsKey(galleryItem$MediaItem.f130043d)) {
                m2.j("MicroMsg.MultiVideoPluginLayout", "update select image path to image enhancement result path: " + ((String) map.get(galleryItem$MediaItem.f130043d)), null);
                str = (String) map.get(galleryItem$MediaItem.f130043d);
                if (str == null) {
                    str = galleryItem$MediaItem.f130043d;
                    kotlin.jvm.internal.o.f(str, "getOriginalPath(...)");
                }
            }
        }
        v2 v2VarF = multiVideoPluginLayout.f165813s.F(str);
        kk3.g0 g0Var = multiVideoPluginLayout.R;
        g0Var.a("start", "get photo view");
        String str2 = galleryItem$MediaItem.f130043d;
        kotlin.jvm.internal.o.f(str2, "getOriginalPath(...)");
        yb4.j jVar = multiVideoPluginLayout.f165811r;
        jVar.getClass();
        jVar.f433642f.s(str2);
        tb4.k0 multiPreviewPlugin = multiVideoPluginLayout.getMultiPreviewPlugin();
        String str3 = galleryItem$MediaItem.f130043d;
        kotlin.jvm.internal.o.f(str3, "getOriginalPath(...)");
        multiPreviewPlugin.H(v2VarF, str3, true);
        Context context = multiVideoPluginLayout.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((ViewGroup) ((Activity) context).getWindow().getDecorView().findViewById(R.id.content)).setAlpha(1.0f);
        multiVideoPluginLayout.A.z();
        multiVideoPluginLayout.J();
        multiVideoPluginLayout.setBackgroundColor(multiVideoPluginLayout.C1);
        multiVideoPluginLayout.setCurrentStyle(multiVideoPluginLayout.getMultiPreviewPlugin().f363149g.getStyle());
        g0Var.a("start", "load first image");
        multiVideoPluginLayout.f165824x0.z(true);
        return oh5.f0.f319900a;
    }
}
