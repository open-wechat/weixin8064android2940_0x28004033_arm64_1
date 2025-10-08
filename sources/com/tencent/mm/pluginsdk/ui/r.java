package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class r implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f180640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f180641e;

    public r(ImageView imageView, String str) {
        this.f180640d = imageView;
        this.f180641e = str;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/AvatarDrawable$Factory$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        ImageView imageView = this.f180640d;
        com.tencent.mm.sdk.platformtools.b0.d(imageView.getContext(), "UserName:", this.f180641e, null);
        co.a.makeText(imageView.getContext(), R.string.f46332st, 0).show();
        ie0.a.i(true, this, "com/tencent/mm/pluginsdk/ui/AvatarDrawable$Factory$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
