package lt1;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;

/* loaded from: classes4.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SpringLuckyEggActivity f300322d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(SpringLuckyEggActivity springLuckyEggActivity) {
        super(0);
        this.f300322d = springLuckyEggActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f300322d.getIntent().getStringExtra(ConstantsKinda.INTENT_LITEAPP_APPID);
    }
}
