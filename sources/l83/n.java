package l83;

import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f296651d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar) {
        super(0);
        this.f296651d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        RelativeLayout relativeLayout = new RelativeLayout(this.f296651d.f296653a);
        relativeLayout.setBackgroundResource(R.drawable.icon_shadow_multitalk_avatar);
        relativeLayout.setGravity(80);
        relativeLayout.setVisibility(4);
        return relativeLayout;
    }
}
