package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mv.ui.MusicMvAlbumPreviewUI;
import com.tencent.mm.ui.component.UIComponent;
import wq4.j05;

/* loaded from: classes4.dex */
public final class b extends UIComponent {

    /* renamed from: d */
    public final oh5.g f142223d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142223d = oh5.h.a(new a(activity));
    }

    public final ft4.s B3() {
        return (ft4.s) ((oh5.n) this.f142223d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        Intent intent = getActivity().getIntent();
        j05 j05Var = MusicMvAlbumPreviewUI.f142044e;
        j05 j05Var2 = MusicMvAlbumPreviewUI.f142044e;
        if (j05Var2 != null) {
            B3().v(new hb3.b(j05Var2));
            MusicMvAlbumPreviewUI.f142044e = null;
            return;
        }
        byte[] byteArrayExtra = intent.getByteArrayExtra("PreviewItemObj");
        if (byteArrayExtra != null) {
            j05 j05Var3 = new j05();
            j05Var3.parseFrom(byteArrayExtra);
            B3().v(new hb3.b(j05Var3));
        }
    }
}
