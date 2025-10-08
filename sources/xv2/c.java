package xv2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.game.model.LocalTabCornerSetting;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import mj0.n;
import oh5.f0;

/* loaded from: classes6.dex */
public final class c extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LocalTabCornerSetting f427884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f427885e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(LocalTabCornerSetting localTabCornerSetting, ImageView imageView) {
        super(2);
        this.f427884d = localTabCornerSetting;
        this.f427885e = imageView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj2;
        o.g((n) obj, "<anonymous parameter 0>");
        StringBuilder sb6 = new StringBuilder("load tabTopSetting icon finished bitmap = ");
        sb6.append(bitmap);
        sb6.append("  url:");
        boolean zC = oj.C();
        LocalTabCornerSetting localTabCornerSetting = this.f427884d;
        String str = zC ? localTabCornerSetting.f131749f : localTabCornerSetting.f131748e;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        m2.j("GameLiteSettingActionBar", sb6.toString(), null);
        if (bitmap != null) {
            this.f427885e.setImageBitmap(bitmap);
        }
        return f0.f319900a;
    }
}
