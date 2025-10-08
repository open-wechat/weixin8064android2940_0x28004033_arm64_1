package dw4;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f216904d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f216905e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(String str, String str2) {
        super(1);
        this.f216904d = str;
        this.f216905e = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (kotlin.jvm.internal.o.b(it.getTag(R.id.nwr), Integer.valueOf(R.raw.actionbar_icon_dark_close)) || kotlin.jvm.internal.o.b(it.getTag(R.id.nwr), Integer.valueOf(R.raw.actionbar_icon_light_close))) {
            return this.f216904d;
        }
        if (!kotlin.jvm.internal.o.b(it.getTag(R.id.nwr), Integer.valueOf(R.raw.actionbar_icon_dark_back))) {
            kotlin.jvm.internal.o.b(it.getTag(R.id.nwr), Integer.valueOf(R.raw.actionbar_icon_light_back));
        }
        return this.f216905e;
    }
}
