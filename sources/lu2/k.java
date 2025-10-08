package lu2;

import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class k implements du2.i {

    /* renamed from: a */
    public final /* synthetic */ l f300665a;

    /* renamed from: b */
    public final /* synthetic */ View f300666b;

    /* renamed from: c */
    public final /* synthetic */ ImageView f300667c;

    public k(l lVar, View view, ImageView imageView) {
        this.f300665a = lVar;
        this.f300666b = view;
        this.f300667c = imageView;
    }

    @Override // du2.i
    public void a(int i16, String str) {
        m2.j("MicroMsg.GameChatItemImgVH", "percent:" + i16, null);
    }

    @Override // du2.i
    public void b(boolean z16, int i16, String str, String str2) {
        m2.j("MicroMsg.GameChatItemImgVH", "success:" + z16 + ", errCode:" + i16 + ", filePath:" + str2, null);
        this.f300665a.f300672y0 = false;
        on0.l lVar = bu2.y.f18087a;
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            ((rd5.t0) rd5.t0.f344539d).B(new j(this.f300666b, z16, str2, this.f300665a, this.f300667c));
            return;
        }
        View view = this.f300666b;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemImgVH$setBitmapToView$1", "onFinish", "(ZILjava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemImgVH$setBitmapToView$1", "onFinish", "(ZILjava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (z16 && str2 != null) {
            this.f300665a.B(this.f300667c, str2);
        } else {
            this.f300667c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f300667c.setImageResource(R.raw.image_download_fail_icon);
        }
    }
}
