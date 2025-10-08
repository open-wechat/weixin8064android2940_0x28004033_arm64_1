package f74;

import android.content.Context;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class s7 implements cd0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u7 f226972a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bd0.p1 f226973b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FlutterPageStyle f226974c;

    public s7(u7 u7Var, bd0.p1 p1Var, FlutterPageStyle flutterPageStyle) {
        this.f226972a = u7Var;
        this.f226973b = p1Var;
        this.f226974c = flutterPageStyle;
    }

    @Override // cd0.h
    public Object a(Context context, String str, String str2, Map map, Continuation continuation) {
        u7 u7Var = this.f226972a;
        kotlinx.coroutines.l.d(u7Var, null, null, new r7(str2, u7Var, context, this.f226973b, str, map, this.f226974c, null), 3, null);
        return oh5.f0.f319900a;
    }
}
