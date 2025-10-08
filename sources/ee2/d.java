package ee2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.l3;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f220602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.b f220603e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f220604f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(boolean z16, xd2.b bVar, g gVar) {
        super(0);
        this.f220602d = z16;
        this.f220603e = bVar;
        this.f220604f = gVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        xd2.b bVar;
        l3 l3Var;
        if (this.f220602d && (bVar = this.f220603e) != null && (l3Var = this.f220604f.f220618h) != null) {
            l3Var.K1(bVar);
        }
        return oh5.f0.f319900a;
    }
}
