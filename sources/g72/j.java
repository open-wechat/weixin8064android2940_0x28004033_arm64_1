package g72;

import android.content.Context;
import com.tencent.mm.R;
import oh5.f0;

/* loaded from: classes9.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f236556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f236557e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(c cVar, Context context) {
        super(0);
        this.f236556d = cVar;
        this.f236557e = context;
    }

    @Override // di5.a
    public Object invoke() {
        this.f236556d.f236545g.setTextColor(this.f236557e.getResources().getColor(R.color.aaz));
        return f0.f319900a;
    }
}
