package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f146961d;

    public m(u uVar) {
        this.f146961d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Boolean bool;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent$initMuteOrigin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u uVar = this.f146961d;
        Boolean bool2 = (Boolean) uVar.f146991x.get(2);
        boolean zBooleanValue = bool2 == null ? false : bool2.booleanValue();
        qj3.c cVar = uVar.f337608d;
        if (!zBooleanValue) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("key_boolean", uVar.g(2));
            bundle.putInt("key_option_type", 2);
            cVar.f(y.f147020q, bundle);
            ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent$initMuteOrigin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        WeImageView icon = (WeImageView) ((oh5.n) uVar.f146981n).getValue();
        kotlin.jvm.internal.o.g(icon, "icon");
        HashMap map = uVar.f146990w;
        if (map.containsKey(2) && (bool = (Boolean) map.get(2)) != null) {
            bool.booleanValue();
            boolean z16 = !bool.booleanValue();
            uVar.y(2, z16);
            if (z16) {
                uVar.n(icon, z16);
            } else {
                uVar.n(icon, z16);
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("key_boolean", z16);
            cVar.f(y.f147016m, bundle2);
        }
        uVar.w(uVar.h(), uVar.i().getText().toString(), uVar.g(2));
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent$initMuteOrigin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
