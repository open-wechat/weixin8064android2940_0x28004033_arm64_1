package dq4;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f215618d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f215619e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f215620f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f215621g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Object obj, View view, z zVar, r rVar) {
        super(2);
        this.f215618d = obj;
        this.f215619e = view;
        this.f215620f = zVar;
        this.f215621g = rVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        Bitmap bitmap = (Bitmap) obj2;
        boolean zB = kotlin.jvm.internal.o.b(this.f215618d, this.f215619e.getTag());
        if (zB) {
            z zVar = this.f215620f;
            View view = (View) ((oh5.n) zVar.f215629d).getValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/preference/FMessageSayHiImgHolder$bindData$1", "invoke", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/preference/FMessageSayHiImgHolder$bindData$1", "invoke", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (bitmap != null) {
                oh5.g gVar = zVar.f215627b;
                ((ImageView) ((oh5.n) gVar).getValue()).setImageBitmap(bitmap);
                if (!TextUtils.isEmpty(str)) {
                    ((ImageView) ((oh5.n) gVar).getValue()).setOnClickListener(new t(zVar, this.f215621g, str));
                }
            } else {
                m2.e("MicroMsg.FMessageSayHiImgHolder", "getBitmap fail, bitmap is null:%s isTagValid:%s", Boolean.TRUE, Boolean.valueOf(zB));
            }
        }
        return oh5.f0.f319900a;
    }
}
