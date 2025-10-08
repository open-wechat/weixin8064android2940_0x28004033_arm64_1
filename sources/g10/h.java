package g10;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f234945d;

    /* renamed from: e */
    public final /* synthetic */ k f234946e;

    /* renamed from: f */
    public final /* synthetic */ String f234947f;

    /* renamed from: g */
    public final /* synthetic */ zs4.c f234948g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, String str, zs4.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f234946e = kVar;
        this.f234947f = str;
        this.f234948g = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f234946e, this.f234947f, this.f234948g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f234945d;
        String str = this.f234947f;
        k kVar = this.f234946e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            hs.a0 a0Var = (hs.a0) n0.c(hs.a0.class);
            String filePath = ((tx4.a) kVar.O3()).getFilePath();
            bn4.b bVar = kVar.f234953p;
            this.f234945d = 1;
            obj = ((ww.h) a0Var).Fa(filePath, bVar, str, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str2 = (String) obj;
        if (x8.K0(str2)) {
            m2.e("MicroMsg.ForwardFileUIC", "get signature fail", null);
            Context context = (AppCompatActivity) this.f234948g.get();
            if (context == null) {
                context = a3.f181960a;
            }
            r1 r1Var = new r1(context);
            r1Var.g(context.getString(R.string.nae));
            r1Var.a(true);
            r1Var.l(null);
            r1Var.o();
        } else {
            kVar.W3(str, str2);
        }
        return oh5.f0.f319900a;
    }
}
