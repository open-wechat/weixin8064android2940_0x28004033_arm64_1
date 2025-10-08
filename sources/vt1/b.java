package vt1;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorPreviewLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.File;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class b extends d {

    /* renamed from: g */
    public final AppCompatImageView f386014g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Activity activity, EmojiEditorPreviewLayout previewLayout) {
        super(activity, previewLayout);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(previewLayout, "previewLayout");
        this.f386014g = new AppCompatImageView(activity, null);
    }

    @Override // vt1.d
    public View a() {
        return this.f386014g;
    }

    @Override // vt1.d
    public void b() {
    }

    @Override // vt1.d
    public Object c(Continuation continuation) {
        String stringExtra = this.f386017a.getIntent().getStringExtra("media_path");
        if (stringExtra == null) {
            m2.e("MicroMsg.GifRenderViewController", "media path is null", null);
            return null;
        }
        try {
            this.f386022f = new File(stringExtra);
            com.tencent.mm.plugin.gif.k kVar = new com.tencent.mm.plugin.gif.k(stringExtra);
            kVar.F = new a(this, kVar);
            AppCompatImageView appCompatImageView = this.f386014g;
            appCompatImageView.setImageDrawable(kVar);
            appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            this.f386018b.addView(appCompatImageView, new ViewGroup.LayoutParams(-2, -2));
            return rt1.a.f349410f;
        } catch (Throwable th6) {
            m2.e("MicroMsg.GifRenderViewController", "failed to setup photo render. " + th6, null);
            return null;
        }
    }
}
