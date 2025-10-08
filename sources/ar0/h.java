package ar0;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.wu0;

/* loaded from: classes6.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f8748d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaterialImportPreviewFragment f8749e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wu0 f8750f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f8751g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MaterialImportPreviewFragment materialImportPreviewFragment, wu0 wu0Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f8749e = materialImportPreviewFragment;
        this.f8750f = wu0Var;
        this.f8751g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f8749e, this.f8750f, this.f8751g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f8748d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f8748d = 1;
            if (j1.b(5000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        int integer = this.f8750f.getInteger(6) * 60;
        MaterialImportPreviewFragment materialImportPreviewFragment = this.f8749e;
        String strN = MaterialImportPreviewFragment.N(materialImportPreviewFragment, integer, R.string.f48909o85, R.string.f48908o84);
        String string = a3.f181960a.getResources().getString(R.string.o8b);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        MaterialImportPreviewFragment.P(materialImportPreviewFragment, strN, string, this.f8751g);
        return f0.f319900a;
    }
}
