package lt1;

import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SpringLuckyEggActivity f300376d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(SpringLuckyEggActivity springLuckyEggActivity) {
        super(0);
        this.f300376d = springLuckyEggActivity;
    }

    @Override // di5.a
    public Object invoke() {
        SpringLuckyEggActivity springLuckyEggActivity = this.f300376d;
        if (springLuckyEggActivity.getIntent().getExtras() != null) {
            return Boolean.valueOf(springLuckyEggActivity.getIntent().getBooleanExtra("is_chat_room", false));
        }
        throw new IllegalStateException("Required value was null.".toString());
    }
}
