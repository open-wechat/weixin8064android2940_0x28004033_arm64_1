package s72;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f353230d;

    /* renamed from: e */
    public Object f353231e;

    /* renamed from: f */
    public int f353232f;

    /* renamed from: g */
    public final /* synthetic */ Context f353233g;

    /* renamed from: h */
    public final /* synthetic */ String f353234h;

    /* renamed from: i */
    public final /* synthetic */ r f353235i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, String str, r rVar, Continuation continuation) {
        super(2, continuation);
        this.f353233g = context;
        this.f353234h = str;
        this.f353235i = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f353233g, this.f353234h, this.f353235i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        int i16;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f353232f;
        Context context = this.f353233g;
        r rVar = this.f353235i;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            int color = context.getResources().getColor(R.color.ab0);
            String str = this.f353234h;
            if (str == null || str.length() == 0) {
                rVar.f353273n = "";
                WeImageView weImageView = rVar.f353271i;
                if (weImageView != null) {
                    weImageView.setImageDrawable(gk.e(context, R.raw.icons_filled_call_good, color));
                }
                return oh5.f0.f319900a;
            }
            rVar.f353273n = str;
            this.f353231e = str;
            this.f353230d = color;
            this.f353232f = 1;
            kotlinx.coroutines.r rVar2 = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar2.j();
            us4.n nVar = new us4.n(rVar2);
            gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(str, f40.f119622f));
            p pVar = new p(nVar);
            cVarA.getClass();
            cVarA.f247285d = pVar;
            cVarA.f();
            Object objI = rVar2.i();
            if (objI == aVar) {
                return aVar;
            }
            i16 = color;
            obj = objI;
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i16 = this.f353230d;
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            WeImageView weImageView2 = rVar.f353271i;
            if (weImageView2 != null) {
                weImageView2.setLayerPaint(null);
            }
            WeImageView weImageView3 = rVar.f353271i;
            if (weImageView3 != null) {
                weImageView3.setImageBitmap(bitmap);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("LiveConvertCheerUIController", "updateCheerIcon resource is null!", null);
            WeImageView weImageView4 = rVar.f353271i;
            if (weImageView4 != null) {
                weImageView4.setImageDrawable(gk.e(context, R.raw.icons_filled_call_good, i16));
            }
        }
        return oh5.f0.f319900a;
    }
}
