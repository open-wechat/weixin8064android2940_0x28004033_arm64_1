package sh1;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f356387d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f356388e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f356389f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar, String str, Context context) {
        super(0);
        this.f356387d = wVar;
        this.f356388e = str;
        this.f356389f = context;
    }

    @Override // di5.a
    public Object invoke() {
        w wVar = this.f356387d;
        HashMap map = wVar.f356424i;
        hh1.i iVar = hh1.i.f261624a;
        Context context = this.f356389f;
        String str = this.f356388e;
        map.put(str, iVar.c(context, str));
        Integer num = (Integer) wVar.f356423h.get(str);
        if (num != null) {
            wVar.notifyItemChanged(num.intValue());
        }
        return oh5.f0.f319900a;
    }
}
