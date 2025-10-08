package ki3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class a0 extends a implements View.OnClickListener {

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f289931f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.a f289932g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f289933h;

    /* renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f289934i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(ViewGroup parent, ui3.z status, di5.l halfBottomDialogCreator, di5.a isCaptureScene) {
        super(status, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(halfBottomDialogCreator, "halfBottomDialogCreator");
        kotlin.jvm.internal.o.g(isCaptureScene, "isCaptureScene");
        this.f289931f = halfBottomDialogCreator;
        this.f289932g = isCaptureScene;
        ImageView imageView = (ImageView) parent.findViewById(R.id.f40773rj4);
        this.f289933h = imageView;
        this.f289934i = kotlinx.coroutines.y0.b();
        if (imageView != null) {
            imageView.setImageDrawable(gk.e(parent.getContext(), R.raw.icons_filled_more2, -1));
        }
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditJumpMorePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((com.tencent.mm.ui.widget.dialog.o3) this.f289931f.invoke(this.f289934i)).A();
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditJumpMorePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        ImageView imageView = this.f289933h;
        if (imageView != null) {
            c1.f289974s.a(imageView, configProvider.F, ((Boolean) this.f289932g.invoke()).booleanValue());
        }
        if (imageView != null) {
            lq1.a.i(imageView, "video_edit_basic_miaojian_jump_pagefrom", 5);
        }
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        ImageView imageView = this.f289933h;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(i16);
    }
}
