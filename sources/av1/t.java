package av1;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import oh5.f0;
import tw4.u7;

/* loaded from: classes10.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f9584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f9585e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f9586f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f9587g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f9588h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(r3 r3Var, v vVar, String str, int i16, boolean z16) {
        super(1);
        this.f9584d = r3Var;
        this.f9585e = vVar;
        this.f9586f = str;
        this.f9587g = i16;
        this.f9588h = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f9584d.dismiss();
        v vVar = this.f9585e;
        if (zBooleanValue) {
            u7.makeText(vVar.f9591a, R.string.c0_, 0).show();
        } else {
            v.a(vVar, this.f9586f, this.f9587g, this.f9588h);
        }
        return f0.f319900a;
    }
}
