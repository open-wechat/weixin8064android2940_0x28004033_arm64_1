package com.tencent.mm.plugin.finder.edit;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.cache.ArtistCacheManager;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.q7;
import f42.e;
import fn0.b;
import gk.u;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qq4.n;
import qq4.q;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/edit/FinderLiveFixRatioPhoneEditPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/EditPhotoPluginLayout;", "", ConstantsKinda.INTENT_LITEAPP_PATH, "Loh5/f0;", "setOutputSize", "Landroid/view/ViewGroup;", "w", "Landroid/view/ViewGroup;", "getLayout", "()Landroid/view/ViewGroup;", "setLayout", "(Landroid/view/ViewGroup;)V", "layout", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveFixRatioPhoneEditPluginLayout extends EditPhotoPluginLayout {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f99536x = 0;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public ViewGroup layout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFixRatioPhoneEditPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        ArtistCacheManager artistCacheManagerA = ArtistCacheManager.a();
        String str = q7.b("finder") + '/';
        m2.j("MicroMsg.EditPhotoPluginLayout", "FINDER_DATA_ROOT=" + str, null);
        String str2 = str + "image/";
        m2.j("MicroMsg.EditPhotoPluginLayout", "FINDER_IMG_DIR=" + str2, null);
        artistCacheManagerA.g(str2 + "cover_edit_for_output");
    }

    private final void setOutputSize(String str) throws Throwable {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        x.F(str, options);
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            m2.j("MicroMsg.EditPhotoPluginLayout", "setOutputSize getOption error. path:" + str, null);
            return;
        }
        m2.j("MicroMsg.EditPhotoPluginLayout", "setOutputSize config[origin[" + options.outWidth + ',' + options.outHeight + "] target[1080,1440]", null);
        q qVar = getEditPhotoWrapper().f290184o;
        if (qVar != null) {
            ((n) qVar).w(1080, 1440);
        }
    }

    public final ViewGroup getLayout() {
        return this.layout;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0101  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout, ui3.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(ui3.y r8, android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.edit.FinderLiveFixRatioPhoneEditPluginLayout.l(ui3.y, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(b bVar) throws Throwable {
        Bundle bundle;
        super.q(bVar);
        q qVar = getEditPhotoWrapper().f290184o;
        if (qVar != null) {
            RecordConfigProvider configProvider = getConfigProvider();
            ((n) qVar).f339137i = (configProvider == null || (bundle = configProvider.M) == null) ? 0.75f : bundle.getFloat("crop_fix_ratio");
        }
        q qVar2 = getEditPhotoWrapper().f290184o;
        n nVar = qVar2 instanceof n ? (n) qVar2 : null;
        if (nVar != null) {
            nVar.f339138j = true;
            Iterator it = nVar.f339132d.iterator();
            while (it.hasNext()) {
                gk.b bVar2 = (gk.b) it.next();
                if (bVar2 instanceof u) {
                    u uVar = (u) bVar2;
                    uVar.D = false;
                    uVar.f247810r = (int) a3.f181964e.getDimension(R.dimen.f36526d7);
                }
            }
        }
        getPhotoControlUI().f290268d.setVisibility(8);
        postDelayed(new e(this), 300L);
        if (bVar != null) {
            setOutputSize(bVar.f231932j);
        }
    }

    public final void setLayout(ViewGroup viewGroup) {
        this.layout = viewGroup;
    }
}
