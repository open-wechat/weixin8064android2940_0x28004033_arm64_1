package jv1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.ui.preview.StickerPreviewChangeMode;
import com.tencent.mm.plugin.emojicapture.ui.preview.StickerPreviewView;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f284340d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ StickerPreviewView f284341e;

    public h(Context context, StickerPreviewView stickerPreviewView) {
        this.f284340d = context;
        this.f284341e = stickerPreviewView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/preview/StickerPreviewView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f284340d;
        o9.i iVar = new o9.i(context, 0);
        o.g(context, "context");
        StickerPreviewChangeMode stickerPreviewChangeMode = new StickerPreviewChangeMode(context, null);
        stickerPreviewChangeMode.setBackgroundResource(R.drawable.emoji_capture_sticker_panel_bg);
        stickerPreviewChangeMode.setOnModeSelected(new g(this.f284341e, iVar));
        iVar.setContentView(stickerPreviewChangeMode);
        iVar.show();
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/ui/preview/StickerPreviewView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
