package jm3;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import kotlin.jvm.internal.c0;
import rg0.j1;

/* loaded from: classes.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f281272d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f281273e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f281274f;

    public h(c0 c0Var, ImageView imageView, Context context) {
        this.f281272d = c0Var;
        this.f281273e = imageView;
        this.f281274f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c0 c0Var = this.f281272d;
        boolean z16 = !c0Var.f292771d;
        c0Var.f292771d = z16;
        ImageView imageView = this.f281273e;
        if (imageView != null) {
            Context context = this.f281274f;
            if (z16) {
                imageView.setImageDrawable(is4.a.i(a3.f181960a, R.raw.checkbox_selected_filled));
                imageView.setContentDescription(context.getString(R.string.d_));
            } else {
                imageView.setImageDrawable(is4.a.i(a3.f181960a, R.drawable.f38060oo));
                imageView.setContentDescription(context.getString(R.string.f45816db));
            }
        }
        j1.u().d().x(y2.USERINFO_RINGTONE_SET_AS_STATUS_WHEN_USE_BOOLEAN_SYNC, Boolean.valueOf(c0Var.f292771d));
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
