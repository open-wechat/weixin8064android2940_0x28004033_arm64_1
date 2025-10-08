package com.tencent.mm.plugin.finder.edit;

import android.app.Activity;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import f42.d;
import fn0.b;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qq4.n;
import qq4.q;
import ui3.y;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/edit/FinderFixRatioPhoneEditPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/EditPhotoPluginLayout;", "", ConstantsKinda.INTENT_LITEAPP_PATH, "Loh5/f0;", "setOutputSize", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderFixRatioPhoneEditPluginLayout extends EditPhotoPluginLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFixRatioPhoneEditPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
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

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout, ui3.z
    public void l(y status, Bundle bundle) {
        o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 72) {
            if (iOrdinal == 79 || iOrdinal == 90) {
                return;
            }
            if (iOrdinal == 85) {
                Context context = getContext();
                o.e(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).finish();
                return;
            } else if (iOrdinal != 86) {
                super.l(status, bundle);
                return;
            } else {
                getEditPhotoWrapper().b();
                getEditPhotoWrapper().c(null);
                return;
            }
        }
        super.l(status, bundle);
        getPhotoControlUI().f290274m.setVisibility(4);
        getPhotoControlUI().f290275n.setVisibility(4);
        getPhotoControlUI().f290274m.setOnClickListener(null);
        getPhotoControlUI().f290275n.setOnClickListener(null);
        View viewFindViewById = findViewById(R.id.d7y);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/edit/FinderFixRatioPhoneEditPluginLayout", "statusChange", "(Lcom/tencent/mm/plugin/recordvideo/plugin/parent/IRecordStatus$RecordStatus;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/finder/edit/FinderFixRatioPhoneEditPluginLayout", "statusChange", "(Lcom/tencent/mm/plugin/recordvideo/plugin/parent/IRecordStatus$RecordStatus;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById2 = findViewById(R.id.d8n);
        if (viewFindViewById2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/edit/FinderFixRatioPhoneEditPluginLayout", "statusChange", "(Lcom/tencent/mm/plugin/recordvideo/plugin/parent/IRecordStatus$RecordStatus;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/edit/FinderFixRatioPhoneEditPluginLayout", "statusChange", "(Lcom/tencent/mm/plugin/recordvideo/plugin/parent/IRecordStatus$RecordStatus;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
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
        post(new d(this));
        if (bVar != null) {
            setOutputSize(bVar.f231932j);
        }
    }
}
