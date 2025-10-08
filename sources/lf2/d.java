package lf2;

import ah0.v;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import d05.z;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f298044d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f298045e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f298046f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f298047g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, String str, long j16, String str2) {
        super(0);
        this.f298044d = context;
        this.f298045e = str;
        this.f298046f = j16;
        this.f298047g = str2;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f298044d;
        o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if2.g gVar = new if2.g(((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3(), this.f298045e, 1, 2, this.f298046f, 0L);
        gVar.q(context, context.getResources().getString(R.string.f9y), 0L);
        v.S(gVar.j(), new c(this.f298047g, 2, context));
        return f0.f319900a;
    }
}
