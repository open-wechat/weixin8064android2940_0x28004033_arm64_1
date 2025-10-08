package lt1;

import android.os.Bundle;
import androidx.lifecycle.c1;
import androidx.lifecycle.f1;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;

/* loaded from: classes4.dex */
public final class x implements f1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SpringLuckyEggActivity f300386a;

    public x(SpringLuckyEggActivity springLuckyEggActivity) {
        this.f300386a = springLuckyEggActivity;
    }

    @Override // androidx.lifecycle.f1
    public c1 a(Class modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        Bundle extras = this.f300386a.getIntent().getExtras();
        if (extras == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        String string = extras.getString("egg_name");
        kotlin.jvm.internal.o.d(string);
        String string2 = extras.getString("keyword");
        kotlin.jvm.internal.o.d(string2);
        return new g0(string, string2, extras.getString(ConstantsKinda.INTENT_LITEAPP_APPID), extras.getString("trace_id"), extras.getString("background"));
    }
}
