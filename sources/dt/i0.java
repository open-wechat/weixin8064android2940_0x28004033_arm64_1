package dt;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f215870d = new i0();

    public i0() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String nickname;
        String strM;
        rs.b item = (rs.b) obj;
        ImageView icon = (ImageView) obj2;
        TextView title = (TextView) obj3;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(icon, "icon");
        kotlin.jvm.internal.o.g(title, "title");
        Context context = a3.f181960a;
        Object[] objArr = new Object[1];
        xn4.h hVar = item.f348870e;
        xn4.s sVarC = hVar.C();
        if (sVarC == null || (nickname = sVarC.getNickname()) == null) {
            nickname = "";
        }
        objArr[0] = nickname;
        String string = context.getString(R.string.o3s, objArr);
        boolean z16 = x8.f182599a;
        title.setText(string != null ? string : "");
        xn4.s sVarC2 = hVar.C();
        if (sVarC2 != null && (strM = sVarC2.m()) != null) {
            fj0.a aVar = fj0.e.f229622b;
            ij0.f fVar = new ij0.f();
            fVar.f270468b = true;
            fVar.f270467a = true;
            aVar.c(strM, icon, fVar.a());
        }
        return oh5.f0.f319900a;
    }
}
