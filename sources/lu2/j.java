package lu2;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f300656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f300657e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f300658f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f300659g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ImageView f300660h;

    public j(View view, boolean z16, String str, l lVar, ImageView imageView) {
        this.f300656d = view;
        this.f300657e = z16;
        this.f300658f = str;
        this.f300659g = lVar;
        this.f300660h = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        View view = this.f300656d;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemImgVH$setBitmapToView$1$onFinish$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemImgVH$setBitmapToView$1$onFinish$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        boolean z16 = this.f300657e;
        ImageView imageView = this.f300660h;
        if (!z16 || (str = this.f300658f) == null) {
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView.setImageResource(R.raw.image_download_fail_icon);
        } else {
            int i16 = l.f300669l1;
            this.f300659g.B(imageView, str);
        }
    }
}
